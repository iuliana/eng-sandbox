/*
Freeware License, some rights reserved

Copyright (c) 2026 Iuliana Cosmina

Permission is hereby granted, free of charge, to anyone obtaining a copy
of this software and associated documentation files (the "Software"),
to work with the Software within the limits of freeware distribution and fair use.
This includes the rights to use, copy, and modify the Software for personal use.
Users are also allowed and encouraged to submit corrections and modifications
to the Software for the benefit of other users.

It is not allowed to reuse,  modify, or redistribute the Software for
commercial use in any way, or for a user's educational materials such as books
or blog articles without prior permission from the copyright holder.

The above copyright notice and this permission notice need to be included
in all copies or substantial portions of the software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS OR APRESS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
*/
package org.aoc2026;

import org.eng.utilities.Triple;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import java.util.stream.Stream;

///
/// @author iulianacosmina on 2026-12-03
///
/// once color = 1 instruction , give as little as possible
/// rgbrgbrgbr -> rgb (3) -> rgbrgbrgbr (final gb cut off automatically)
/// ?rv -> vr -> vrv (2)
/// o??v???y -> ovyvo (5) -> ovyvoovy
/// ??bg?v?? -> bnbg (4) -> bvbgbvbg
/// ??b?????  -> b (1) -> bbbbbbbbb
/// ??? -> r (1) -> rrr
/// 16 - total no of instructions to generate barcode
/// fewest no of instructions required to reprint each barcode => add them up
public class Problem04 {

    private static final char[] INSTRUCTIONS = "roygbv".toCharArray();

    Long solve(Stream<String> data, boolean p2) {

        if (p2) {
            var barcode = data.reduce((str1, str2) -> str1 + "" + str2).get();
            return processEvenMoreFucked(barcode);
        }
        return data.map(this::countInstructions)
                .reduce(0L, Long::sum);
    }

    private Long processEvenMoreFucked(String barcode) {
        barcode = reduce(barcode);
        char[] label = barcode.toCharArray();
        // do this sliding window, but maybe match the populated indexes too ?

        int fq = barcode.indexOf("?");
        int minWindow = barcode.substring(0, barcode.lastIndexOf("?", fq)).length() + fq;

        List<String> options = new ArrayList<>();

        int i = fq; // start at the first '?'

        while (i  < label.length) {
            while ( minWindow < barcode.length() - minWindow) {
                var window = barcode.substring(0, minWindow);
                var genBarcode = window.repeat(barcode.length()/window.length() + 1).toCharArray();
                int j = 0; int count = 0;
                while (j < barcode.length()) {
                    if (label[j] == genBarcode[j]) count ++;
                    else if (label[j] == '?' && genBarcode[j] != '?') count ++;
                    else if (label[j] != '?' && genBarcode[j] == '?') count ++;
                    ++j;
                }
                if (count == barcode.length()) {
                    options.add(window);
                }
                minWindow++;
            }
            i++;
        }
        options.sort(Comparator.comparingInt(String::length));
        return (long) options.getFirst().length();
    }

    private Long countInstructions(String barcode) {
        long sum = 0L;

        if (!barcode.contains("?")) {
            sum += processClear(barcode);
        } else if (barcode.contains("?") && (fullFuzzy(barcode) || isAlmostFuzzy(barcode))) {
            //System.out.println("[fuzzy]: " + barcode + " -> " + 1);
            return 1L;
        } else {

            barcode = reduce(barcode);
            if (!barcode.contains("?")) {
                //System.out.println("[reduced]: " + barcode + " -> " + processClear(barcode));
                sum += processClear(barcode);
            } else {
                var ps = processSimple(barcode);
                if (ps != 0) {
                    //System.out.println("[simple]: " + barcode + " -> " + ps);
                    sum += ps;
                } else {
                    sum += processFucked(barcode);
                }
            }
        }
        return sum;
    }

