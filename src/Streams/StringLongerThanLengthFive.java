package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringLongerThanLengthFive {
    public static void main(String[] args) {
        String[] words = {
                "apple","river","sun","mountain","cloud","phone","coffee","tree","music","dream",
                "storm","ocean","planet","flower","shadow","energy","stone","forest","light","code",
                "vision","future","voice","paper","glass","earth","star","bridge","fire",
                "wind","rain","story","field","space","road","mirror","snow","desert","sky",
                "machine","power","signal","night","storm","world","blade","motion","spark","soul"
        };

        List<String> wordList = Arrays.asList(words);
        List<String> longerStrings = wordList.stream().filter(s -> s.length() > 5).toList();

        System.out.println(longerStrings);
    }
}
