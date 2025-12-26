package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortStringByAlphabeticalOrder {
    public static void main(String[] args) {
        String[] words = {
                "apple","river","sun","mountain","cloud","phone","coffee","tree","music","dream",
                "storm","ocean","planet","xenon","flower","shadow","energy","stone","forest","light","code",
                "vision","future","voice","paper","glass","earth","star","bridge","fire",
                "wind","rain","story","field","space","airplane","road","mirror","snow","apricot","desert","sky",
                "machine","power","signal","night","storm","world","blade","motion","spark","soul"
        };

        List<String> wordsList = Arrays.asList(words);
        List<String> sortedList = wordsList.stream().sorted(Comparator.naturalOrder()).toList();
        System.out.println("---Ascending order---");
        System.out.println(sortedList);
        System.out.println("---Descending order---");
        sortedList = wordsList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(sortedList);

    }
}
