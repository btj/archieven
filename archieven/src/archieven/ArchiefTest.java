package archieven;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

class ArchiefTest {
	
	Archief archief = new Archief(Map.of(
			new EenvoudigPad("priem"), new byte[] {2, 3, 5, 7, 11, 13},
			new SamengesteldPad(new EenvoudigPad("datums"), "examen-ogp"), new byte[] {2, 0, 2, 5, 0, 8, 2, 3}
	));

	@Test
	void testConstructor() {
		var ingangen = archief.getIngangen();
		assertEquals(Set.of(
				new EenvoudigPad("priem"),
				new SamengesteldPad(new EenvoudigPad("datums"), "examen-ogp")
		), ingangen.keySet());
		assertArrayEquals(new byte[] {2, 3, 5, 7, 11, 13}, ingangen.get(new EenvoudigPad("priem")));
		assertArrayEquals(new byte[] {2, 0, 2, 5, 0, 8, 2, 3}, ingangen.get(new SamengesteldPad(new EenvoudigPad("datums"), "examen-ogp")));
	}
	
	@Test
	void testVoegIngangToe() {
		archief.voegIngangToe(new EenvoudigPad("machten-van-2"), new byte[] {1, 2, 4, 8, 16, 32, 64});
		var ingangen = archief.getIngangen();
		assertEquals(Set.of(
				new EenvoudigPad("priem"),
				new SamengesteldPad(new EenvoudigPad("datums"), "examen-ogp"),
				new EenvoudigPad("machten-van-2")
		), ingangen.keySet());
		assertArrayEquals(new byte[] {2, 3, 5, 7, 11, 13}, ingangen.get(new EenvoudigPad("priem")));
		assertArrayEquals(new byte[] {2, 0, 2, 5, 0, 8, 2, 3}, ingangen.get(new SamengesteldPad(new EenvoudigPad("datums"), "examen-ogp")));
		assertArrayEquals(new byte[] {1, 2, 4, 8, 16, 32, 64}, ingangen.get(new EenvoudigPad("machten-van-2")));
	}
	
	@Test
	void testVerwijderIngang() {
		archief.verwijderIngang(new EenvoudigPad("priem"));
		var ingangen = archief.getIngangen();
		assertEquals(Set.of(
				new SamengesteldPad(new EenvoudigPad("datums"), "examen-ogp")
		), ingangen.keySet());
		assertArrayEquals(new byte[] {2, 0, 2, 5, 0, 8, 2, 3}, ingangen.get(new SamengesteldPad(new EenvoudigPad("datums"), "examen-ogp")));
	}
	
	// De volgende test cases testen op representatieblootstelling.
	// Deze werden niet gevraagd in het examen van augustus 2025,
	// maar worden op toekomstige examens mogelijks wel gevraagd. 
	
	@Test
	void testConstructorRepresentatieblootstelling() {
		Map<Pad, byte[]> ingangen = new HashMap<>();
		ingangen.put(new EenvoudigPad("hallo"), new byte[] {10, 20, 30, 40, 50});
		Archief archief = new Archief(ingangen);
		
		// Aanval 1: Wijzig het Map-object meegegeven aan de constructor
		ingangen.put(new EenvoudigPad("daag"), new byte[] {50, 40, 30, 20, 10});
		assertEquals(Set.of(new EenvoudigPad("hallo")), archief.getIngangen().keySet());
		
		// Aanval 2: Wijzig de array meegegeven aan de constructor (als waarde van een ingang in het Map-object)
		ingangen.get(new EenvoudigPad("hallo"))[0]++;
		assertArrayEquals(new byte[] {10, 20, 30, 40, 50}, archief.getIngangen().get(new EenvoudigPad("hallo")));
	}
	
	@Test
	void testGetIngangenRepresentatieblootstelling1() {
		Map<Pad, byte[]> ingangen = new HashMap<>();
		ingangen.put(new EenvoudigPad("hallo"), new byte[] {10, 20, 30, 40, 50});
		Archief archief = new Archief(ingangen);
		
		// Aanval 3: Wijzig het Map-object ontvangen van getIngangen
		Map<Pad, byte[]> gekregenIngangen = archief.getIngangen();
		assertThrows(RuntimeException.class, () -> {
			// De put-oproep werpt mogelijks een uitzondering, nl. indien het Map-object onwijzigbaar is;
			// in dat geval slaagt de test.
			gekregenIngangen.put(new EenvoudigPad("daag"), new byte[] {50, 40, 30, 20, 10});
			if (Set.of(new EenvoudigPad("hallo")).equals(archief.getIngangen().keySet()))
				throw new RuntimeException("Test slaagt");
		});
	}
	
	@Test
	void testGetIngangenRepresentatieblootstelling2() {
		Map<Pad, byte[]> ingangen = new HashMap<>();
		ingangen.put(new EenvoudigPad("hallo"), new byte[] {10, 20, 30, 40, 50});
		Archief archief = new Archief(ingangen);
		
		// Aanval 4: Wijzig de array ontvangen van getIngangen (als waarde van een ingang in het Map-object)
		Map<Pad, byte[]> gekregenIngangen = archief.getIngangen();
		gekregenIngangen.get(new EenvoudigPad("hallo"))[0]++;
		assertArrayEquals(new byte[] {10, 20, 30, 40, 50}, archief.getIngangen().get(new EenvoudigPad("hallo")));
	}
	
	@Test
	void testVoegIngangToeRepresentatieblootstelling() {
		Map<Pad, byte[]> ingangen = new HashMap<>();
		ingangen.put(new EenvoudigPad("hallo"), new byte[] {10, 20, 30, 40, 50});
		Archief archief = new Archief(ingangen);

		// Aanval 5: Wijzig de array meegegeven aan voegIngangToe
		byte[] mijnArray = {50, 40, 30, 20, 10};
		archief.voegIngangToe(new EenvoudigPad("daag"), mijnArray);
		mijnArray[0]++;
		assertArrayEquals(new byte[] {50, 40, 30, 20, 10}, archief.getIngangen().get(new EenvoudigPad("daag")));
	}
	
	@Test
	void testgetPadnamenIterator() {
		Set<String> namen = new HashSet<>();
		for (Iterator<String> i = archief.getPadnamenIterator(); i.hasNext(); )
			namen.add(i.next());
		assertEquals(Set.of("priem", "examen-ogp"), namen);
	}
	
	@Test
	void testForEachEenvoudigPad() {
		Set<EenvoudigPad> paden = new HashSet<>();
		archief.forEachEenvoudigPad(p -> paden.add(p));
		assertEquals(Set.of(new EenvoudigPad("priem")), paden);
	}
	
	@Test
	void testGetIngangenStream() {
		Set<Object> elementen = archief.getIngangenStream().collect(Collectors.toSet());
		assertEquals(Set.of(
				new EenvoudigPad("priem"), 6,
				new SamengesteldPad(new EenvoudigPad("datums"), "examen-ogp"), 8
		), elementen);
	}

}
