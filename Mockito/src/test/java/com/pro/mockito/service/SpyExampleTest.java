package com.pro.mockito.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpyExampleTest {

    @Spy
    private List<String> spyList = new ArrayList<>();

    @Test
    void testSpy_PartialMock(){
        //Real method call
        spyList.add("Real item");
        assertEquals(1,spyList.size());

        //Mock specific method
        when(spyList.size()).thenReturn(100);
        assertEquals(100,spyList.size()); // Returns mocked value

        //Verify real method was called
        verify(spyList).add("Real item");
    }
}
