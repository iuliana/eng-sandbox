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
package org.gen;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static org.eng.utilities.NumberToTextConverter.convertToWords;

///
/// @author iulianacosmina on 03/12/2026
///
public class AocGenerator {


    static void main() {
        var ws =  "//" +  (new File("")).getAbsolutePath() ;
        var fn = ws + "/aoc/src/{DEST}/java/org/aoc2026/{CLASS_NAME}.java";
        var testDir = ws + "/aoc/src/test/resources/2026/{TEST}";

        var clazz = "Problem04"; // edit this with new class name
        var testDirIdx = "four";  // edit this with new test dir name

        try {
            // Problem class
            Path path = Path.of(fn.replace("{CLASS_NAME}", clazz).replace("{DEST}", "main"));
            if (!Files.exists(path)) {
                Files.createFile(path);
            }
            var classContent = copyRight + content.replace("{DATE}", LocalDate.now().format(DateTimeFormatter.ISO_DATE))
                    .replace("{CLASS_NAME}", clazz);

            Files.writeString(path, classContent, StandardOpenOption.APPEND);

            // Problem test class
            path = Path.of(fn.replace("{CLASS_NAME}", clazz + "Test").replace("{DEST}", "test"));
            if (!Files.exists(path)) {
                Files.createFile(path);
            }

            String methods = "";

            var testDirPathStr = testDir.replace("{TEST}", testDirIdx);
            var testDirPath = Path.of(testDirPathStr);
            if (!Files.exists(testDirPath)) {
                Files.createDirectory(testDirPath);
            }

            for (int i = 0; i <= 10; i++) {
                var idxWord = convertToWords(i);
                var idxNo = ("" + i).length() == 1 ? "0" + i : "" + i;
                methods = methods.concat(
                        method.replace("{Cnt}", idxWord)
                                .replace("{cnt}", idxWord.toLowerCase(Locale.ROOT))
                                .replace("{idx}", idxNo));
                var testInPath = Path.of(testDirPathStr + File.separator + "sample-" + idxNo + ".in");
                Files.createFile(testInPath);
                var testOutPath = Path.of(testDirPathStr + File.separator + "sample-" + idxNo + ".out");
                Files.createFile(testOutPath);
            }

            var testClassContent = copyRight + testContent.replace("{DATE}", LocalDate.now().format(DateTimeFormatter.ISO_DATE))
                    .replace("{CLASS_NAME}", clazz + "Test")
                    .replace("{CLASS}", clazz)
                    .replace("{METHODS}", methods);

            Files.writeString(path, testClassContent, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println(e);
        }
    }

    static final String method = """

    @Test @Disabled
    void testSample{Cnt}() throws IOException {
        testTheThing("2026/{cnt}/sample-{idx}", false);
        //testTheThing("2026/{cnt}/sample-{idx}", true);
    }
""";

    static final String testContent = """
package org.aoc2026;

import org.eng.utilities.InReader;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

///
/// @author iulianacosmina on {DATE}
///
public class {CLASS_NAME} {

{METHODS}

    void testTheThing(String filename, boolean p2) throws IOException {
        var data = InReader.text(filename + ".in", this.getClass()).trim();

        var pb = new {CLASS}();
        var start =  System.nanoTime();

        var out = pb.solve(data, p2);

        var elapsedNanos = System.nanoTime() - start;
        var elapsed = Duration.ofNanos(elapsedNanos);
        IO.println((p2 ? "(P2) >> " : "(P1) >> " ) + elapsed.toNanos() + " ns");

        var expected  = InReader.lines(filename + ".out", this.getClass()).toList();
        if (!p2) {
assertEquals(Long.parseLong(expected.getFirst()), out);
        } else {
assertEquals(Long.parseLong(expected.getLast()), out);
        }
    }
}
""";

    static final String content = """
package org.aoc2026;

///
/// @author iulianacosmina on {DATE}
///
public class {CLASS_NAME} {

 Long solve( String data, boolean p2) {
  return null;
 }

}
""";


    static final String copyRight = """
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
""";
}
