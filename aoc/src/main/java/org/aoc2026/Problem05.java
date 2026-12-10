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

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;

import static org.aoc2026.Button.matchesDigit;
import static org.aoc2026.Button.matchesFct;
import static org.aoc2026.Button.matchesOp;

enum Type {
    NOP,
    DIV,
    MUL,
    REPL,
    OCT,
    BKSP
}

record Button (Type op, Integer operand1, Integer operand2) implements Comparable<Button>{

    @Override
    public int compareTo(Button o) {
        return Integer.compare(op.ordinal(), o.op.ordinal());
    }

    @Override
    public String toString() {
        return switch(op) {
            case NOP -> "[" + operand1 + "]";
            case MUL -> "[*" + operand1 + "]";
            case DIV -> "[/" + operand1 + "]";
            case OCT, BKSP -> "["+ op.name().toLowerCase() +"]";
            case REPL -> "[" + operand1 + "->" + operand2 + "]";
        };
    }

    static boolean matchesDigit(String s){
        return s.matches("^\\d$");
    }

    static boolean matchesOp(String s){
        return s.matches("^.\\d$");
    }

    static boolean matchesFct(String s) {
        return s.matches("^[a-z]+$");
    }
}

///
/// @author iulianacosmina on 2026-12-08
/// [Problem 5](https://adventofcode.com/2026/day/5)
///
public class Problem05 {

    ConcurrentLinkedDeque<String> methods = new ConcurrentLinkedDeque<>();

    long solve( String data, boolean p2) {
        var buttons = getButtonStream(data);
        Set<Integer> nos = new HashSet<>();

        if (p2) {
            long sum = 0L;
            long prev;
            int j = 0;
            do {
                prev = sum;
                if (methods.isEmpty()) {
                    variations2(buttons, "", buttons.length, nos, p2);
                } else {
                    for (var pre : methods) {
                        variations2(buttons, pre, j, nos, p2);
                    }
                }
                sum = (long) nos.stream().reduce(0, Integer::sum);
                j++;
            } while (sum != prev);
            return sum;
        } else {
            variations2(buttons, "", 3, nos, p2);
            return (long) nos.stream().reduce(0, Integer::sum);
        }
    }

    private static Button[] getButtonStream(String data) {
        var arrStr = data.split(" ");
        var arr = new Button[arrStr.length];
        for (int i = 0; i < arrStr.length; i++) {
            var s =  arrStr[i].trim().replace("[", "").replace("]", "");
            if (matchesDigit(s)) {
                arr[i] = new Button(Type.NOP, Integer.parseInt(s), null);
            } else if (matchesOp(s)) {
                arr[i] = new Button((s.charAt(0) + "").equals("/") ? Type.DIV : Type.MUL, Integer.parseInt(s.charAt(1) + ""), null); // probably change how we get the digits
            } else if (matchesFct(s)) {
                arr[i] = new Button(Type.valueOf(s.toUpperCase()), null, null);
            } else {
                arr[i] = new Button(Type.REPL, Integer.parseInt(s.charAt(0) + ""), Integer.parseInt(s.charAt(3) + "")); // probably change how we get the digits
            }
        }
        return arr;
    }

    void variations2(Button[] x, String pre, int len, Collection<Integer> results, boolean p2) {
        if(len == 0) {
            int p = computePress(pre, p2);
            if (p != 0 && !results.contains(p)) {
                results.add(p);
                methods.add(pre);
            }
            return;
        }
        for (Button button : x) {
            String p = pre + button + " ";
            variations2(x, p, len - 1, results, p2);
        }
    }

    int computePress(String pre, boolean p2) {
        var presses = getButtonStream(pre);
        int screen = 0;
        for (Button press : presses) {
            var prevScreenVal = screen;
            switch (press.op()) {
                case NOP -> screen = screen * 10 + press.operand1();
                case MUL -> screen = screen * press.operand1();
                case DIV -> screen = Math.floorDiv(screen, press.operand1());
                case OCT -> screen = decimalToOctal(screen);
                case BKSP -> screen = Math.floorDiv(screen, 10);
                case REPL -> screen = xReplY(screen, press.operand1(), press.operand2());
            }
            if (p2 && screen / 10_000 >= 1) {
                screen = prevScreenVal;
            }
        }
        return screen;
    }

    public static int decimalToOctal(int decimal) {
        int octalNumber = 0, i = 1;
        while (decimal != 0) {
            octalNumber += (decimal % 8) * i;
            decimal /= 8;
            i *= 10;
        }
        return octalNumber;
    }

    public static int xReplY(int number, int x, int y){
        List<Integer> queue = new ArrayList<>();
        do {
            int digit = number % 10;
            number =  number / 10;
            if(digit == x) digit = y;
            queue.add(digit);
        } while ( number != 0);


        do {
            int digit = queue.removeLast();
            number =  number * 10 + digit;
        } while (!queue.isEmpty());

        return number;
    }

}
