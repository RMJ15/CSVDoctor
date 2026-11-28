package CSVFunctions;

import java.io.*;

public class Main {
    public static void main(String[] args) {
      CSVHeaderChecker checker = new CSVHeaderChecker();
      checker.checkHeader("/home/rmj15/IdeaProjects/JavaProjects/Portfolio/CSVDoctor/src/CSVFunctions/sample-simple.csv");

    }
}