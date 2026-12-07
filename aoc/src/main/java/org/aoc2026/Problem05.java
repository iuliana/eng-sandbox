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
import java.util.Arrays;
import java.util.List;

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
}

///
/// @author iulianacosmina on 2026-12-08
/// [Problem 5](https://adventofcode.com/2026/day/5)
///
public class Problem05 {

    Long solve( String data, boolean p2) {
        var items = Arrays.stream(data.split(" "))
                .map(s -> s.trim().replace("[", "").replace("]", ""))
                .map(s -> {
                    if (s.matches("^\\d{1}$")) {
                        return new Button(Type.NOP, Integer.parseInt(s), null);
                    } else if (s.matches("^.\\d{1}$")) {
                        return new Button((s.charAt(0) + "").equals("/") ? Type.DIV : Type.MUL, Integer.parseInt(s.charAt(1) + ""), null);
                    } else if (s.matches("^[a-z]+$")) {
                        return new Button(Type.valueOf(s.toUpperCase()), null, null);
                    }
                    return new Button(Type.REPL, Integer.parseInt(s.charAt(0) + ""), Integer.parseInt(s.charAt(3) + ""));
                })
                .sorted()
                .toList();

        var maxPress = 3;
        var screen = "0";

        var buttons = new ArrayList<>(items);

        int i = 0;
        while (i < maxPress) {
            while (buttons.get(i).op() == Type.NOP) {
                var digit = buttons.remove(i);
                ++i;
                var press = maxPress - i;
                List<List<Button>> btn = new ArrayList<>();
                variations(buttons, new ArrayList<>(), press, btn);
                btn.forEach(l -> System.out.println(l));

                buttons.add(i, digit);
            }
            ++i;
         }
        return 0L;
    }

    static void variations(List<Button> x, List<Button> combi, int len, List<List<Button>> btn) {
        if(len == 0) {
            btn.add(new ArrayList<>(combi));
            combi.clear();
            return;
        }
        for(int i=0;i<x.size();i++) {
            var p = x.get(i);
            combi.add(p);
            variations(x, combi,len-1, btn);
        }
    }

}
