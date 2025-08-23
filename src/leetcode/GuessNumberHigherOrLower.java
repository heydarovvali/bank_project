package leetcode;

public class GuessNumberHigherOrLower extends GuessGame  {
    public GuessNumberHigherOrLower(int pick) {
        super(pick);
    }

    public int guessNumber(int n) {
        int start = 1;
        int end = n;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (guess(mid) == 0) {
                return mid;
            } else if (guess(mid) == 1) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int pick = 42; // gizli seçilmiş ədəd
        int n = 100;   // 1-dən n-ə qədər axtarış

        GuessNumberHigherOrLower game = new GuessNumberHigherOrLower(pick);
        int result = game.guessNumber(n);

        System.out.println("Tapılan ədəd: " + result);
    }
}
