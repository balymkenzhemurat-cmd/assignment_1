package org.example;
import java.util.Random;

public class TestHashTable {
    public static void main(String[] args) {

        MyHashTable<MyTestingClass, String> table = new MyHashTable<>(50);
        Random rand = new Random();

        for (int i = 0; i < 10000; i++) {
            int a = rand.nextInt(1000);
            int b = rand.nextInt(1000);
            table.put(new MyTestingClass(a, b), "Val" + i);
        }

        table.printBuckets();
    }
}
