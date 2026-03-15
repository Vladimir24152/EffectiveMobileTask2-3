package org.neoflex;

public class Main {
    public static void main(String[] args) {

        RingBuffer ringBuffer = new RingBuffer();
        ringBuffer.show();
        ringBuffer.add(0);
        ringBuffer.add(1);
        ringBuffer.add(2);
        ringBuffer.add(3);
        ringBuffer.add(4);
        ringBuffer.show();
        System.out.println(ringBuffer.poll());
        ringBuffer.show();
        ringBuffer.add(5);
        ringBuffer.add(6);
        ringBuffer.add(7);
        ringBuffer.add(8);
//        ringBuffer.show();
        System.out.println(ringBuffer.poll());
//        ringBuffer.show();
        System.out.println(ringBuffer.poll());
        ringBuffer.add(9);
        ringBuffer.show();

        ringBuffer.add(9);
        ringBuffer.show();
        ringBuffer.add(9);
        ringBuffer.show();
        ringBuffer.add(9);
        ringBuffer.add(9);
        ringBuffer.show();
        System.out.println(ringBuffer.poll());
        System.out.println(ringBuffer.poll());
        ringBuffer.add(9);
        ringBuffer.add(9);
        ringBuffer.show();
        ringBuffer.add(9);
        ringBuffer.add(9);
        ringBuffer.add(9);
        ringBuffer.add(9);
        ringBuffer.add(9);
        ringBuffer.add(9);
        ringBuffer.show();
        System.out.println(ringBuffer.poll());
        System.out.println(ringBuffer.poll());
        ringBuffer.show();
    }
}