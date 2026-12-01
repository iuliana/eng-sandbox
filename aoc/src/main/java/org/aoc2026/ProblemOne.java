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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.stream.Stream;

///
/// @author iulianacosmina on 30/11/2026
///
public class ProblemOne {

    public ProblemOne(Stream<String> input) {
        this.input = input;
    }

    Stream<String> input;
    Map<String, Long> ids = new HashMap<>();

 static void main() {
    var pb = new ProblemOne(Stream.of());

 }

 Object solve(int max){
     input.forEach(item -> {
        validate(item);
         ids.merge(item, 1L, Long::sum);
     });

     var itemsSet = new ArrayList<>(ids.entrySet());
     itemsSet.sort((o1, o2) -> max * Long.compare(o1.getValue(), o2.getValue()));
     var n = 3;
     long mult = 1;
     Iterator<Map.Entry<String,Long>> iterator = itemsSet.iterator();
     for (int i = 0; i < n; i++) {
         mult = mult * Long.parseLong(iterator.next().getKey());
     }

     return mult;
 }

 void validate( final String itemIdStr){
     try {
         Long.parseLong(itemIdStr);
     } catch (NumberFormatException nfe){
         throw new IllegalArgumentException(nfe.getMessage());
     }
    }
}
