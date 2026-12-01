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
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

///
/// @author iulianacosmina on 30/11/2026
///
public class Problem01Test {

    @Test
    void testSampleZero() throws IOException {
        testTheThing("2026/one/sample-00", false, true);
        testTheThing("2026/one/sample-00", true, true);
    }

    @Test
    void testSampleOne() throws IOException {
        testTheThing("2026/one/sample-01", false, true);
        testTheThing("2026/one/sample-01", true, true);
    }

    ///
    /// @throws IOException
    /// Classic
    /// >> Duration [most common]:  6854875 ms
    /// >> Duration [least common]: 2736042 ms
    /// Radix
    /// >> Duration [most common]:  6799875 ms
    /// >> Duration [least common]: 2775458 ms
    //@Test
    @RepeatedTest( 1_000_000)
    void testSampleTwo() throws IOException {
        testTheThing("2026/one/sample-02", false, true);
        testTheThing("2026/one/sample-02", false, false);
        testTheThing("2026/one/sample-02", true, true);
        testTheThing("2026/one/sample-02", true, false);
    }

    void testTheThing(String filename, boolean leastCommon, boolean classic) throws IOException {
        var start =  System.nanoTime();
        var data = InReader.lines(filename + ".in", this.getClass());

        var pb = new Problem01(data);
        var out = pb.solve( leastCommon, classic);
        var elapsedNanos = System.nanoTime() - start;
        var elapsed = Duration.ofNanos(elapsedNanos);
        log(leastCommon, classic, elapsed.toNanos());
        IO.println((classic ? "(Classic)>> " : "(Radix)  >> " ) + (!leastCommon ? "[most common]:  " : "[least common]: ") + elapsed.toNanos() + " ns");

        var expected  = InReader.lines(filename + ".out", this.getClass()).toList();
        if (!leastCommon) {
            assertEquals(Long.parseLong(expected.getFirst()), out);
        } else {
            assertEquals(Long.parseLong(expected.getLast()), out);
        }
    }

    static void log(boolean leastCommon, boolean classic, long nano) {
        String fn = "///Users/iulianacosmina/.work-mine/eng-sandbox/aoc/src/test/resources/benchmark/one/"
                + (classic ? "classic" : "radix") + "_" + (leastCommon ? "lc" : "mc") + ".out";

        try {
            var path = Path.of(fn);
            if (!Files.exists(path)) {
                Files.createFile(path);
            }
            Files.writeString(path, nano + System.lineSeparator(), StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
