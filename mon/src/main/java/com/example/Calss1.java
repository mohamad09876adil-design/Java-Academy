/*
package com.example;

import java.util.Scanner;

abstract class Class1 {
    protected int A[];
    protected int n;
    protected Scanner in = new Scanner(System.in);

    public void read() {
        System.out.print("Enter size of array: ");
        n = in.nextInt();
        A = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = in.nextInt();
        }
    }

    public abstract void process();
}

class Class2 extends Class1 {

    public int sum() {
        int s = 0;
        for (int i = 0; i < n; i++) {
            s += A[i];
        }
        return s;
    }

    public int max() {
        int m = A[0];
        for (int i = 1; i < n; i++) {
            if (A[i] > m) {
                m = A[i];
            }
        }
        return m;
    }

    public int countOdd() {
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (A[i] % 2 != 0) {
                c++;
            }
        }
        return c;
    }

    public void printEven() {
        System.out.print("Even numbers: ");
        for (int i = 0; i < n; i++) {
            if (A[i] % 2 == 0) {
                System.out.print(A[i] + " ");
            }
        }
        System.out.println();
    }

    public int min() {
        int m = A[0];
        for (int i = 1; i < n; i++) {
            if (A[i] < m) {
                m = A[i];
            }
        }
        return m;
    }

    public void process() {
        read();
        int ch;

        do {
            System.out.println("\nClass2 Process Menu");
            System.out.println("1- Sum");
            System.out.println("2- Max");
            System.out.println("3- Count Odd");
            System.out.println("4- Print Even");
            System.out.println("5- Print Minimum");
            System.out.println("6- Exit");
            System.out.print("Enter choice: ");
            ch = in.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Sum = " + sum());
                    break;
                case 2:
                    System.out.println("Max = " + max());
                    break;
                case 3:
                    System.out.println("Count Odd = " + countOdd());
                    break;
                case 4:
                    printEven();
                    break;
                case 5:
                    System.out.println("Minimum = " + min());
                    break;
                case 6:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        } while (ch != 6);
    }
}

class Class3 extends Class1 {

    public double avg() {
        int s = 0;
        for (int i = 0; i < n; i++) {
            s += A[i];
        }
        return (double) s / n;
    }

    public int min() {
        int m = A[0];
        for (int i = 1; i < n; i++) {
            if (A[i] < m) {
                m = A[i];
            }
        }
        return m;
    }

    public int countEven() {
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (A[i] % 2 == 0) {
                c++;
            }
        }
        return c;
    }

    public void printOdd() {
        System.out.print("Odd numbers: ");
        for (int i = 0; i < n; i++) {
            if (A[i] % 2 != 0) {
                System.out.print(A[i] + " ");
            }
        }
        System.out.println();
    }

    public void printMiddle() {
        if (n % 2 == 1) {
            System.out.println("Middle element = " + A[n / 2]);
        } else {
            System.out.println("Middle elements = " + A[(n / 2) - 1] + " " + A[n / 2]);
        }
    }

    public void process() {
        read();
        int ch;

        do {
            System.out.println("\nClass3 Process Menu");
            System.out.println("1- Average");
            System.out.println("2- Minimum");
            System.out.println("3- Count Even");
            System.out.println("4- Print Odd");
            System.out.println("5- Print Middle");
            System.out.println("6- Exit");
            System.out.print("Enter choice: ");
            ch = in.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Average = " + avg());
                    break;
                case 2:
                    System.out.println("Minimum = " + min());
                    break;
                case 3:
                    System.out.println("Count Even = " + countEven());
                    break;
                case 4:
                    printOdd();
                    break;
                case 5:
                    printMiddle();
                    break;
                case 6:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        } while (ch != 6);
    }
}

*/