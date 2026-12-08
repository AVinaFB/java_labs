package ru.bmstu.threads;


public class MaxThread extends Thread {
    private final int[] numbers;
    private final int start;
    private final int end;
    private int max = Integer.MIN_VALUE;

    public MaxThread(int[] numbers, int start, int end) {
        this.numbers = numbers;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i < end; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
    }

    public int getMax() {
        return max;
    }
}
