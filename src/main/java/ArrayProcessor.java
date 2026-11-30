public class ArrayProcessor {

    public int sumPositiveEven(int[] numbers) {
        if (numbers == null) {
            return 0;
        }
        int sum = 0;
        for (int num : numbers) {
            if (num > 0 && num % 2 == 0) {
                sum += num;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        ArrayProcessor processor = new ArrayProcessor();
        int[] sample = {1, 2, -4, 6, 7};
        System.out.println("Tong cac so duong chan: " + processor.sumPositiveEven(sample));
    }
}
