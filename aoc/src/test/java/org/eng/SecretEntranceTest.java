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
package org.eng;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

///
/// @author iulianacosmina on 29/11/2026
///
public class SecretEntranceTest {

    @Test // entry with malformed directions
    void testZero() {
        var se = new SecretEntrance();
        var exception = assertThrows(IllegalArgumentException.class, () ->se.solve("secret-entrance/input0.txt"));
        assertEquals("Malformed input: Direction Unknown: B", exception.getMessage());
    }

    @Test // entry with forbidden rotation number
    void testOne() {
        var se = new SecretEntrance();
        var exception = assertThrows(IllegalArgumentException.class, () ->se.solve("secret-entrance/input1.txt"));
        assertEquals("Malformed input: Unsuitable rotation number: -444", exception.getMessage());
    }

    @Test // entry with malformed number of rotations
    void testTwo() {
        var se = new SecretEntrance();
        var exception = assertThrows(IllegalArgumentException.class, () ->se.solve("secret-entrance/input2.txt"));
        assertEquals("Malformed input: For input string: \"L8\"", exception.getMessage());
    }

    @Test // sample entry
    void testThree() throws IOException {
        var se = new SecretEntrance();
        var password = se.solve("secret-entrance/input3.txt");
        assertEquals(3, password);
    }

    @Test // sample entry with lower case
    void testFour() throws IOException {
        var se = new SecretEntrance();
        var password = se.solve("secret-entrance/input4.txt");
        assertEquals(3, password);
    }

    @Test // sample entry with hundreds of rotations
    void testFive() throws IOException {
        var se = new SecretEntrance();
        var password = se.solve("secret-entrance/input5.txt");
        assertEquals(3, password);
    }

    @Test
    void test99() throws IOException {
        var se = new SecretEntrance();
        var password = se.solve("secret-entrance/input99.txt");
        assertEquals(1182, password);
    }

}
