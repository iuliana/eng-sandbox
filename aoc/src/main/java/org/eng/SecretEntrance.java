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
package org.eng;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

///
/// @author iulianacosmina on 29/11/2026
/// [Day One](https://adventofcode.com/2025/day/1)
/// the dial are the numbers 0 through 99 in order
/// Input: a sequence of rotations, one per line, which tell you how to open the safe
/// A rotation starts with an L or R which indicates whether the rotation should be to the left (toward lower numbers) or to the right (toward higher numbers).
/// Then, the rotation has a distance value which indicates how many clicks the dial should be rotated in that direction.
/// Ex: If the dial were pointing at 11, a rotation of R8 would cause the dial to point at 19. After that, a rotation of L19 would cause it to point at 0.
/// The dial starts by pointing at 50.
/// The actual password is the number of times the dial is left pointing at 0 after any rotation in the sequence.
public class SecretEntrance {


    static void main() throws IOException {
         // L  -> current - value = res ; res < 0 ?  100 - res : res => current

        var se = new SecretEntrance();
        var password = se.solve("safe-input1.txt");
        IO.println("Password: " + password);
    }

    int solve(final String filename) throws IOException {
        var lines = SecretEntrance.lines(filename, this.getClass()).toList();
        var in = new SecretEntranceInput(lines);
        in.validate();
        var rotations = in.input;
        var current = 50;
        var password = 0;

        for(var r : rotations) {
            var rx = r.rotations() > 100 ? r.rotations() % 100 : r.rotations() ; // dial as 100 positions, so we eliminate them from the original number of rotations.
            IO.print(current + " -> ");
            if (r.direction() == Direction.LEFT) {
                var r1 = current - rx;
                current = r1 < 0 ? 100 + r1 : r1;
            } else {
                var r2 = current + rx;
                current = r2 < 99? r2 : r2 - 100;
            }
            if (current == 0) password++;
            IO.println(r.direction().toString() + r.rotations() + " -> " + current);
        }
        return password;
    }

    public static Stream<String> lines(String fileName, Class c) throws IOException {
        return Files.lines(Path.of(c.getClassLoader().getResource(fileName).getPath()), StandardCharsets.UTF_8);
    }

}

record Rotation(Direction direction, int rotations) { }

enum Direction {
    LEFT, // -
    RIGHT; // +

    public static Direction fromString(String str) {
        if("L". equals(str))
            return LEFT;
        else  if("R". equals(str))
            return RIGHT;
        throw new IllegalArgumentException("Direction Unknown: " + str);
    }
}

class SecretEntranceInput {
    List<String> listAsString;

    List<Rotation> input = new ArrayList<>();

    public SecretEntranceInput(List<String> listAsString) {
        this.listAsString = listAsString;
    }

    public void validate(){
        try {
            for (var str : listAsString) {
                var dd = (str.charAt(0) + "");
                var no =  Integer.parseInt(str.replaceFirst(dd, ""));
                if( no < 0 ) {
                    throw new IllegalArgumentException("Unsuitable rotation number: " + no);
                }
                input.add(new Rotation(Direction.fromString(dd.toUpperCase()), no));
            }
        } catch (Exception e){
            throw new IllegalArgumentException("Malformed input: " + e.getMessage());
        }

    }

}
