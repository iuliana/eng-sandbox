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
/// @author iulianacosmina on 02/12/2026
///
public class Problem03Test {

    @Test
    void testSampleZero() throws IOException {
        testTheThing("2026/three/sample-00", false);
        testTheThing("2026/three/sample-00", true);
    }

    @Test
    void testSampleOne() throws IOException {
        testTheThing("2026/three/sample-01", false);
    }

    @Test
    void testSampleTwo() throws IOException {
        testTheThing("2026/three/sample-02", false);
    }


    @Test
    void testSampleThree() throws IOException {
        testTheThing("2026/three/sample-03", false);
    }


    @Test
    void testSampleFour() throws IOException {
        testTheThing("2026/three/sample-04", false);
    }


    @Test
    void testSampleFive() throws IOException {
        testTheThing("2026/three/sample-05", false);
    }


    @Test
    void testSampleSix() throws IOException {
        testTheThing("2026/three/sample-06", false);
    }


    @Test
    void testSampleSeven() throws IOException {
        testTheThing("2026/three/sample-07", false);
    }


    @Test
    void testSampleEight() throws IOException {
        testTheThing("2026/three/sample-08", false);
    }


    @Test
    void testSampleNine() throws IOException {
        testTheThing("2026/three/sample-09", false);
    }


    // puzzle sample
    @Test
    void testSampleTen() throws IOException {
        testTheThing("2026/three/sample-10", false);
        testTheThing("2026/three/sample-10", true);
    }

    @Test
    void testSampleEleven() throws IOException {
        testTheThing("2026/three/sample-11", true);
    }

    @Test
    void testSampleTwelve() throws IOException {
        testTheThing("2026/three/sample-12", true);
    }

    @Test
    void testSampleThirteen() throws IOException {
        testTheThing("2026/three/sample-13", true);
    }

    @Test
    void testSampleFourteen() throws IOException {
        testTheThing("2026/three/sample-14", true);
    }

    @Test
    void testSampleFifteen() throws IOException {
        testTheThing("2026/three/sample-15", true);
    }

    @Test
    void testSampleSixteen() throws IOException {
        testTheThing("2026/three/sample-16", true);
    }

    @Test
    void testSampleSeventeen() throws IOException {
        testTheThing("2026/three/sample-17", true);
    }

    void testTheThing(String filename, boolean p2) throws IOException {
        var data = InReader.squareCharMatrix(filename + ".in", this.getClass());

      /* for (int i = 0; i < data.length ; i++) {
            for (int j = 0; j < data.length; j++) {
                System.out.print(data[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data.length; j++) {
                System.out.printf("[%d, %d] ", i, j);
            }
            System.out.println();
        }*/

        var pb = new Problem03();
        var start =  System.nanoTime();

        var out = pb.solve(data, p2);

        var elapsedNanos = System.nanoTime() - start;
        var elapsed = Duration.ofNanos(elapsedNanos);
        //IO.println((p2 ? "(P2) >> " : "(P1) >> " ) + elapsed.toNanos() + " ns");
        IO.println((p2 ? "(P2) >> " : "(P1) >> " ) + elapsed.toNanos() /1_000_000 + " ms");

        var expected  = InReader.lines(filename + ".out", this.getClass()).toList();
        if (!p2) {
            assertEquals(Long.parseLong(expected.getFirst()), out);
        } else {
            assertEquals(Long.parseLong(expected.getLast()), out);
        }
    }
}
