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
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

///
/// @author iulianacosmina on 29/11/2026
/// Given an array of integers, calculate the ratios of its elements that are positive, negative, and zero. Print the decimal value of each fraction on a new line with 6 places after the decimal.
/// [plus-minus](https://www.hackerrank.com/challenges/plus-minus/problem?isFullScreen=true)
///
public class PlusMinus {

 static void main() throws IOException {
  try(var reader = new BufferedReader(new InputStreamReader(System.in))){
   var nAsStr = reader.readLine().trim();
   var arrAsStr = Stream.of(reader.readLine().replaceAll("\\s+$", "").split(" ")).toList();
   var input = new PlusMinusInput(nAsStr, arrAsStr);
   input.validate();
   plusMinus(input.arr);
  }
 }

 public static String plusMinus(List<Integer> arr) {
  var counter = new Counter(arr.size());
  for (var item : arr) {
   if (item > 0)  counter.positives();
   else if(item < 0 ) counter.negatives();
   else counter.zeroes();
  }
  return counter.compute();
 }
}

class PlusMinusInput {
 String countAsString;
 List<String> listAsString;

 Integer n;
 List<Integer> arr = new ArrayList<>();

 public PlusMinusInput(String countAsString, List<String> listAsString) {
  this.countAsString = countAsString;
  this.listAsString = listAsString;
 }

 public void validate(){
  try {
   n = Integer.parseInt(countAsString);
   if(n < 0 || n > 100) {
    throw new NumberFormatException("Unsuitable no. of items: " + countAsString);
   }

   for (var str : listAsString) {
    var item = Integer.parseInt(str);
    if( item < -100 || item > 100) {
     throw new IllegalArgumentException("Unsuitable item: " + item);
    }
    arr.add(item);
   }

  } catch (NumberFormatException nfe){
    throw new IllegalArgumentException(nfe.getMessage());
  }

  if (n != arr.size()) {
   throw new IllegalArgumentException("Malformed input: " +  n + " <> " + arr.size());
  }
 }
}

class Counter {
 Integer total;
 AtomicInteger positives,  negatives,  zeroes;
 Float ratioPlus, ratioMinus, ratioZero;

 public Counter(int total) {
  positives = new AtomicInteger(0);
  negatives = new AtomicInteger(0);
  zeroes = new AtomicInteger(0);
  this.total = total;
 }

 public int positives(){
  return positives.incrementAndGet();
 }

 public int negatives(){
  return negatives.incrementAndGet();
 }

 public int zeroes(){
  return zeroes.incrementAndGet();
 }

 public String compute() {
  ratioPlus = (float)this.positives.get()/total;
  ratioMinus = (float)this.negatives.get()/total;
  ratioZero = (float)this.zeroes.get()/total;
  return String.format("%.6f",ratioPlus) + "\n" + String.format("%.6f",ratioMinus) + "\n" + String.format("%.6f",ratioZero);
 }

 @Override
 public String toString() {
  return "Counter{" +
          "total=" + total +
          ", positives=" + positives +
          ", negatives=" + negatives +
          ", zeroes=" + zeroes +
          ", ratioPlus=" + ratioPlus +
          ", ratioMinus=" + ratioMinus +
          ", ratioZero=" + ratioZero +
          '}';
 }
}
