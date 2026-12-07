package core;

public class Main {
    public static void main(String[] args) {
      CSVHeaderChecker checker = new CSVHeaderChecker();
      checker.checkHeader("src/main/resources/sample-simple.csv");

    }
}