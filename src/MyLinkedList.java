import java.util.Iterator;

public class MyLinkedList<T> implements Iterable {
    private Node first;
    private Node last;

    public MyLinkedList() {
        first = null;
        last = null;
    }

    private class Node {
        private T data;
        private Node prev;
        private Node next;

        public Node(T data, Node prev, Node next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    public boolean isEmpty() {
        return (first == null);
    }

    public void add(T item) {
        if (!isEmpty()) {
            Node prev = last;
            last = new Node(item, prev, null);
            prev.next = last;
        } else {
            last = new Node(item, null, null);
            first = last;
        }
    }

    //вот здесь добавляю первого
    public void addFirst(T item) {
        if (!isEmpty()) {
            Node next = first;
            first = new Node(item, null, next);
        } else {
            first = new Node(item, null, null);
            last = first;
        }
    }

    public boolean remove(T item) {
        if (isEmpty()) {
            throw new IllegalStateException(
                    "Cannot remove() from and empty list.");
        }



        boolean result = false;
        Node prev = null;
        Node curr = first;
        // ищем элемент
        while (curr.next != null && !curr.data.equals(item)) {
            prev = curr;
            curr = prev.next;
        }
        // если нашли - удаляем
        if (curr.data.equals(item)) {
            // удаляем единственный элемент в списке
            if (first == last) {
                first = null;
            }
            // удаляем первый элемент
            else if (curr == first) {
                first.next.prev = null;
                first = first.next;
            }
            // удаляем последний элемент
            else if (curr == last) {
                last = prev;
                last.next = null;
            }
            // удаляем из середины
            else {
                prev.next = curr.next;
                curr.next.prev = prev;

            }
            result = true;
        }
        return result;
    }


    @Override
    public Iterator iterator() {
        return new Itr();
    }

    private class Itr implements Iterator {
        private Node cursor = first;

        @Override
        public boolean hasNext() {
            return cursor != null;
        }

        @Override
        public Object next() {
            T item = cursor.data;
            cursor = cursor.next;
            return item;
        }
    }
}
