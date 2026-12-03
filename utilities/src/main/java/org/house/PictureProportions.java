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
package org.house;

///
/// @author iulianacosmina on 03/12/2026
///
public class PictureProportions {
    static float pictureH = 51f;
    static float pictureW = 102f;

    static float modelH = 17f;
    static float modelW = 34f;

    static float wallH = 112f;
    static float wallW = 224f;


    static void main() {
        float realPartX = 1f;                         // PX=1 ; MX=0.4 ; WX=2.2

        float xModel = (realPartX * modelW) / pictureW;
        System.out.println("X: Model Val: " + xModel);

        float xWall = (realPartX * wallW) / pictureW;
        System.out.println("X: Wall Val: " + xWall);

        float realPartY = 36.5f;                        // PY=1 ; MY=0.4 ; WY=2.2

        float yModel = (realPartY * modelH) / pictureH;
        System.out.println("Y: Model Val: " + yModel);

        float yWall = (realPartY * wallH) / pictureH;
        System.out.println("Y: Wall Val: " + yWall);
    }
}
