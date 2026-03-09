package com.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class CatTest {
    @Test
    void getSoundReturnSound(){
        Feline feline= new Feline();
        Cat cat= new Cat(feline);
        String actual = cat.getSound();
        assertEquals("Мяу",actual);
    };
    @Test
    void getFoodListResult() throws Exception {
        Feline feline=mock(Feline.class);
        when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Cat cat = new Cat(feline);
        List<String> actual = cat.getFood();
        assertEquals(List.of("Животные", "Птицы", "Рыба"),actual);
    };
}
