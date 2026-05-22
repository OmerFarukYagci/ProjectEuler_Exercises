import java.math.BigInteger;
import java.util.stream.IntStream;

public class p20_factorial_ds {
    public static void main(String[] args) {
        BigInteger factorial = IntStream.rangeClosed(1, 100)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, BigInteger::multiply);

        int sumDigits = factorial.toString()
                .chars()
                .map(Character::getNumericValue)
                .sum();

        System.out.println("Sonuç : " + sumDigits);
    }
}
