package LinkedList;

public class Entity {
    private Object data;

    public Entity(Object data) {
        this.data = data;
    }

    public Object getData() {
        return data;
    }

    @Override
    public String toString() {
        return String.valueOf(this.data);
    }
}
