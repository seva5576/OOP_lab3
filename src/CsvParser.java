import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvParser implements FileParser {
    @Override
    public List<AddressRecord> parse(String filePath) throws IOException {
        List<AddressRecord> records = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length >= 4) {
                    String city = parts[0].trim().replace("\"", "");
                    String street = parts[1].trim().replace("\"", "");
                    String house = parts[2].trim().replace("\"", "");
                    int floors = Integer.parseInt(parts[3].trim());
                    records.add(new AddressRecord(city, street, house, floors));
                }
            }
        }
        return records;
    }
}