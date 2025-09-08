package archieven;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class EenvoudigPadTest {
	
	EenvoudigPad pad = new EenvoudigPad("hallo");

	@Test
	void testConstructor() {
		assertEquals("hallo", pad.getNaam());
		assertNull(pad.getOuderpad());
	}
	
	@Test
	void testSchrijfVerkorteVoorstelling_grootGenoeg() {
		char[] buffer = {10, 20, 30, 40, 50, 60, 70, 80};
		assertEquals(6, pad.schrijfVerkorteVoorstelling(buffer));
		assertArrayEquals(new char[] {'/', 'h', 'a', 'l', 'l', 'o', 70, 80}, buffer);
	}
	
	@Test
	void testSchrijfVerkorteVoorstelling_teKlein() {
		char[] buffer = {10, 20, 30, 40, 50};
		assertEquals(6, pad.schrijfVerkorteVoorstelling(buffer));
		assertArrayEquals(new char[] {10, 20, 30, 40, 50}, buffer);
	}
	
	@Test
	void testEquals() {
		assertEquals(pad, new EenvoudigPad(String.valueOf(new char[] {'h', 'a', 'l', 'l', 'o'})));
		assertNotEquals(pad, new EenvoudigPad("hello"));
		assertNotEquals(pad, new SamengesteldPad(pad, "hello"));
	}

}
