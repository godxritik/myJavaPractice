package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FirstElementStartingWithA {
    public static void main(String[] args) {
        String[] words = {
                "apple","river","sun","mountain","cloud","phone","coffee","tree","music","dream",
                "storm","ocean","planet","flower","shadow","energy","stone","forest","light","code",
                "vision","future","voice","paper","glass","earth","star","bridge","fire",
                "wind","rain","story","field","space","airplane","road","mirror","snow","apricot","desert","sky",
                "machine","power","signal","night","storm","world","blade","motion","spark","soul"
        };

        List<String> wordList = Arrays.asList(words);

        Optional<String> x = wordList.stream().filter(s -> s.startsWith("x")).findFirst();
        x.ifPresentOrElse(System.out::println, () -> System.out.println("Not found"));

    }
}
