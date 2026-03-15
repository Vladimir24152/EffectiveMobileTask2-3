package org.neoflex;

import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class RingBuffer {
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private int front;
    private int rear;
    private int size;
    private Integer[] nums;

    public RingBuffer(int initCapacity) {
        if (initCapacity <= 0) {
            throw new IllegalArgumentException("Размер должен быть положительным");
        }
        this.front = 0;
        this.rear = 0;
        this.size = 0;
        this.nums = new Integer[initCapacity];
    }

    public RingBuffer() {
        this(8);
    }

    public boolean add(Integer element) {
        lock.writeLock().lock();
        try {
            if (size == nums.length) {
                resize();
            }
            nums[rear] = element;
            rear = (rear + 1) % nums.length;
            size++;
            return true;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public Integer poll() {
        lock.writeLock().lock();
        try {
            if (isEmpty()) {
                return null;
            }
            Integer element = nums[front];
            nums[front] = null;
            front = (front + 1) % nums.length;
            size--;

            if (size == 0) {
                front = 0;
                rear = 0;
            }
            return element;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public Integer peek() {
        lock.readLock().lock();
        try {
            if (isEmpty()) {
                return null;
            }
            return nums[front];
        } finally {
            lock.readLock().unlock();
        }
    }

    private void resize() {
        Integer[] newNums = new Integer[nums.length * 2];

        for (int i = 0; i < size; i++) {
            newNums[i] = nums[(front + i) % nums.length];
        }

        nums = newNums;
        front = 0;
        rear = size;
    }

    public boolean isEmpty() {
        lock.readLock().lock();
        try {
            return size == 0;
        } finally {
            lock.readLock().unlock();
        }
    }

    public boolean isFull() {
        lock.readLock().lock();
        try {
            return size == nums.length;
        } finally {
            lock.readLock().unlock();
        }
    }

    public int size() {
        lock.readLock().lock();
        try {
            return size;
        } finally {
            lock.readLock().unlock();
        }
    }

    public int capacity() {
        lock.readLock().lock();
        try {
            return nums.length;
        } finally {
            lock.readLock().unlock();
        }
    }

    public void show() {
        lock.readLock().lock();
        try {
            System.out.println("front: " + front);
            System.out.println("rear: " + rear);
            System.out.println("size: " + size);
            System.out.println("nums: ");
            Arrays.stream(nums).forEach(x -> System.out.print(x + " "));
            System.out.println();
        } finally {
            lock.readLock().unlock();
        }
    }
}