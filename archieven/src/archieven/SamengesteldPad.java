package archieven;

import java.util.Arrays;
import java.util.Objects;

public class SamengesteldPad extends Pad {
	
	/**
	 * @invar | ouderpad != null
	 */
	private final Pad ouderpad;
	
	/**
	 * @post | result != null
	 */
	@Override
	public Pad getOuderpad() {
		return ouderpad;
	}

	/**
	 * @throws IllegalArgumentException | ouderpad == null
	 * @throws IllegalArgumentException | naam == null
	 * @post | getOuderpad().equals(ouderpad)
	 * @post | getNaam().equals(naam)
	 */
	public SamengesteldPad(Pad ouderpad, String naam) {
		super(naam);
		
		// Vanaf JDK 25 (beschikbaar vanaf 16 september 2025),
		// met de nieuwe feature "Flexible constructor bodies",
		// kunnen deze controles vóór de super-oproep geplaatst worden.
		if (ouderpad == null)
			throw new IllegalArgumentException("`ouderpad` is null");
		if (naam == null)
			throw new IllegalArgumentException("`naam` is null");
		
		this.ouderpad = ouderpad;
	}
	
	/**
	 * @throws IllegalArgumentException | buffer == null
	 * @mutates | buffer
	 * @post | result == 4 + getNaam().length()
	 * @post | result <= buffer.length || Arrays.equals(buffer, old(buffer.clone()))
	 * @post | buffer.length < result || Arrays.equals(buffer, result, buffer.length, old(buffer.clone()), result, buffer.length)
	 * @post | buffer.length < result || String.valueOf(buffer, 0, result).equals(".../" + getNaam())
	 */
	@Override
	public int schrijfVerkorteVoorstelling(char[] buffer) {
		if (buffer == null)
			throw new IllegalArgumentException("`buffer` is null");
		
		int lengte = 4 + getNaam().length();
		if (lengte <= buffer.length) {
			".../".getChars(0, 4, buffer, 0);
			getNaam().getChars(0, getNaam().length(), buffer, 4);
		}
		return lengte;
	}
	
	@Override
	public boolean equals(Object obj) {
		return super.equals(obj) && obj instanceof SamengesteldPad p && ouderpad.equals(p.ouderpad);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(super.hashCode(), ouderpad); 
	}

}
