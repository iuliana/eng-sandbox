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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

///
/// @author iulianacosmina on 29/11/2026
/// Write a program that prints a staircase of size n.
/// [staircase](https://www.hackerrank.com/challenges/staircase/problem?isFullScreen=true)
///
public class StaircaseProblem {

    static void main() throws IOException {
        try(var reader = new BufferedReader(new InputStreamReader(System.in))){
            var nAsStr = reader.readLine().trim();
            try {
                var n = Integer.parseInt(nAsStr);
                if(n < 0 || n > 100) {
                    throw new NumberFormatException("Unsuitable staircase size: " + nAsStr);
                }
                staircase(n);
            } catch (NumberFormatException nfe){
                throw new IllegalArgumentException(nfe.getMessage());
            }
        }
    }

    public static void staircase(int n) {
        var sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append("#");
            System.out.printf("%" + n + "s%n", sb);
        }
    }
}
