import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatisticsCalculator {
    public static void printDuplicates(List<AddressRecord> records) {
        Map<AddressRecord, Integer> counts = new HashMap<>();
        for (AddressRecord record : records) {
            counts.put(record, counts.getOrDefault(record, 0) + 1);
        }
        System.out.println("--- Дублирующиеся записи ---");
        boolean found = false;
        for (Map.Entry<AddressRecord, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " — повторяется " + entry.getValue() + " раз(а)");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Дубликатов не найдено.");
        }
    }

    public static void printFloorStats(List<AddressRecord> records) {
        Map<String, int[]> cityStats = new HashMap<>();
        for (AddressRecord record : records) {
            int[] floors = cityStats.computeIfAbsent(record.getCity(), k -> new int[5]);
            if (record.getFloors() >= 1 && record.getFloors() <= 5) {
                floors[record.getFloors() - 1]++;
            }
        }
        System.out.println("\n--- Статистика по этажам (1-5) в городах ---");
        for (Map.Entry<String, int[]> entry : cityStats.entrySet()) {
            int[] c = entry.getValue();
            System.out.println(entry.getKey() + ": 1эт=" + c[0] + ", 2эт=" + c[1]
                    + ", 3эт=" + c[2] + ", 4эт=" + c[3] + ", 5эт=" + c[4]);
        }
    }
}