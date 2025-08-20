class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    float add(float a, float b) {
        return a + b;
    }
    int add(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
}

public class Demo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Sum of integers: " + calc.add(10, 20));
        System.out.println("Sum of floats: " + calc.add(5.5f, 4.5f));
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Sum of array: " + calc.add(numbers));
    }
}
