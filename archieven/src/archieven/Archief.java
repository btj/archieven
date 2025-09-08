package archieven;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;

import logicalcollections.LogicalSet;

public class Archief {
	
	/**
	 * @representationObject
	 * @representationObjects | ingangen.values()
	 * 
	 * @invar | ingangen != null
	 * @invar | ingangen.entrySet().stream().allMatch(e -> e.getKey() != null && e.getValue() != null)
	 */
	private final Map<Pad, byte[]> ingangen = new HashMap<>();
	
	/**
	 * @post | result != null
	 * @post | result.entrySet().stream().allMatch(e -> e.getKey() != null && e.getValue() != null)
	 * @creates | result, ...result.values()
	 */
	public Map<Pad, byte[]> getIngangen() {
		Map<Pad, byte[]> result = new HashMap<>();
		for (var ingang : ingangen.entrySet())
			result.put(ingang.getKey(), ingang.getValue().clone());
		return result;
	}
	
	/**
	 * @pre | ingangen != null
	 * @pre | ingangen.entrySet().stream().allMatch(e -> e.getKey() != null && e.getValue() != null)
	 * @inspects | ingangen, ...ingangen.values()
	 * @post | getIngangen().keySet().equals(ingangen.keySet())
	 * @post | getIngangen().entrySet().stream().allMatch(e -> Arrays.equals(e.getValue(), ingangen.get(e.getKey())))
	 */
	public Archief(Map<Pad, byte[]> ingangen) {
		for (var ingang : ingangen.entrySet())
			this.ingangen.put(ingang.getKey(), ingang.getValue().clone());
	}
	
	/**
	 * @pre | pad != null
	 * @pre | bytes != null
	 * @pre | !getIngangen().containsKey(pad)
	 * @inspects | bytes
	 * @mutates | this
	 * @post | getIngangen().keySet().equals(LogicalSet.plus(old(getIngangen()).keySet(), pad))
	 * @post | Arrays.equals(getIngangen().get(pad), bytes)
	 * @post | old(getIngangen()).entrySet().stream().allMatch(e ->
	 *       |     Arrays.equals(getIngangen().get(e.getKey()), e.getValue())
	 *       | )
	 */
	public void voegIngangToe(Pad pad, byte[] bytes) {
		ingangen.put(pad, bytes.clone());
	}
	
	/**
	 * @pre | pad != null
	 * @pre | getIngangen().containsKey(pad)
	 * @mutates | this
	 * @post | getIngangen().keySet().equals(LogicalSet.minus(old(getIngangen()).keySet(), pad))
	 * @post | getIngangen().entrySet().stream().allMatch(e ->
	 *       |      Arrays.equals(old(getIngangen()).get(e.getKey()), e.getValue())
	 *       | )
	 */
	public void verwijderIngang(Pad pad) {
		ingangen.remove(pad);
	}
	
	public Iterator<String> getPadnamenIterator() {
		return new Iterator<String>() {
			Iterator<Pad> padIterator = ingangen.keySet().iterator();

			@Override
			public boolean hasNext() {
				return padIterator.hasNext();
			}

			@Override
			public String next() {
				return padIterator.next().getNaam();
			}
		};
	}
	
	public void forEachEenvoudigPad(Consumer<? super EenvoudigPad> consumer) {
		for (var pad : ingangen.keySet())
			if (pad instanceof EenvoudigPad p)
				consumer.accept(p);
	}
	
	public Stream<Object> getIngangenStream() {
		return ingangen.entrySet().stream().flatMap(e -> Stream.of(e.getKey(), e.getValue().length));
	}

}
