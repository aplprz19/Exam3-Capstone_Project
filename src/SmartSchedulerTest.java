import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SmartSchedulerTest {

    @Test
    public void testHighestPriorityComesFirst() {
        SmartScheduler scheduler = new SmartScheduler();

        scheduler.add(new Task("Low", 1));
        scheduler.add(new Task("High", 10));
        scheduler.add(new Task("Medium", 5));

        assertEquals(10, scheduler.pollTask().getPriority());
    }

    @Test
    public void testPeekDoesNotRemoveTask() {
        SmartScheduler scheduler = new SmartScheduler();

        scheduler.add(new Task("High", 10));

        assertEquals(10, scheduler.peekTask().getPriority());
        assertEquals(10, scheduler.pollTask().getPriority());
    }

    @Test
    public void testEmptySchedulerReturnsNull() {
        SmartScheduler scheduler = new SmartScheduler();

        assertNull(scheduler.peekTask());
        assertNull(scheduler.pollTask());
        assertTrue(scheduler.isEmpty());
    }

    @Test
    public void testTiedPriorities() {
        SmartScheduler scheduler = new SmartScheduler();

        scheduler.add(new Task("Task A", 5));
        scheduler.add(new Task("Task B", 5));

        assertEquals(5, scheduler.pollTask().getPriority());
        assertEquals(5, scheduler.pollTask().getPriority());
    }
}