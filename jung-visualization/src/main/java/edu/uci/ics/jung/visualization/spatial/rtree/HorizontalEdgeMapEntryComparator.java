package edu.uci.ics.jung.visualization.spatial.rtree;

import java.awt.geom.Rectangle2D;
import java.util.Comparator;
import java.util.Map;

/**
 * A comparator to compare along the x-axis, Map.Entries where the values are Rectangle2D First
 * compare the min x values, then the max x values
 *
 * @author Tom Nelson
 * @param <T>
 */
public class HorizontalEdgeMapEntryComparator<T> implements Comparator<Map.Entry<T, Rectangle2D>> {
  /**
   * Compares its two arguments for order. Returns a negative integer, zero, or a positive integer
   * as the first argument is less than, equal to, or greater than the second.
   *
   * <p>
   *
   * <p>In the foregoing description, the notation {@code sgn(}<i>expression</i>{@code )}
   * designates the mathematical <i>signum</i> function, which is defined to return one of
   * {@code -1}, {@code 0}, or {@code 1} according to whether the value of <i>expression</i> is
   * negative, zero or positive.
   *
   * <p>
   *
   * <p>The implementor must ensure that {@code sgn(compare(x, y)) == -sgn(compare(y, x))} for all
   * {@code x} and {@code y}. (This implies that {@code compare(x, y)} must throw an exception if
   * and only if {@code compare(y, x)} throws an exception.)
   *
   * <p>
   *
   * <p>The implementor must also ensure that the relation is transitive: {@code ((compare(x, y)&gt;0)
   * &amp;&amp; (compare(y, z)&gt;0))} implies {@code compare(x, z)&gt;0}.
   *
   * <p>
   *
   * <p>Finally, the implementor must ensure that {@code compare(x, y)==0} implies that
   * {@code sgn(compare(x, z))==sgn(compare(y, z))} for all {@code z}.
   *
   * <p>
   *
   * <p>It is generally the case, but <i>not</i> strictly required that {@code (compare(x, y)==0) ==
   * (x.equals(y))}. Generally speaking, any comparator that violates this condition should
   * clearly indicate this fact. The recommended language is "Note: this comparator imposes
   * orderings that are inconsistent with equals."
   *
   * @param left the first object to be compared.
   * @param right the second object to be compared.
   * @return a negative integer, zero, or a positive integer as the first argument is less than,
   *     equal to, or greater than the second.
   * @throws NullPointerException if an argument is null and this comparator does not permit null
   *     arguments
   * @throws ClassCastException if the arguments' types prevent them from being compared by this
   *     comparator.
   */
  public int compare(Rectangle2D left, Rectangle2D right) {
    if (left.getMinX() == right.getMinX()) {
      if (left.getMaxX() == right.getMaxX()) return 0;
      if (left.getMaxX() < right.getMaxX()) return -1;
      else return 1;
    } else {
      if (left.getMinX() < right.getMinX()) return -1;
      return 1;
    }
  }

  @Override
  public int compare(Map.Entry<T, Rectangle2D> leftNode, Map.Entry<T, Rectangle2D> rightNode) {
    return compare(leftNode.getValue(), rightNode.getValue());
  }

  public int compare(Node<?> leftNode, Node<?> rightNode) {
    return compare(leftNode.getBounds(), rightNode.getBounds());
  }
}
