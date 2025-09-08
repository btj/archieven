package archieven;

import java.util.Arrays;

/**
 * @immutable
 */
public abstract class Pad {
	
	/**
	 * @invar | naam != null
	 */
	private final String naam;
	
	Pad(String naam) {
		this.naam = naam;
	}

	public abstract Pad getOuderpad();
	
	/**
	 * @post | result != null
	 */
	public String getNaam() { return naam; }

	/*
	 * We passen hier gedragssubtypering toe.
	 * Hiertoe volstaat het dat de preconditie van de overschrijvende methode
	 * zwakker is dan die van de overschreven methode (of equivalent) en de postconditie
	 * strenger (of equivalent).
	 */
	
	/**
	 * @pre | buffer != null
	 * @mutates | buffer
	 * @post | 0 <= result
	 * @post | result <= buffer.length || Arrays.equals(buffer, old(buffer.clone()))
	 * @post | buffer.length < result || Arrays.equals(buffer, result, buffer.length, old(buffer.clone()), result, buffer.length)
	 */
	public abstract int schrijfVerkorteVoorstelling(char[] buffer);
	
	@Override
	public boolean equals(Object obj) {
		return obj instanceof Pad p && naam.equals(p.naam);
	}
	
	@Override
	public int hashCode() {
		return naam.hashCode();
	}
	
}
