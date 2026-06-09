package com.zincoid;

public class HelloWorld
{
    public static void main(String[] args) {
        // System.out.println("Hello World!");
        jiahao(8);
    }

    public static void jiahao(int depth) {
        try {
            jiahao(depth, 1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void jiahao(int depth, int current) throws InterruptedException {
        Thread.sleep(500);
        String indent = "\t".repeat(current - 1);
        if (current > depth) {
            System.out.println(indent + "发嘉豪代码");
            return;
        }
        System.out.println(indent + "别人：发嘉豪文案");
        System.out.println(indent + "而我：");
        jiahao(depth, current + 1);
        System.out.println(indent + "就很......");
        Thread.sleep(500);
    }
}
