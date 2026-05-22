import java.util.stream.IntStream;
import java.util.List;
import java.util.Arrays;
import java.nio.file.Paths;
import java.nio.file.Files;

public class p22_names_scr {
    public static void main(String[] args)
    {
        String filePath = "src/text.txt";

        try {
            String data = new String(Files.readAllBytes(Paths.get(filePath)));

            List<String> sortedNames = Arrays.stream(data.split(","))
                    .map(name -> name.replace("\"", ""))
                    .sorted()
                    .toList();

            long totalScore = IntStream.range(0, sortedNames.size())
                    .mapToLong(i -> {
                        String name = sortedNames.get(i);

                        long nameValue = name.chars()
                                .map(c -> c - 'A' + 1)
                                .sum();

                        return nameValue * (i + 1);
                    })
                    .sum();

            System.out.println("Result: " + totalScore);

        } catch (Exception e) {
            System.err.println("Failed to read file: " + e.getMessage());
        }
    }
}
