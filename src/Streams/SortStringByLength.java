package Streams;

import java.util.Arrays;
import java.util.List;

public class SortStringByLength {
    public static void main(String[] args) {
        String[] words = {
                "apple","river","sun","mountain","cloud","phone","coffee","tree","music","dream",
                "storm","ocean","planet","flower","shadow","energy","stone","forest","light","code",
                "vision","future","voice","paper","glass","earth","star","bridge","fire",
                "wind","rain","story","field","space","airplane","road","mirror","snow","apricot","desert","sky",
                "machine","power","signal","night","storm","world","blade","motion","spark","soul"
        };

        List<String> wordsList = Arrays.asList(words);
        System.out.println("---Ascending Order---");
        List<String> sortedList = wordsList.stream()
                .sorted((o1, o2) -> o1.length() - o2.length())
                .toList();
        System.out.println(sortedList);

        System.out.println("---Descending Order---");
        sortedList = wordsList.stream().sorted((o1, o2) -> o2.length() - o1.length()).toList();
        System.out.println(sortedList);
    }
}
