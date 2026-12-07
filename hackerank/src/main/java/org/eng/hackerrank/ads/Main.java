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

import java.time.LocalDate;

///
/// @author iulianacosmina on 07/12/2026
///
public class Main {

    static Person[] persons = new Person[] {
            new Person("gigi", "pedala", LocalDate.now(), Gender.MALE, MaritalStatus.SINGLE),
            new Person("gina", "cupa", LocalDate.now(), Gender.FEMALE, MaritalStatus.MARRIED),
            new Person("gica", "musca", LocalDate.now(), Gender.MALE, MaritalStatus.DIVORCED),
            new Person("gica", "mumu", LocalDate.now(), Gender.MALE, MaritalStatus.WIDOWED),
            new Person("mimi", "musca", LocalDate.now(), Gender.FEMALE, MaritalStatus.DIVORCED),
            new Person("mona", "mona", LocalDate.now(), Gender.FEMALE, MaritalStatus.SINGLE)
    };

    static void main() {
        var z = new Complex(1.0d, -1.0d);
        var count =0;

        for (int i = 0; i < persons.length; i++) {
            if(persons[i].sex() == Gender.FEMALE && persons[i].marstatus() == MaritalStatus.SINGLE) count++;
        }
        System.out.println(count);
    }
}
