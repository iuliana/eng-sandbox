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
import java.util.List;

///
/// @author iulianacosmina on 30/11/2026
/// [Day Two](https://adventofcode.com/2026/day/2)
/// r -> o = 1
/// x -> x = 6
/// r o y g b v
public class Problem02 {

    CircularLinkedList cll = new CircularLinkedList();

    long solve(String program, boolean v2) {
        "roygbv".chars().forEach(c -> cll.addNode((char) c));

        char start = cll.headVal();
        long sum = 0;
        if (v2) {
            String reducedProgram = program;
            if (program.contains("r")) { // adding all r -> r
                var allMaxDistance = program.chars().filter(c -> c == cll.headVal()).count();
                sum = cll.size * allMaxDistance;
                reducedProgram = program.replace("r", "");
            }
            while (!reducedProgram.isEmpty()) {
                var mlist = allDistances(start, reducedProgram);
                if (mlist.getFirst().value() == start) {
                    while (mlist.getFirst().value() == start) { // adding all x -> x
                        sum += cll.size;
                        mlist.removeFirst();
                        if (mlist.isEmpty()) return sum;
                    }
                    reducedProgram = reducedProgram.replace(start +"", ""); // start does not change
                } else {
                    var max = mlist.getFirst();
                    sum += max.distance();
                    start = max.value();
                    reducedProgram = reducedProgram.replaceFirst(start +"", ""); // replace only the first one
                }
            }
        } else {
            for (var i = 0; i < program.length(); i++) {
                var next = program.charAt(i);
                sum += cll.traverse(start, next);
                start = next;
            }
        }
        return sum;
    }

    List<Pair> allDistances(char start, String reducedProgram){
        var mlist = new ArrayList<Pair>();
        for (var i = 0; i < reducedProgram.length(); i++) {
            var next = reducedProgram.charAt(i);
            mlist.add(new Pair(next, cll.traverse(start, next)));
        }
        mlist.sort((o1, o2) -> Integer.compare(o2.distance(), o1.distance()));
        return mlist;
    }
}

record Pair (char value, int distance) {}

class Node {

    char value;
    Node nextNode;

    public Node(char value) {
        this.value = value;
    }

}


class CircularLinkedList {
    Node head = null;
    Node tail = null;
    int size = 0;

    public void addNode(char value) {
        var newNode = new Node(value);

        if (head == null) {
            head = newNode;
        } else {
            tail.nextNode = newNode;
        }

        tail = newNode;
        tail.nextNode = head;
        size++;
    }

    public char headVal (){
        return head.value;
    }

    public Node getStart(char value){
        Node currentNode = head;

        do {
            if (currentNode.value == value) {
                return currentNode; // should only exit through here
            }
            currentNode = currentNode.nextNode;
        } while (currentNode != head);
        return null; // not found
    }

    public int traverse(char startCh, char nextCh) {
        int sum = 0;
        Node currentNode = getStart(startCh);

        if (currentNode.value == nextCh) {
            return size; // fast exit
        }

        if (head != null) {
            do {
                currentNode = currentNode.nextNode;
                sum++;
            } while (currentNode.value != nextCh);
        }
        return sum;
    }
}
