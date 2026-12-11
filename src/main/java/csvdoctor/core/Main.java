package csvdoctor.core;

public class Main {
    public static void main(String[] args) {
      CsvHeaderChecker checker = new CsvHeaderChecker();
      checker.checkHeader("src/main/resources/sample-simple.csv");

    }
}