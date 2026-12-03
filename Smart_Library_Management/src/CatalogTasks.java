public class CatalogTasks {

    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;

        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }

    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int count = 0;

        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }
}
