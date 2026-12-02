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

import org.eng.utilities.InReader;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

///
/// @author iulianacosmina on 30/11/2026
///
public class Problem02Test {

    @Test
    void testSampleZero() throws IOException {
        testTheThing("2026/two/sample-00", false);
        testTheThing("2026/two/sample-00", true);
    }

    @Test
    void testSampleOne() throws IOException {
        testTheThing("2026/two/sample-01", false);
        testTheThing("2026/two/sample-01", true);
    }

    @Test
    void testSampleTwo() throws IOException {
        testTheThing("2026/two/sample-02", false);
        testTheThing("2026/two/sample-02", true);
    }

    @Test
    void testSampleThree() throws IOException {
        testTheThing("2026/two/sample-03", false);
        testTheThing("2026/two/sample-03", true);
    }

    @Test // the puzzle entry
    void testSampleFour() throws IOException {
        testTheThing("2026/two/sample-04", false);
        testTheThing("2026/two/sample-04", true);
    }

    @Test // the puzzle entry
    void testSampleFive() throws IOException {
        testTheThing("2026/two/sample-05", false);
        testTheThing("2026/two/sample-05", true);
    }

    @Test // the puzzle entry
    void testSampleSix() throws IOException {
        testTheThing("2026/two/sample-06", false);
        testTheThing("2026/two/sample-06", true);
    }

    @Test // the puzzle entry
    void testSampleSeven() throws IOException {
        testTheThing("2026/two/sample-07", false);
        testTheThing("2026/two/sample-07", true);
    }

    @Test // the puzzle entry
    void testSampleEight() throws IOException {
        testTheThing("2026/two/sample-08", false);
        testTheThing("2026/two/sample-08", true);
    }

    void testTheThing(String filename, boolean p2) throws IOException {
       var program = InReader.text(filename + ".in", this.getClass()).trim();

        var pb = new Problem02();
        var start =  System.nanoTime();
        var out = pb.solve(program, p2);
        var elapsedNanos = System.nanoTime() - start;
        var elapsed = Duration.ofNanos(elapsedNanos);
        IO.println((p2 ? "(P2) >> " : "(P1) >> " ) + elapsed.toNanos() + " ns");

        var expected  = InReader.lines(filename + ".out", this.getClass()).toList();
        if (!p2) {
            assertEquals(Long.parseLong(expected.getFirst()), out);
        } else {
            assertEquals(Long.parseLong(expected.getLast()), out);
        }
    }
}
