package ru.yandex.practicum.model;

public class BedAndBreakfast {

    int freeRooms= 10;

    public boolean full = false;
    public void book() {
        if (full == false) {
            System.out.println("Забронирован ещё один номер!");
            freeRooms = freeRooms - 1;
            printRooms();
            if (freeRooms == 0) {
                full = true;
            }
        } else {
            System.out.println("Свободных номеров нет!");
        }
    }

    void printRooms() {
        System.out.println("Свободных номеров - " + freeRooms);
    }

    public void free() {
        if (freeRooms < 10) {
            freeRooms = freeRooms + 1;
            System.out.println("Освободился номер!");
            printRooms();
            full = false;
        } else {
            System.out.println("В гостинице только 10 номеров.");
        }
    }

    boolean isFull() {
        return full;
    }
}