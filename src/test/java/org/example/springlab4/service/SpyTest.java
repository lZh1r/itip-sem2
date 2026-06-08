package org.example.springlab4.service;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

class SpyTest {

    @Test
    void shouldVerifyAddCall() {
        List<String> list = new ArrayList<>();

        List<String> spyList = spy(list);

        spyList.add("hello");
        spyList.add("world");

        verify(spyList).add("hello");
        verify(spyList).add("world");
    }
}