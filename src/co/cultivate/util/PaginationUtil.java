package co.cultivate.util;

public class PaginationUtil {

    public static void printPageInfo(int page, int totalPages) {
        System.out.println("📄 Page " + page + " of " + totalPages);
        System.out.println("[n] Next  [p] Previous  [0] Exit");
    }
}
