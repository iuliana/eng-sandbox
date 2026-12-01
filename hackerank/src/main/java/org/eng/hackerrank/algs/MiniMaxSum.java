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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

///
/// @author iulianacosmina on 30/11/2026
/// [Mini-Max Sum](https://www.hackerrank.com/challenges/mini-max-sum/problem?isFullScreen=true)
/// Given five positive integers, find the minimum and maximum values that can be calculated by summing exactly four of the five integers.
/// Then print the respective minimum and maximum values as a single line of two space-separated long integers.
/// combinations of 5 taken by 4
public class MiniMaxSum {
    public static Pair solve(List<Long> arr) {
        if( arr.size() !=5) {
            throw new IllegalArgumentException("Malformed input!");
        }
        var sums = new ArrayList<Long>();
        int k =4;
        for (int i = 0; i < 5; i++, k--) {
            long sum =0;
            for (int j = 0; j < 5; j++) {
                if (j != k) {
                    sum = sum+ arr.get(j);
                }
            }
            sums.add(sum);
        }

        long min = Collections.min(sums);
        long max = Collections.max(sums);
       return Pair.of(min, max);
    }
}

class Pair {

    long min;
    long max;

    public Pair(long min, long max) {
        this.min = min;
        this.max = max;
    }

    public static Pair of(long min, long max){
        return new Pair(min, max);
    }
}
