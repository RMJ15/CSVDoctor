package csvdoctor.core;

public class Main {
    public static void main(String[] args) {

        if(args.length == 0) {
            System.err.println("Usage: java -cp target/classes csvdoctor.core.Main <path-to-csv>");
            System.exit(1);
            return;

        }

        String path = args[0];
        CsvHeaderChecker checker = new CsvHeaderChecker();
        checker.checkHeader(path);

    }
}