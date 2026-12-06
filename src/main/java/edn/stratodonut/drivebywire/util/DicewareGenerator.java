package edn.stratodonut.drivebywire.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class DicewareGenerator {
    private static final List<String> FALLBACK_WORDS = List.of(
            "alpha", "bravo", "charlie", "delta", "echo", "foxtrot", "golf", "hotel",
            "india", "juliet", "kilo", "lima", "mike", "november", "oscar", "papa",
            "quebec", "romeo", "sierra", "tango", "uniform", "victor", "whiskey", "xray",
            "yankee", "zulu", "amber", "beacon", "cipher", "drift", "ember", "falcon",
            "glacier", "harbor", "iron", "jasper", "kinetic", "lantern", "magnet", "nebula",
            "orbit", "piston", "quartz", "radar", "signal", "turbine", "vector", "zenith"
    );

    private static final List<String> words;

    static {
        InputStream fileStream = DicewareGenerator.class.getClassLoader().getResourceAsStream("diceware_eff.txt");
        if (fileStream != null) {
            BufferedReader reader = new BufferedReader(new InputStreamReader(fileStream));
            List<String> loaded = reader.lines().filter(s -> !s.isBlank()).toList();
            words = loaded.isEmpty() ? FALLBACK_WORDS : loaded;
        } else {
            words = FALLBACK_WORDS;
        }
    }

    public static String generate(int wordCount) {
        return ThreadLocalRandom.current()
                .ints(wordCount, 0, words.size())
                .mapToObj(words::get)
                .collect(Collectors.joining("-"));
    }
}
