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
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

///
/// @author iulianacosmina on 2026-12-12
/// [Day Six](https://adventofcode.com/2026/day/6)
/// 2 links = conrners
/// 3 links = border
/// 4 links = internal
/// list of paths equal in size that lead to an edge (3 links)
public class Problem06 {

    Integer solve(Stream<String> data, boolean p2) {
        var mapGraph = new MapGraphV1();
        return mapGraph.solve(data, p2);
    }
}


class MapGraphV1 {
    Map<Integer, Set<Integer>> nodes = new HashMap<>(); // node label, adjacent edges
    double maxPathSize;

    Integer solve(Stream<String> data, boolean p2) {
        data.forEach(d -> {
                    var parts = d.split("-");
                    var val = Integer.parseInt(parts[0]);
                    var set = nodes.containsKey(val) ? nodes.get(val):  new HashSet<Integer>();

                    var links = parts[1].split(",");

                    for (String s : links) {
                        var link = Integer.parseInt(s);
                        var set2 = nodes.containsKey(link) ? nodes.get(link) : new HashSet<Integer>();
                        set2.add(val);
                        nodes.put(link, set2);
                        set.add(link);
                    }
                    nodes.put(val, set);
                }
        );
        nodes.entrySet().stream().sorted((e1,e2) -> Integer.compare(e2.getValue().size(), e1.getValue().size()))
                .forEach(n -> System.out.println(n.getKey() + ": " + n.getValue()));

        // for each 4p, find all paths to all  3p
        // if one path < pathSize, stop
        // else keep all 3p and path where path.size() == pathSize
        // if there is 4 of them => center

        maxPathSize = Math.ceil(Math.sqrt(nodes.size())/ 2);

        var p4Set = nodes.entrySet().stream().filter(n -> n.getValue().size() == 4).map(Map.Entry::getKey).collect(Collectors.toSet());
        var p3Set = nodes.entrySet().stream().filter(n -> n.getValue().size() == 3).map(Map.Entry::getKey).collect(Collectors.toSet());

        here: for (var start: p4Set) {
            List<List<Integer>> paths = new ArrayList<>();
           for (var end: p3Set) {
               var path = shortestDistance(start, end);
               paths.add(path);
               if(path.size() < maxPathSize) {
                   System.out.println(start + " cannot be center! Shortest Path to " + end + " is "+ path.size());
                   continue here;
               }
           }
           System.out.println(start + ": " + paths);
           var sp = paths.stream().filter(l -> l.size() == maxPathSize).count();
           if (sp == 4) return start;
        }
        return 0;
    }

    List<Integer> shortestDistance(int start, int end) {
        // par[] array stores the parent of nodes
        Map<Integer, Integer> par = new HashMap<>();
        for (var node : nodes.keySet()) {
            par.put(node, -1);
        }

        // dist[] array stores the distance of nodes from S
        Map<Integer, Integer> dist = new HashMap<>();
        for (var node : nodes.keySet()) {
            dist.put(node, Integer.MAX_VALUE);
        }

        // Function call to find the distance of all nodes
        // and their parent nodes
        bfs(start, par, dist);

        if (dist.get(end) == Integer.MAX_VALUE) {
            System.out.println("Source and Destination are not connected");
            return null;
        }

        // List path stores the shortest path
        List<Integer> path = new ArrayList<>();
        int currentNode = end;
        path.add(end);
        while (par.get(currentNode) != -1) {
            path.add(par.get(currentNode));
            currentNode = par.get(currentNode);
        }
        return path;
    }


    // Modified bfs to store the parent of nodes along with  the distance from the source node
    void bfs(int start,  Map<Integer, Integer> par, Map<Integer, Integer> dist)
    {
        // Queue to store the nodes in the order they are visited
        Queue<Integer> q = new LinkedList<>();

        // Mark the distance of the source node as 0
        dist.put(start, 0);

        // Push the source node to the queue
        q.add(start);

        // Iterate until the queue is not empty
        while (!q.isEmpty()) {
            // Pop the node at the front of the queue
            int node = q.poll();
            // Explore all the neighbors of the current node
            for (int neighbor : nodes.get(node)) {

                // Check if the neighboring node is not
                // visited
                if (dist.get(neighbor) == Integer.MAX_VALUE) {
                    // Mark the current node as the parent of the neighboring node
                    par.put(neighbor, node);
                    // Mark the distance of the neighboring node as the distance of the current node + 1
                    dist.put(neighbor, dist.get(node) + 1);

                    // Insert the neighboring node to the
                    // queue
                    q.add(neighbor);
                }
            }
        }
    }


}
