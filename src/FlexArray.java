public class FlexArray<T> {
    private T[] data; //the internal array
    private int size; //number of element currently stored

    public FlexArray() {
        data = (T[]) new Object[5];
        size = 0;
    }

    public void add(T element) {
        if (size == data.length) {
            resize(); //expand capacity if full
        }
        data[size++] = element;
    }

    public T get(int index){
        if (index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        return data[index];
    }
    public void set(int index, T element){
        if (index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        data[index] = element;
    }

    public void remove(int index){
        if (index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        for (int i = index; i < size - 1; i++){
            data[i] = data[i+1];
        }
        size--;
    }
    public int size(){
        return size;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = data.length * 2;
        T[] newData = (T[]) new Object[newCapacity];
        for (int i = 0; i < data.length; i++){
            newData[i] = data[i];
        }
        data = newData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++){
            sb.append(data[i]);
            if (i < size -1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

}
