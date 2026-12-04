import java.io.IOException;
import java.util.List;

public interface FileParser {
    // Метод читает файл и возвращает список объектов
    List<AddressRecord> parse(String filePath) throws IOException;
}