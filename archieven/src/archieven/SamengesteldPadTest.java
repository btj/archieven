package archieven;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SamengesteldPadTest {
	
	SamengesteldPad pad = new SamengesteldPad(new EenvoudigPad("hallo"), "daag");

	@Test
	void testConstructor() {
		assertEquals(new EenvoudigPad("hallo"), pad.getOuderpad());
		assertEquals("daag", pad.getNaam());
	}
	
	@Test
	void testSchrijfVerkorteVoorstelling_grootGenoeg() {
		char[] buffer = {10, 20, 30, 40, 50, 60, 70, 80, 90};
		assertEquals(8, pad.schrijfVerkorteVoorstelling(buffer));
		assertArrayEquals(new char[] {'.', '.', '.', '/', 'd', 'a', 'a', 'g', 90}, buffer);
	}
	
	@Test
	void testSchrijfVerkorteVoorstelling_teKlein() {
		char[] buffer = {10, 20, 30, 40, 50};
		assertEquals(8, pad.schrijfVerkorteVoorstelling(buffer));
		assertArrayEquals(new char[] {10, 20, 30, 40, 50}, buffer);
	}
	
	@Test
	void testEquals() {
		assertEquals(pad, new SamengesteldPad(
				new EenvoudigPad(String.valueOf(new char[] {'h', 'a', 'l', 'l', 'o'})),
				String.valueOf(new char[] {'d', 'a', 'a', 'g'})
		));
		assertNotEquals(pad, new EenvoudigPad("daag"));
		assertNotEquals(pad, new SamengesteldPad(new EenvoudigPad("daag"), "daag"));
	}

}
