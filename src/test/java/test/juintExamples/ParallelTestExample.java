package test.juintExamples;

import org.junit.jupiter.api.Test;

class ParallelTestExample {

    @Test
    void test1() throws InterruptedException {
        System.out.println("Test 1 start: " + Thread.currentThread().getName());
        Thread.sleep(4000);
        System.out.println("Test 1 end: " + Thread.currentThread().getName());
    }

    @Test
    void test2() throws InterruptedException {
        System.out.println("Test 2 start: " + Thread.currentThread().getName());
        Thread.sleep(3000);
        System.out.println("Test 2 end: " + Thread.currentThread().getName());
    }

    @Test
    void test3() throws InterruptedException {
        System.out.println("Test 3 start: " + Thread.currentThread().getName());
        Thread.sleep(1000);
        System.out.println("Test 3 end: " + Thread.currentThread().getName());
    }
}


