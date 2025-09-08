package archieven;

import java.util.Arrays;

public class EenvoudigPad extends Pad {
	
	/**
	 * @post | result == null
	 */
	@Override
	public Pad getOuderpad() {
		return null;
	}
	
	/**
	 * @pre | naam != null
	 * @post | getNaam().equals(naam)
	 */
	public EenvoudigPad(String naam) {
		super(naam);
	}

	/**
	 * @pre | buffer != null
	 * @mutates | buffer
	 * @post | result == 1 + getNaam().length()
	 * @post | result <= buffer.length || Arrays.equals(buffer, old(buffer.clone()))
	 * @post | buffer.length < result || Arrays.equals(buffer, result, buffer.length, old(buffer.clone()), result, buffer.length)
	 * @post | buffer.length < result || String.valueOf(buffer, 0, result).equals("/" + getNaam())
	 */
	@Override
	public int schrijfVerkorteVoorstelling(char[] buffer) {
		int lengte = 1 + getNaam().length();
		if (lengte <= buffer.length) {
			buffer[0] = '/';
			getNaam().getChars(0, getNaam().length(), buffer, 1);
		}
		return lengte;
	}

	@Override
	public boolean equals(Object obj) {
		return super.equals(obj) && obj instanceof EenvoudigPad;
	}
	
}
