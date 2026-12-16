public class demo {
    public class SimpleMath {

        static int multiply(int a, int b) {
            int product = a * b;
            return product;
        }

        public static void main(String[] args) {
            String label = "Total";
            int[] numbers = {2, 3, 4};
            int sum = 0;

            for (int i = 0; i < numbers.length; i++) {
                int doubled = multiply(numbers[i], 2);
                sum = sum + doubled;
            }

            System.out.println(label + ": " + sum);
        }
    }
}
