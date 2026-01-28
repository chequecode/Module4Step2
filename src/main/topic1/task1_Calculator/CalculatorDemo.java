package main.topic1.task1_Calculator;

public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator calculate = (x,y) -> x+y;
        System.out.println(calculate.operate(2,4));
    }
}
