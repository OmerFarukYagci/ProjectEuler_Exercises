import java.util.stream.IntStream;

public class p21_amicable_n {
    public static int getSumOfProperDivisors(int n) {
        if (n <= 1) return 0; // 1'in kendisinden küçük pozitif bir böleni yoktur.

        int sum = IntStream.rangeClosed(2, (int) Math.sqrt(n)) // 2'den başlatıyoruz çünkü 1 * 36 kısmını elemedk için.
                .filter(i -> n % i == 0) //false ise continue.
                .map(i -> {
                    int otherValue = n / i;
                    return (i == otherValue) ? i : (i + otherValue); // 6 * 6 gibi işlemlerde iki kere 6'yı almamak için.
                })
                .sum();

        return sum + 1; // 7. satırda atladığımız 1 * 36 işleminden 1 sayısını işleme sokmak için +1 yaparız.
    }

    public static void main(String[] args) {
        int total_result = IntStream.range(1, 10000)
                .filter(a-> {
                    int b = getSumOfProperDivisors(a);
                    return a != b && getSumOfProperDivisors(b) == a;
                })
                .sum();

        System.out.println("Result: " + total_result);
    }
}
