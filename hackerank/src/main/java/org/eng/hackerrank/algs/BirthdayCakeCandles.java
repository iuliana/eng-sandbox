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
import java.util.Comparator;
import java.util.List;

///
/// @author iulianacosmina on 01/12/2026
/// [Birthday Cake Candles](https://www.hackerrank.com/challenges/birthday-cake-candles/problem?isFullScreen=true)
/// You are in charge of the cake for a child's birthday. It will have one candle for each year of their total age.
/// They will only be able to blow out the tallest of the candles. Your task is to count how many candles are the tallest.
///
public class BirthdayCakeCandles {

    public static int solve(List<Integer> candles) {
        candles.sort((o1, o2) -> (-1) * Integer.compare(o1,o2));
        int count =0;
        int max = candles.getFirst();
        do{
            count++;
            candles.removeFirst();
        } while( !candles.isEmpty() && candles.getFirst() == max);
        return count;
    }
}

class CandlesInput {
    String countAsString;
    List<String> listAsString;

    Integer n;
    List<Integer> candles = new ArrayList<>();

    public CandlesInput(String countAsString, List<String> listAsString) {
        this.countAsString = countAsString;
        this.listAsString = listAsString;
    }

    public void validate(){
        try {
            n = Integer.parseInt(countAsString);
            if(n < 1 || n > 1_00_000) {
                throw new NumberFormatException("Unsuitable no. of items: " + countAsString);
            }

            for (var str : listAsString) {
                var item = Integer.parseInt(str);
                if( item < 1 || item > 10_000_000) {
                    throw new IllegalArgumentException("Unsuitable item: " + item);
                }
                candles.add(item);
            }

        } catch (NumberFormatException nfe){
            throw new IllegalArgumentException(nfe.getMessage());
        }

        if (n != candles.size()) {
            throw new IllegalArgumentException("Malformed input: " +  n + " <> " + candles.size());
        }
    }
}
