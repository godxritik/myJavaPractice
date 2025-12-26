package Streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FilteringOutEvenNumbers {
    public static void main(String[] args) {
        List<Integer> nums = IntStream.rangeClosed(1,50).boxed().toList();
        List<Integer> evenNums = nums.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println(evenNums);
    }
}
