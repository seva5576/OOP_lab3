import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner;
    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("=== Программа анализа справочников городов ===");
        while (true) {
            System.out.println("Введите путь к файлу (.csv или .xml) или 'exit' для выхода.");
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();
            // 1. Проверка на выход
            if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("выход")) {
                System.out.println("Программа завершена. До встречи!");
                break;
            }
            // 2. Проверка на пустой ввод
            if (input.isEmpty()) {
                System.out.println("Путь не может быть пустым. Попробуйте снова.");
                continue;
            }
            try {
                // 3. Выбор парсера по расширению
                FileParser parser = createParser(input);
                // 4. Замер времени
                long startTime = System.currentTimeMillis();
                // 5. Чтение и обработка
                List<AddressRecord> records = parser.parse(input);
                StatisticsCalculator.printDuplicates(records);
                StatisticsCalculator.printFloorStats(records);
                // 6. Вывод времени
                long endTime = System.currentTimeMillis();
                System.out.println("Время обработки: " + (endTime - startTime) + " мс");
            } catch (UnsupportedOperationException e) {
                System.out.println("Неподдерживаемый формат. Используйте файлы с расширением .csv или .xml");
            } catch (IOException e) {
                System.out.println("Файл не найден: " + input + ". Проверьте путь и попробуйте снова.");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка в данных файла: некорректное число этажей.");
            } catch (Exception e) {
                System.out.println("Произошла непредвиденная ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }

    // Метод для выбора нужного парсера
    private FileParser createParser(String filePath) {
        String lowerPath = filePath.toLowerCase();
        if (lowerPath.endsWith(".csv")) {
            return new CsvParser();
        } else if (lowerPath.endsWith(".xml")) {
            return new XmlParser();
        } else {
            throw new UnsupportedOperationException("Unknown extension");
        }
    }
}
