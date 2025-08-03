package ru.netology.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

class CartServiceTest {

    @Test
    void changeCount() {
        CartService service = new CartService();

        /*assertThrows(UnsupportedOperationException.class, new Executable() // 1 способ
        {
            @Override
            public void execute() throws Throwable {

            }
        });
        service.changeCount(1,1);*/

        assertThrows(UnsupportedOperationException.class, () -> service.changeCount(1,1)); // 2 способ
    }
}