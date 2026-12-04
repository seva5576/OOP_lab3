import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class XmlParser implements FileParser {
    @Override
    public List<AddressRecord> parse(String filePath) throws IOException {
        List<AddressRecord> records = new ArrayList<>();
        // Читаем файл построчно
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("<item")) {
                    String city = getAttr(line, "city");
                    String street = getAttr(line, "street");
                    String house = getAttr(line, "house");
                    int floor = Integer.parseInt(getAttr(line, "floor"));
                    records.add(new AddressRecord(city, street, house, floor));
                }
            }
        }
        return records;
    }

    private String getAttr(String line, String attrName) {
        // Ищем текст вида city="
        String search = attrName + "=\"";
        int start = line.indexOf(search) + search.length();
        // Ищем закрывающую кавычку
        int end = line.indexOf("\"", start);
        // Вырезаем текст между кавычками
        return line.substring(start, end);
    }
}