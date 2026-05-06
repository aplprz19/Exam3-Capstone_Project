import java.util.ArrayList;

public class SmartScheduler {
    private ArrayList<Task> heap;

    public SmartScheduler() {
        heap = new ArrayList<>();
    }

    public void add(Task task) {
        heap.add(task);
        bubbleUp(heap.size() - 1);
    }

    public Task peekTask() {
        if (heap.isEmpty()) {
            return null;
        }

        return heap.get(0);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    private void bubbleUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;

            Task currentTask = heap.get(index);
            Task parentTask = heap.get(parentIndex);

            if (currentTask.getPriority() <= parentTask.getPriority()) {
                break;
            }

            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    private void swap(int firstIndex, int secondIndex) {
        Task temp = heap.get(firstIndex);
        heap.set(firstIndex, heap.get(secondIndex));
        heap.set(secondIndex, temp);
    }
}
