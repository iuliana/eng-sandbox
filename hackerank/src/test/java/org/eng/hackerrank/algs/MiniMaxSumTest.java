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
package org.eng.hackerrank.algs;

import org.eng.utilities.InReader;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

///
/// @author iulianacosmina on 01/12/2026
///
public class MiniMaxSumTest {

 @Test
 void test00() throws IOException {
  testTheThing("algs/minimaxsum-00");
 }

 @Test
 void test01() throws IOException {
  testTheThing("algs/minimaxsum-01");
 }

 @Test
 void test02() throws IOException {
  testTheThing("algs/minimaxsum-02");
 }

 void testTheThing(String filename) throws IOException {
  var in = InReader.lines(filename + ".in", this.getClass()).toList();
  var idx = 0;

  var arr = Arrays.stream(in.get(idx++).replaceAll("\\s+$", "").split(" "))
          .map(Long::parseLong)
          .toList();

  var out = MiniMaxSum.solve(arr);
  var expected = Arrays.stream(InReader.text(filename + ".out", this.getClass()).split(" "))
          .map(str -> Long.parseLong(str.trim())).toArray();
  assertEquals(expected[0], out.min);
  assertEquals(expected[1], out.max);
 }


}
