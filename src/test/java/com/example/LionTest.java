package com.example;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import java.util.List;

public class LionTest {

//    @Test
//    void doesHaveManeSexTrue() throws Exception {
//        Lion lion=new Lion("Самец");
//        boolean actual = lion.doesHaveMane();
//        assertTrue(actual);
//    };
//    @Test
//    void doesHaveManeSexFalse() throws Exception {
//        Lion lion=new Lion("Самка");
//        boolean actual = lion.doesHaveMane();
//        assertFalse(actual);
//    };

    @Test
    void doesHaveManeEmptyStringException() {
        Exception exception = assertThrows(Exception.class, () -> new Lion(" "));
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }
    @Test
    void doesHaveManeWrongSexValueException(){
        Exception exception = assertThrows(Exception.class, () -> new Lion("M"));
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    };
    @Test
    void getKittensCountReturnExpectedValue() {
        FelineInterface feline = mock(FelineInterface.class);
        when(feline.getKittens()).thenReturn(3);
        Lion lion = new Lion(feline);
        assertEquals(3, lion.getKittens());
    }
    @Test
    void getFoodArrayReturnExpectedFood() throws Exception {
        FelineInterface feline = mock(FelineInterface.class);
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.getFood("Хищник")).thenReturn(expectedFood);
        Lion lion = new Lion(feline);
        assertEquals(expectedFood, lion.getFood());
    }
    @Test
    void getFoodArrayReturnExpectedFood2() throws Exception {
        FelineInterface feline = mock(FelineInterface.class);
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.getFood("Хищник")).thenReturn(expectedFood);
        Lion lion = new Lion(feline);
        assertEquals(expectedFood, lion.getFood());
    }
}
