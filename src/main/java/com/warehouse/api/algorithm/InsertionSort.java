package com.warehouse.api.algorithm;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InsertionSort {

    public static <T> List<T> sort(
            List<T> items,
            Comparator<T> comparator) {

        List<T> result = new ArrayList<>(items);

        for (int i = 1; i < result.size(); i++) {

            T current = result.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    comparator.compare(result.get(j), current) > 0) {

                result.set(j + 1, result.get(j));
                j--;
            }

            result.set(j + 1, current);
        }

        return result;
    }
}
