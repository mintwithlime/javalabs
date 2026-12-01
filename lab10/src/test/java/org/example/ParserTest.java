package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ParserTest {

    private final Parser parser = new Parser();

    @Test
    void parsesEnglishNumber() throws NumberDataException {
        assertEquals(1234.56, parser.parseRecord("en-US;1,234.56", 1), 1e-9);
    }

    @Test
    void parsesGermanNumber() throws NumberDataException {
        assertEquals(1234.56, parser.parseRecord("de-DE;1.234,56", 2), 1e-9);
    }

    @Test
    void parsesRussianNumber() throws NumberDataException {
        assertEquals(3.5, parser.parseRecord("ru-RU;3,5", 3), 1e-9);
    }

    @Test
    void throwsOnInvalidRecordFormat() {
        NumberDataException e = assertThrows(NumberDataException.class,
                () -> parser.parseRecord("123", 4));
        assertEquals(4, e.getLineNumber());
    }

    @Test
    void throwsOnUnknownLocale() {
        assertThrows(NumberDataException.class, () -> parser.parseRecord("xx-YY;13", 5));
    }

    @Test
    void throwsOnNotANumber() {
        assertThrows(NumberDataException.class, () -> parser.parseRecord("en-US;abc", 6));
    }

    @Test
    void throwsOnTrailingGarbage() {
        assertThrows(NumberDataException.class, () -> parser.parseRecord("de-DE;12,5xyz", 7));
    }

    @Test
    void throwsOnValueOutOfBounds() {
        assertThrows(NumberDataException.class,
                () -> parser.parseRecord("en-US;" + "9".repeat(400), 8));
    }
}
