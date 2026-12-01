package org.example;

import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {
    private static final Pattern RECORD_PATTERN = Pattern.compile("^([a-zA-Z]{2,3}(?:-[a-zA-Z]{2})?);(\\S.*)$");
    private static final List<Locale> localeList = Arrays.asList(Locale.getAvailableLocales());

    public double parseRecord(String record, int lineNumber) throws NumberDataException {
        Matcher matcher = RECORD_PATTERN.matcher(record);

        if (!matcher.matches()) {
            throw new NumberDataException(lineNumber, record + " is not a valid record");
        }

        Locale locale = Locale.forLanguageTag(matcher.group(1));
        if (!localeList.contains(locale)) {
            throw new NumberDataException(lineNumber, "Invalid locale: " + locale);
        }

        return parseNumber(locale, lineNumber, matcher.group(2));
    }

    private double parseNumber(Locale locale, int lineNumber, String number) throws NumberDataException {
        NumberFormat format = NumberFormat.getInstance(locale);
        ParsePosition position = new ParsePosition(0);
        Number result = format.parse(number, position);

        if (result == null || position.getIndex() != number.length()) {
            throw new NumberDataException(lineNumber, "not a number: " + number);
        }

        double doubleNumber = result.doubleValue();

        if (!Double.isFinite(doubleNumber)) {
            throw new NumberDataException(lineNumber, "Number out of bounds: " + result);
        }

        return doubleNumber;
    }
}