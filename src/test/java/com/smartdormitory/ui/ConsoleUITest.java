package com.smartdormitory.ui;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleUITest {

    @Test
    void shouldExecuteAllMenuActions() throws Exception {

        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        String originalRepository = System.getProperty("repository");

        String input = String.join("\n",
                "abc",
                "9",
                "2",
                "5",
                "7",
                "1",
                "Аружан",
                "101",
                "Жарық жоқ",
                "repair",
                "87001234567",
                "2",
                "3",
                "1",
                "9",
                "3",
                "1",
                "1",
                "4",
                "Қонақ",
                "Аружан",
                "101",
                "5",
                "6",
                "Жиналыс",
                "Ертең жиналыс болады",
                "7",
                "0"
        ) + "\n";

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setProperty("repository", "memory");

            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)
            ));

            System.setProperty("file.encoding", "UTF-8");

            System.setOut(new PrintStream(
                    output, true, StandardCharsets.UTF_8
            ));

            ConsoleUI ui = new ConsoleUI();
            ui.start();

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);

            if (originalRepository == null) {
                System.clearProperty("repository");
            } else {
                System.setProperty("repository", originalRepository);
            }
        }

        String result = output.toString(StandardCharsets.UTF_8);

        assertTrue(result.contains("Өтінімдер жоқ."));
        assertTrue(result.contains("Келушілер жоқ."));
        assertTrue(result.contains("Хабарландырулар жоқ."));
        assertTrue(result.contains("Өтінім сәтті қосылды!"));
        assertTrue(result.contains("Өтінім күйі өзгертілді!"));
        assertTrue(result.contains("Келуші тіркелді!"));
        assertTrue(result.contains("КЕЛУШІЛЕР ЖУРНАЛЫ:"));
        assertTrue(result.contains("Хабарландыру жарияланды!"));
        assertTrue(result.contains("Ертең жиналыс болады"));
        assertTrue(result.contains("Бағдарлама аяқталды!"));
    }
}