    private int processFucked(String barcode) {
        var missing = extractMissingIndexes(barcode);
        var labelColours = extractUniqueLabelColours(barcode);
        final AtomicInteger partialSum = new AtomicInteger(Integer.MAX_VALUE);
        findMinInstructions(barcode, labelColours, "", missing.length, missing, partialSum);
        var result = partialSum.get();
        //System.out.println("[fucked]: " + barcode + "-> " + result);
        return result;
    }

    private static String genRestoredBarcode(String barcode, String combination, int[] missing) {
        var restoredBarcode = barcode.toCharArray();
        int i = 0;
        for (var idx : missing) {
            restoredBarcode[idx] = combination.charAt(i++);
        }
        return new String(restoredBarcode);
    }

    private void findMinInstructions(String barcode, String labelColours, String pre, int size, int[] missing, AtomicInteger min) {
        if (size == 0) {
            var restoredBarcode = genRestoredBarcode(barcode, pre, missing);
            var val = processClear(restoredBarcode);
            if (val < min.get()) {
                min.set(val);
            }
            return;
        }
        for (int i = 0; i < labelColours.length(); i++) {
            String p = pre + labelColours.charAt(i);
            findMinInstructions(barcode, labelColours, p, size - 1, missing, min);
        }
    }

    private String extractUniqueLabelColours(String barcode) {
        final StringBuilder options = new StringBuilder();
        barcode.replaceAll("\\?", "").chars().distinct().forEach(i -> options.append((char) i));
        return options.toString();
    }

    private int processSimple(String barcode) {
        int sum = 0;
        final var options = extractUniqueLabelColours(barcode);
        if (options.length() + 1 == barcode.length()) { // a single ? left, can be any of them
            sum += barcode.length();
        }
        return sum;
    }

    private int processClear(String barcode) {
        var n = barcode.length();
        var instructions = new StringBuilder();

        int i = 0;
        do {
            instructions.append(barcode.charAt(i++));
            var rem = n % instructions.length();
            var mul = n / instructions.length();
            if (rem > 0) ++mul;

            String resulting = instructions.toString().repeat(mul);
            if (matchFound(barcode, resulting)) {
                //System.out.println("[clear]: " + barcode + " -> " + instructions.length());
                return instructions.length();
            }
        } while (i < n);

        return 0;
    }

    private int[] extractMissingIndexes(String barcode) {
        final List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < barcode.length(); i++) {
            if (barcode.charAt(i) == '?') missing.add(i);
        }
        missing.sort(Integer::compareTo);
        return missing.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }

    private int[] extractPopulatedIndexes(String barcode) {
        final List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < barcode.length(); i++) {
            if (barcode.charAt(i) != '?') missing.add(i);
        }
        missing.sort(Integer::compareTo);
        return missing.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }


    /// all ?..???? and others like it
    private String reduce(String originalBarcode) {
        if (originalBarcode.startsWith("?") || originalBarcode.endsWith("?")) {
            int i = 0;
            int firstChIdx = -1;
            int lastChIdx = -1;

            do {
                if (originalBarcode.charAt(i) != '?') {
                    firstChIdx = i;
                }
                i++;
            } while (firstChIdx < 0);

            i = originalBarcode.length() - 1;
            do {
                if (originalBarcode.charAt(i) != '?') {
                    lastChIdx = i;
                }
                i--;
            } while (lastChIdx < 0);

            return originalBarcode.substring(firstChIdx, lastChIdx + 1);
        }
        return originalBarcode;
    }

    /// all ????
    private boolean fullFuzzy(String barcode) {
        return Pattern.compile("\\?{" + barcode.length() + "}+").matcher(barcode).find();
    }

    /// all ??.?? ..? ??...??  .?.?. etc
    private boolean isAlmostFuzzy(String barcode) {
        for (char c : INSTRUCTIONS) {
            if (fullFuzzy(barcode.replace(c + "", "")))
                return true;
        }
        return false;
    }

    private boolean matchFound(String barcode, String resultingBarcode) {
        ;
        return Pattern.compile(barcode).matcher(resultingBarcode).find();
    }

}
