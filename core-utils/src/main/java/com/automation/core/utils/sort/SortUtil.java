package com.automation.core.utils.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class SortUtil {

    /**
     * Private constructor for {@link SortUtil} utility class.
     */
    private SortUtil() {
        // Private constructor for {@link SortUtil} utility class.
    }

    /**
     * Sorts the specified list of objects into ascending order, according to the natural ordering of its elements.
     *
     * @param <T>        the class of the objects in the list.
     * @param list       the list to be sorted.
     * @param comparator the comparator to determine the order of the list. A null value indicates that the elements' natural ordering should be used.
     * @return the sorted list.
     */
    public static <T> List<T> sort(final List<T> list, final Comparator<? super T> comparator) {
        var newList = new ArrayList<>(List.copyOf(list));
        newList.sort(comparator);
        return newList;
    }

    /**
     * Shuffles the specified list of objects.
     *
     * @param <T>           the class of the objects in the list.
     * @param unorderedList the list to be shuffled.
     */
    public static <T> List<T> Unordered(List<T> unorderedList) {
        var newList = new ArrayList<>(List.copyOf(unorderedList));
        Collections.shuffle(newList);
        return newList;
    }

    /**
     * Sorts the specified list of objects into ascending order, according to the natural ordering of its elements.
     *
     * @param <T>        the class of the objects in the list.
     * @param list       the list to be sorted.
     * @param comparator the comparator to determine the order of the list. A null value indicates that the elements' natural ordering should be used.
     * @return the sorted list.
     */
    public static <T> List<T> sortAsc(List<T> list, Comparator<? super T> comparator) {
        return sort(list, comparator);
    }

    /**
     * Sorts the specified list of objects into descending order, according to the natural ordering of its elements.
     *
     * @param <T>        the class of the objects in the list.
     * @param list       the list to be sorted.
     * @param comparator the comparator to determine the order of the list. A null value indicates that the elements' natural ordering should be used.
     * @return the sorted list.
     */
    public static <T> List<T> sortDesc(List<T> list, Comparator<? super T> comparator) {
        return sort(list, comparator.reversed());
    }
}
