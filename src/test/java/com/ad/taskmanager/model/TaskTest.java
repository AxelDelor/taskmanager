package com.ad.taskmanager.model;

import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    void testTaskCreation() {
        Task task01 = Task.builder().title("abc").build();

        System.out.println("Task créée : " + task01);
        System.out.println("Statut : " + task01.getStatus());
        System.out.println("Statut : " + task01.getTitle());
    }

}
