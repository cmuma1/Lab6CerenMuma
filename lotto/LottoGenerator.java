package lotto;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Set;

public class LottoGenerator {
    private SecureRandom random = new SecureRandom();

    public Set<Integer> generateNumbers(int min, int max, int count) {
        Set<Integer> numbers = new HashSet<>();
        while (numbers.size() < count) {
            int num = random.nextInt((max - min) + 1) + min;
            numbers.add(num);
        }
        return numbers;
    }
}
