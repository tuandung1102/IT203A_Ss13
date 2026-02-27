import java.util.*;

public class B1 {
    public static void main(String[] args) {
        ArrayList<Double> list = new ArrayList<>(
                Arrays.asList(36.5, 40.2, 37.0, 12.5, 39.8, 99.9, 36.8)
        );

        System.out.println("Danh sách ban đầu: " + list);

        Iterator<Double> it = list.iterator();
        while (it.hasNext()) {
            double t = it.next();
            if (t < 34.0 || t > 42.0) {
                it.remove();
            }
        }

        System.out.println("Danh sách sau khi lọc: " + list);

        double sum = 0;
        for (double t : list) sum += t;
        double avg = sum / list.size();

        System.out.printf("Nhiệt độ trung bình: %.2f\n", avg);
    }
}