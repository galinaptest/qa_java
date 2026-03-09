package com.example;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LionParameterizedTest {
    public static Object[][] data() {
        return new Object[][] {
                {"Самец",true},
                {"Самка",false}
        };
    }
    @ParameterizedTest
    @MethodSource("data")

    public void doesHaveManeSex(String sex,boolean expected) throws Exception {
        Lion lion=new Lion(sex);
        boolean actual = lion.doesHaveMane();
        assertEquals(expected,actual);
    };
}
