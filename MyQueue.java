import java.util.LinkedList;

/**
 * 一個簡單的泛型 Queue 實作
 * 使用 JCF 的 LinkedList 當作底層容器
 * 注意：我們沒有直接用 java.util.Queue，只是「使用」了一個 List 類別
 */
public class MyQueue<E> {

    // 底層用 LinkedList 來存放元素，前端 = 開頭，後端 = 尾巴
    private LinkedList<E> list;

    public MyQueue() {
        list = new LinkedList<>();
    }

    /** 將元素排入隊伍尾端（enqueue） */
    public void enqueue(E item) {
        list.addLast(item);   // 尾端加入
    }

    /** 將隊伍前端元素移除並回傳（dequeue） */
    public E dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return list.removeFirst();  // 從前端取出
    }

    /** 查看隊伍前端的元素（不移除） */
    public E peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return list.getFirst();
    }

    /** 目前佇列中有幾個元素 */
    public int size() {
        return list.size();
    }

    /** 佇列是否為空 */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
