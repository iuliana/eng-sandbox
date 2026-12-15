package org.aoc2023;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TrebuchetDay1 {
    public static void main(String... args) throws IOException {
       var sum =  Files
                .readAllLines(Path.of("/Users/iuliana/.work-mine/jdk21-parent-project/child-two-project/src/main/resources/input.txt"))
                .stream()
                .map(l -> {
                    StringBuilder first = new StringBuilder();
                    StringBuilder last = new StringBuilder();

                    for (int i = 0; i < l.length()-1; i++) {
                        if(first.toString().isBlank() && (l.charAt(i) + "").matches("-?\\d+")) {
                            first.append(l.charAt(i));
                            break;
                        }
                    }

                    for (int i = l.length()-1; i > 0; i--) {
                        if(last.toString().isBlank() && (l.charAt(i) + "").matches("-?\\d+")) {
                            last.append(l.charAt(i));
                            break;
                        }
                    }

                    if (first.toString().isBlank() && !last.toString().isBlank()) {
                        first.append(last);
                    }
                    if (last.toString().isBlank() && !first.toString().isBlank()) {
                        last.append(first);
                    }
                    System.out.println(l + ": " + (first+ last.toString()));
                    return  Integer.parseInt(first+ last.toString());
                }).reduce(Integer::sum);

        System.out.println(sum);
    }
}
