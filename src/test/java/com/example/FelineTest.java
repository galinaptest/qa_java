package com.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class FelineTest {
    @Test
    void eatMeatPredatorResultList() throws Exception {
        Feline feline=new Feline();
        List<String> actual = feline.eatMeat();
        assertEquals(List.of("Животные", "Птицы", "Рыба"),actual);
    };

    @Test
    void getFamilyFelineResultFeline(){
        Feline feline = new Feline();
     String actual = feline.getFamily();
     assertEquals("Кошачьи",actual);
    };
    @Test
    void getKittensCountResult(){
        Feline feline = new Feline();
        int actual = feline.getKittens();
        assertEquals(1,actual);
    };
    @Test
    void getKittensMethodWithParameterCount(){
        Feline feline = new Feline();
        int kittensCount = 3;
        int actual = feline.getKittens(kittensCount);
        assertEquals(kittensCount, actual);
    };
    @Test
    void getKittensCountUsageMethodWithParameter(){
        Feline feline = new Feline();
        int expectedKittensCount = 1;
        Feline spyFeline = spy(feline);
        when(spyFeline.getKittens(expectedKittensCount)).thenReturn(expectedKittensCount);
        spyFeline.getKittens();
        verify(spyFeline).getKittens(expectedKittensCount);

    };
}
