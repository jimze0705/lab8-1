import java.util.LinkedList;

class MyQueue<T> {
    private LinkedList<T> queue; // 使用 LinkedList 來模擬 Queue 結構

    public MyQueue() {
        queue = new LinkedList<>();
    }

    // 加入元素到隊尾
    public void enqueue(T item) {
        queue.addLast(item);
    }

    // 從隊首取出元素
    public T dequeue() {
        if (queue.isEmpty()) {
            return null; // 或可丟出例外：throw new NoSuchElementException();
        }
        return queue.removeFirst();
    }

    // 檢查是否為空
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // 回傳目前元素個數
    public int size() {
        return queue.size();
    }
}

public class QueueExample {
    public static void main(String[] args) {
        MyQueue<Integer> intQueue = new MyQueue<>();
        //do some test if needed
    }
}


//我的Junit測試會測這個Object，這邊以下請不要修改
//---------------------------------------------------------------------------------
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
//---------------------------------------------------------------------------------