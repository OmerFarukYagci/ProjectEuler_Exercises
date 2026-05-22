import java.math.BigInteger;

public class p16_powerd_sum {
    public static void main(String[] args) {
        BigInteger base = BigInteger.TWO;

        BigInteger result = base.pow(1000);

        int sumOfDigits = result.toString()
                .chars()
                .map(Character::getNumericValue)
                .sum();

        System.out.println("Cevap: " + sumOfDigits);
    }
}
