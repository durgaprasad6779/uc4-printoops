public class OOPSBannerApp {

    public static void main(String[] args) {
        printBanner();
    }

    // Function to print OOPS banner
    public static void printBanner() {

        // Store banner lines in String array
        String[] banner = {
            " *****   *****   *****   ***** ",
            "*     * *     * *     * *      ",
            "*     * *     * *     * *      ",
            "*     * *     * *****    ***** ",
            "*     * *     * *             *",
            "*     * *     * *             *",
            " *****   *****   *       *****  "
        };

        // Loop to print each line
        for (String line : banner) {
            System.out.println(line);
        }
    }
}