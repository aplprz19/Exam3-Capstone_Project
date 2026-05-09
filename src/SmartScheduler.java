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

    public Task pollTask() {
        if (heap.isEmpty()) {
            return null;
        }

        Task highestPriorityTask = heap.get(0);

        Task lastTask = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastTask);
            bubbleDown(0);
        }

        return highestPriorityTask;
    }

    private void bubbleDown(int index) {
        int size = heap.size();

        while (index < size) {
            int leftChild = (2 * index) + 1;
            int rightChild = (2 * index) + 2;

            int largest = index;

            if (leftChild < size &&
                    heap.get(leftChild).getPriority() > heap.get(largest).getPriority()) {

                largest = leftChild;
            }

            if (rightChild < size &&
                    heap.get(rightChild).getPriority() > heap.get(largest).getPriority()) {

                largest = rightChild;
            }

            if (largest == index) {
                break;
            }

            swap(index, largest);
            index = largest;
        }
    }
}
