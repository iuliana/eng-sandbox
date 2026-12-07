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

import java.util.regex.Pattern;

///
/// @author iulianacosmina on 02/12/2026\
/// [Time Conversion](https://www.hackerrank.com/challenges/time-conversion/problem?isFullScreen=true)
/// Given a time in -hour AM/PM format, convert it to military (24-hour) time.
/// Note: - 12:00:00AM on a 12-hour clock is 00:00:00 on a 24-hour clock.
/// - 12:00:00PM on a 12-hour clock is 12:00:00 on a 24-hour clock.
public class TimeConversion {

 public static String timeConversion(String text) {
  var pattern = Pattern.compile("^\\d{2}:\\d{2}:\\d{2}(AM|PM)$");
  var matcher = pattern.matcher(text);

  if(!matcher.find()) {
      throw new IllegalArgumentException("Malformed time: " + text);
  }

  var ampm = text.substring(text.length() -2 );

  var rem = text.replace(ampm, "");
  var parts = rem.split(":");
  var hours = parts[0];

  if(ampm.equals("AM") ) {
      if (hours.equals("12")) {
          parts[0] = "00";
      }
  } else { // PM
      var asNo = Integer.parseInt(hours);
      if(asNo < 12) {
          asNo = asNo + 12;
          parts[0] = asNo + "";
      }
  }

  var sb = new StringBuilder();
     for (int i = 0; i < parts.length; i++) {
         sb.append(parts[i]).append(":");
     }

  return sb.replace(sb.length()-1, sb.length(), "").toString();
 }

}
