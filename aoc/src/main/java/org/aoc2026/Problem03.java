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

///
/// @author iulianacosmina on 30/11/2026
///[Day Three](https://adventofcode.com/2026/day/3)
///
public class Problem03 {

 Long solve( char[][] data, boolean p2) {
  var n = data.length;
  long count = 0;

  for (var step = 1; step < n; step++) {
   for (int i = 0; i < n - step; i++) {
    for (int j = 0; j < n - step; j++) {
     if (checkCorners(data[i][j], data[i + step][j], data[i][j + step], data[i + step][j + step])) count++;
     if (p2) count += (countRotations(data,i,j , i, j +step, i +step, j, i+step, j+step,step));
    }
   }
  }
  return count;
 }

 private int countRotations( char[][] data, int tlX, int tlY, int trX, int trY,  int blX, int blY, int brX, int brY, int step) {
  int n = data.length;
  int count =0;
  int r = 1;  // we have rotations == size of the step

  while (r <= step) {
   if (r == 1) {
    tlY++;
    trX++;
    trY++;
    brX++;
   } else {
    tlY++;
    trX++;
    blX--;
    brY--;
   }
   if (tlY < n && trX < n && trY <n && brX < n &&
           checkCorners(data[tlX][tlY], data[trX][trY], data[blX][blY], data[brX][brY])) count++;
   r++;
  }
  return count;
 }

 boolean checkCorners(char tl, char tr, char bl, char br){
  return tl == '#' && tr == '#' && bl == '#' && br == '#';
 }

}
