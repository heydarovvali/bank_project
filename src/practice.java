public class practice {
    public static void main(String[] args) {

        int count = 0;
        for (int j = 1; j <= 4; j++) {
            for (int k = 1; k <= 4; k++) {
                for (int m = 1; m <= 4; m++) {
                    if (k != j && j != m && m != k) {
                        System.out.println(j + "" + k + m);
                        count++;
                    }
                }
            }
        }
    }
}
