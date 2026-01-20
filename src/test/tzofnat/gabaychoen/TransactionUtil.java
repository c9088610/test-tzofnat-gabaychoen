package test.tzofnat.gabaychoen;
import java.io.*;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.*;


public class TransactionUtil {


    private static String filePath = "D:/transaction.csv";
    private static Map<School, List<Transaction>> transactionMap;

    // קריאת שורות הקובץ
    private static List<String> getFileRows() {
        List<String> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath), "UTF-8"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                rows.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rows;
    }

    // המרת שורה לרשימת עמודות
    private static List<String> convertRowToCols(String row) {
        return Arrays.asList(row.split(","));
    }

    // בניית מפת העסקאות
    private static Map<School, List<Transaction>> buildTransactionsMap() {
        transactionMap = new HashMap<>();
        List<String> rows = getFileRows();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (int i = 1; i < rows.size(); i++) { // דילוג על כותרת
            List<String> cols = convertRowToCols(rows.get(i));

            int schoolId = Integer.parseInt(cols.get(0));
            String schoolName = cols.get(1);
            int transactionId = Integer.parseInt(cols.get(2));
            String description = cols.get(3);
            LocalDate date = LocalDate.parse(cols.get(4), formatter);
            float price = Float.parseFloat(cols.get(5));

            School school = new School(schoolId, schoolName);
            Transaction transaction = new Transaction(transactionId, description, date, price);

            transactionMap.computeIfAbsent(school, k -> new ArrayList<>()).add(transaction);
        }
        return transactionMap;
    }

    // חישוב בית הספר עם העסקאות הגבוהות ביותר בחודש ושנה נתונים
    public static School maxSchoolForMonth(Month month, int year) {
        buildTransactionsMap();

        return transactionMap.entrySet()
                .stream()
                .max(Comparator.comparingDouble(entry ->
                        entry.getValue().stream()
                                .filter(t -> t.getDate().getMonth() == month && t.getDate().getYear() == year)
                                .mapToDouble(Transaction::getPrice)
                                .sum()
                ))
                .map(Map.Entry::getKey)
                .orElse(null);
    }
}
