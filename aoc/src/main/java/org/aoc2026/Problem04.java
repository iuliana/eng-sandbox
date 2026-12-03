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
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

///
/// @author iulianacosmina on 2026-12-03
///
/// once color = 1 instruction , give as little as possible
/// rgbrgbrgbr -> rgb (3) -> rgbrgbrgbr (final gb cut off automatically)
/// ?rv -> vr -> vrv (2)
/// o??v???y -> ovyvo (5) -> ovyvoovy
/// ??bg?v?? -> bnbg (4) -> bvbgbvbg
/// ??b?????  -> b (1) -> bbbbbbbbb
/// ??? -> r (1) -> rrr
/// 16 - total no of instructions to generate barcode
/// fewest no of instructions required to reprint each barcode => add them up
public class Problem04 {

 private static final char[] INSTRUCTIONS = "roygbv".toCharArray();

 // "roygbv" -> my colours
 Long solve(Stream<String> data, boolean p2) {

  return data.map(this::countInstructions)
          .reduce(0L, Long::sum);
 }

 private Long countInstructions(String barcode) {
  long sum = 0L;

  if (barcode.contains( "?") && (fullFuzzy(barcode) || isAlmostFuzzy(barcode))) {
   //System.out.println("[fuzzy]: " + barcode + " -> " + 1);
     return 1L;
   } else {
    barcode = reduce(barcode);
  }
  if (!barcode.contains( "?")) {
   sum +=  processClear(barcode);
  } else {
   sum += processFuzzy(barcode);
  }
  return sum;
 }

 private int processClear(String barcode) {
  var n = barcode.length();
  var instructions = new StringBuilder();

  int i = 0;
  do {
   instructions.append(barcode.charAt(i++));
   var rem = n % instructions.length();
   var mul =  n / instructions.length();
   if (rem > 0) ++mul;

   String resulting = instructions.toString().repeat(mul);
   if (matchFound(barcode, resulting)) {
    //System.out.println("[clear]: " + barcode + " -> " + instructions.length());
    return instructions.length();
   }
  } while ( i < n);

  return 0;
 }


 private int processFuzzy(String barcode) {
  int sum = 0;
  var res = processIfSimple(barcode);
  if (res.left()) {
   //System.out.println("[simple]: " + barcode + " -> " + res.right());
   sum += res.right();
  } else {
   final List<Character> options = new ArrayList<>();
   barcode.replaceAll("\\?", "").chars().distinct().forEach(i -> options.add((char)i));
   if(options.size() +1 == barcode.length()) { // a single ? left, can be any of them
    //System.out.println("[set]: " + barcode + " -> " + barcode.length() );
    sum += barcode.length() ;
   } else {
    System.out.println("[fucked]: " + barcode );

    List<Group> missing = extractMissing(barcode);
    System.out.println(missing);





   }
  }
  return sum;
 }

 private List<Group> extractMissing(String barcode) {
  List<Group> missing = new ArrayList<>();
  int start = barcode.indexOf("?");
  int size = 0;
  int idx = barcode.indexOf("?");
  do {
   if(idx == barcode.length()) {
    missing.add(new Group(start, size));
    break;
   }
   if (barcode.charAt(idx) =='?') {
    size++;
    idx++;
   } else {
    missing.add(new Group(start, size));
    start = barcode.indexOf("?", idx);
    if (start == -1) break;
    idx = start;
    size = 0;
   }
  } while (idx <= barcode.length());
  return missing;
 }


 private boolean matchesPrinted(String originalBarcode, String printedBarcode){
  return Pattern.compile(originalBarcode.replaceAll("\\?", ".")).matcher(printedBarcode).find();
 }

 /// all ?..???? and others like it
 private String reduce(String originalBarcode) {
  int middle = originalBarcode.length()/2;
  var p1 = originalBarcode.substring(0, middle) ;
  var p2 = originalBarcode.substring(middle) ;
  var reducedBarcode = originalBarcode;
  if (fullFuzzy(p1)) reducedBarcode = p2;
  if (fullFuzzy(p2)) reducedBarcode = p1;
  /*if (!reducedBarcode.equals(originalBarcode)) {
   System.out.println(originalBarcode +" --> " + reducedBarcode);
  }*/
  return reducedBarcode;
 }


 /// all ????... or ...???
 private Pair<Boolean, Integer> processIfSimple(String barcode) {
  var isSimple = Pattern.compile("^\\?++[roygbv]++$").matcher(barcode).find() || Pattern.compile("^[roygbv]++\\?++$").matcher(barcode).find();
  if (isSimple){
   var idx = barcode.indexOf('?');
   String clearBarcode = idx == 0 ? barcode.substring(barcode.lastIndexOf('?') +1)
           : barcode.substring(0, idx);
   var fuzzyLen = barcode.length() - clearBarcode.length();
   if (fuzzyLen % clearBarcode.length() == 0) {
    return new Pair<>(true, processClear(clearBarcode));
   } else {
    var rem = fuzzyLen % clearBarcode.length();
    String computedBarCode = clearBarcode;
    for (int i = 1; i <= rem; i++) {
     computedBarCode = clearBarcode.charAt(clearBarcode.length()-i) + computedBarCode;
    }
    return new Pair<>(true, processClear(computedBarCode));
   }
  }
  return new Pair<>(false,0);
 }

 /// all ????
 private boolean fullFuzzy(String barcode) {
  return Pattern.compile("\\?{" + barcode.length() + "}+").matcher(barcode).find();
 }

 /// all ??.?? ..? ??...??  etc
 private boolean isAlmostFuzzy(String barcode) {
  for (char c : INSTRUCTIONS) {
   if (fullFuzzy(barcode.replace(c +"", "")))
    return true;
  }
  return false;
 }

 private boolean matchFound(String barcode, String resultingBarcode) {;
  return Pattern.compile(barcode).matcher(resultingBarcode).find();
 }

}



record Group (int start, int size) {
}
