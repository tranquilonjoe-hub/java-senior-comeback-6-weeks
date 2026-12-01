package com.tranquilonjoe.day10;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class MockitoSpyTest {

    @Test
    void mockDoesNotExecuteRealMethods() {

        List<String> mockList = mock(ArrayList.class);
        mockList.add("Java");
        mockList.add("Spring Boot");

        assertEquals(0, mockList.size());

        verify(mockList).add("Java");
        verify(mockList).add("Spring Boot");
    }

    @Test
    void spyExecutesRealMethods() {

        List<String> spyList = spy(new ArrayList<>());

        spyList.add("Java");
        spyList.add("Spring Boot");

        assertEquals(2, spyList.size());
        assertEquals("Java", spyList.get(0));

        verify(spyList).add("Java");
        verify(spyList).add("Spring Boot");
    }

    @Test
    void whenThenReturnExecutesRealSpyMethod() {

        List<String> spyList = spy(new ArrayList<>());

        assertThrows(IndexOutOfBoundsException.class, () -> {
            when(spyList.get(0)).thenReturn("Java");
        });
    }

    @Test
    void doReturnAvoidsRealSpyMethodExecution() {

        List<String> spyList = spy(new ArrayList<>());

        doReturn("Java").when(spyList).get(0);

        assertEquals("Java", spyList.get(0));
        assertEquals(0, spyList.size());
    }

    @Test
    void spyAllowsPartialMocking() {

        List<String> spyList = spy(new ArrayList<>());

        spyList.add("Java");
        spyList.add("Spring Boot");

        doReturn(100).when(spyList).size();

        assertEquals(100, spyList.size());
        assertEquals("Java", spyList.get(0));
        assertEquals("Spring Boot", spyList.get(1));

        assertThrows(IndexOutOfBoundsException.class, () -> {
            spyList.get(2);
        });
    }

}
