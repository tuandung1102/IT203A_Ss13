import java.util.*;

public class B2 {
    public static void main(String[] args) {
        List<String> input = Arrays.asList(
                "Paracetamol", "Ibuprofen", "Panadol",
                "Paracetamol", "Aspirin", "Ibuprofen"
        );

        List<String> result = new ArrayList<>();

        for (String s : input) {
            if (!result.contains(s)) {
                result.add(s);
            }
        }

        Collections.sort(result);

        System.out.println("Input: " + input);
        System.out.println("Output: " + result);
    }
}