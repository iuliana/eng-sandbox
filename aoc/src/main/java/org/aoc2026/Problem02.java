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

import org.eng.utilities.Pair;

import java.util.ArrayList;
///
/// @author iulianacosmina on 30/11/2026
/// [Day Two](https://adventofcode.com/2026/day/2)
/// r -> o = 1
/// x -> x = 6
/// r o y g b v
public class Problem02 {

    CircularLinkedList cll = new CircularLinkedList();

    long solve(String program, boolean p2) {
        long sum = 0;
        "roygbv".chars().forEach(c -> cll.addNode((char) c));
        if (p2) {
            sum = solve(program, sum).left();
        } else {
            for (var i = 0; i < program.length(); i++) {
                var next = program.charAt(i);
                sum += cll.traverse(next, true).left();
            }
        }
        return sum;
    }

    Pair<Long, String> solve(String program, long sum) {
        if (program.isEmpty()) {
            return new Pair<>(sum, null);
        }
        if (program.contains(cll.head.val())) {
            var allMaxDistanceCount = program.chars().filter(c -> c == cll.head.value).count();
            sum += cll.size * allMaxDistanceCount;
            return solve( program.replace(cll.head.val(), ""), sum); // remove all
        } else {
            var max = maxDistanceNode(program);
            sum += max.left();
            cll.head = max.right();
            return solve(program.replaceFirst(cll.head.val(), ""), sum); // remove only the first
        }
    }

    Pair<Integer, Node> maxDistanceNode(String program){
        var mlist = new ArrayList<Pair<Integer,Node>>();
        for (var i = 0; i < program.length(); i++) {
            mlist.add(cll.traverse(program.charAt(i), false));
        }
        mlist.sort((o1, o2) -> Integer.compare(o2.left(), o1.left()));
        return mlist.getFirst();
    }

    static class Node {

        char value;
        Node next;

        public Node(char value) {
            this.value = value;
        }

        public String val() {
            return value + "";
        }
    }

    static class CircularLinkedList {
        Node head = null;
        Node tail = null;
        int size = 0;

        public void addNode(char value) {
            var newNode = new Node(value);

            if (head == null) {
                head = newNode;
            } else {
                tail.next = newNode;
            }

            tail = newNode;
            tail.next = head;
            size++;
        }

        public Pair<Integer, Node> traverse(char nextCh, boolean changeHead) {
            int sum = 0;
            var currentNode = head;

            if (currentNode.value == nextCh) {
                return new Pair<>(size, currentNode); // fast exit
            }
            return traverse(nextCh,changeHead, sum, currentNode.next);
        }

        public Pair<Integer, Node> traverse(char nextCh, boolean changeHead, Integer sum, Node currentNode) {
            sum++;
            if (currentNode.value == nextCh) {
                if (changeHead) {
                    head = currentNode; // moving the head
                }
                return new Pair<>(sum, currentNode);
            }
            return traverse(nextCh, changeHead, sum, currentNode.next);
        }
    }
}
