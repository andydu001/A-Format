package org.example;

import java.text.*;

public class A_format extends Format {

//    public static final String FORMATTER = A_format.decimalFormat().format(Integer.parseInt(Scan.scanner.next()));
    public static DecimalFormat decimalFormat(){

        return new DecimalFormat(".00");
    }

    public static MessageFormat messageFormat(){

        return new MessageFormat("");
    }

    @Override
    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
        return null;
    }

    @Override
    public Object parseObject(String source, ParsePosition pos) {
        return null;
    }
}
