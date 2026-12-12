public class P163L {
    public static void main(String[] args) {

        int[][] testCases = {
            {7, 7, 7, 7},
            {-5, -10, -2, -8},
            {Integer.MIN_VALUE, 10, 5},
            {35, 12, 20, 18}
        };

        for (int[] arr : testCases) {

            int largest = arr[0];
            int secondMax = Integer.MIN_VALUE;
            boolean foundSecondMax = false;

            for (int i = 1; i < arr.length; i++) {

                if (arr[i] > largest) {
                    secondMax = largest;
                    largest = arr[i];
                    foundSecondMax = true;
                }

                else if (arr[i] < largest &&
                         (!foundSecondMax || arr[i] > secondMax)) {
                    secondMax = arr[i];
                    foundSecondMax = true;
                }
            }

            System.out.println("Largest: " + largest);

            if (foundSecondMax) {
                System.out.println("Second Max: " + secondMax);
            } else {
                System.out.println("No second maximum exists");
            }

            System.out.println("----------------");
        }
    }
}