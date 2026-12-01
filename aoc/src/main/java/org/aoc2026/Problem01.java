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
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

///
/// @author iulianacosmina on 30/11/2026
/// Day One](https://adventofcode.com/2026/day/1)
///
public class Problem01 {

    public Problem01(Stream<String> input) {
        this.input = input;
    }

    Stream<String> input;
    List<Data> ids = new ArrayList<>();


    Long solve(int max){
        input.forEach(item -> {
            validate(item);
            var data = new Data(item);
            int idx = ids.indexOf(data);
            if (idx != -1) {
                ids.get(idx).increment();
            } else {
                ids.add(data);
            }
        });
        ids.sort(Comparator.comparingLong(o -> o.count));

        var n = 3;
        long mult = 1;
        int start = max > 0 ? 0 : ids.size() - n;
        int end = max > 0 ? n : ids.size();

        for (int i = start; i < end; i++) {
            mult = mult * Long.parseLong(ids.get(i).id);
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

    static class Data {
        String id;
        Long count = 1L;

        public Data(String id) {
            this.id = id;
        }

        public void increment(){
            count = count + 1;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Data data = (Data) o;
            return Objects.equals(id, data.id);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(id);
        }


        @Override
        public String toString() {
            return "{" +
                    "id='" + id + '\'' +
                    ", count=" + count +
                    '}';
        }
    }
}
