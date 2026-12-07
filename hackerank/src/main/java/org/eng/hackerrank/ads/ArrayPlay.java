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
package org.eng.hackerrank.ads;

import java.util.Arrays;

///
/// @author iulianacosmina on 06/12/2026
///
public class ArrayPlay {

    static void main() {
        int n = 10;
        var arr = new double[n]; // array

        for (var i = 0; i < n; i++) {
            arr[i] = Math.pow(2d, -1 * i);
        }
        System.out.println(Arrays.toString(arr));

        var e = 0.125;
        System.out.println(">> sequential search for e: " +  e + " -> " + seqSearch(e, arr));
        System.out.println(">> binary search for e: " +  e + " -> " + binarySearch(e, arr));

        e = 3;
        System.out.println(">> sequential search for e: " +  e + " -> " + seqSearch(e, arr));
        System.out.println(">> binary search for e: " +  e + " -> " + binarySearch(e, arr));

        computeArr(10);

        int m = 5;
        //var matrix = new double[n][m];
    }

    static boolean seqSearch(double e, double[] arr){
        for (var i = 0; i < 6; i++) {
            if (arr[i] == e) return true;
        }
        return false;
    }

    static boolean binarySearch(double e, double[] arr){ // divide et impera
        var j = arr.length;
        var i = 0;
        int k;

       do {
           k = (i+j)/2;
           if (e > arr[k])
               i = k + 1;
           else
               j= k - 1;

       } while (e != arr[k] && i < j);
        return false;
    }

    static void computeArr(int n){
        var d = new int[n];
        int r;
        for (int k = 0; k < n ; k++) {
            r = 0;
            System.out.print(".");
            for (int i = 0; i < k ; i++) {
                r = 10 * r + d[i];
                d[i] = r / 2;
                r = r - 2 * d[i];
                System.out.print(d[i]);
            }
            d[k] = 5;
            System.out.println('5');
        }

    }
}
