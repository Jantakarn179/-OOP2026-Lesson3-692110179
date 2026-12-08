// Task 5 - This file does NOT compile. It has 3 errors from the static rules.
// TODO Task 5: fix it. Follow the rules in the comments.
// Do not add static just to make an error go away.
public class StoreReport {
    String storeName;                    // must stay an instance field
    static int reportsPrinted = 0;       // must stay static

    StoreReport(String storeName) {
        this.storeName = storeName;
    }

    // fix 1: was "static void printHeader()" - it uses storeName, so it must be an instance method
    void printHeader() {
        System.out.println("=== " + storeName + " ===");
        reportsPrinted++;
    }

    void printFooter() {
        System.out.println("Reports printed: " + reportsPrinted);
    }

    static int getReportsPrinted() {     // must stay static
        return reportsPrinted;           // fix 2: was "this.reportsPrinted" - no "this" in a static method
    }

    public static void main(String[] args) {
        StoreReport r = new StoreReport("Campus Store");
        r.printHeader();                 // fix 3: was "printHeader();" - an instance method needs an object
        r.printFooter();
    }
}