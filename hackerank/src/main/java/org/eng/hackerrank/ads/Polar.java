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

///
/// @author iulianacosmina on 07/12/2026
/// [...](https://www.youtube.com/watch?v=aSdaT62ndYE)
/// Polar coordinates shine whenever rotation, distance from a center, or circular symmetry is involved
/// Cartesian to Polar
///  r = sqrt{x^2 + y^2} and  theta = arctan(y/x), adjusted for the point's quadrant.
///  sin^2 + cos^2 =1
public record Polar ( /*The distance from the center point (called the pole or origin)*/ double radius,
            /*  The rotation angle measured counterclockwise from a starting ray (the polar axis, usually the positive (x)-axis)*/ double theta){


    public static double polarDistance(Polar a, Polar b){
        // computed using Law of Cosines or Carnot's theorem  : https://mathworld.wolfram.com/LawofCosines.html
        return Math.sqrt((Math.pow(a.radius, 2) + Math.pow(b.radius, 2) -
                2 * a.radius * b.radius * Math.cos(a.theta - b.theta)));

        //computed using conversion from Cartesian2D to Polar
        /*return Math.sqrt((Math.pow(a.radius * Math.cos(a.theta) - b.radius * Math.cos(b.theta), 2)
                + Math.pow(a.radius * Math.sin(a.theta) - b.radius * Math.sin(b.theta), 2))); */
    }

    public Cartesian2D asCartesian2D(){
        return new Cartesian2D(radius * Math.cos(theta), radius * Math.sin(theta));
    }

    public static double distanceToCartesian2D(Polar a, Cartesian2D b) {
        return Math.sqrt(Math.pow(a.radius * Math.cos(a.theta()) - b.x() , 2)
                + Math.pow(a.radius *  Math.sin(a.theta()) - b.y(), 2));
    }
}
