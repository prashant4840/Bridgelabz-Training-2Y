public class ReturnStack {

    private class Node {
        Book data;
        Node next;

        Node(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public void returnBook(Book book) {
        Node newNode = new Node(book);
        newNode.next = top;
        top = newNode;
    }

    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }

        Book book = top.data;
        top = top.next;
        return book;
    }

    public Book peekTopReturn() {
        if (top == null) {
            return null;
        }

        return top.data;
    }
}
