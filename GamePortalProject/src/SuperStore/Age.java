package SuperStore;

import java.util.Random;

public class Age {
    public static int generateDeath() {
        Random random = new Random();
        int totalWeight = (100 * (100 + 1)) / 2;
        int randomWeight = random.nextInt(totalWeight) + 1;
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum+=i;
            if (randomWeight <= sum) {
                return i;
            }
        }
        return 100;
    }
}
