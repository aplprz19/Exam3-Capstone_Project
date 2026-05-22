public class Main {
    public static void main(String[] args) {
        SmartScheduler scheduler = new SmartScheduler();

        scheduler.add(new Task("Low priority task", 1));
        scheduler.add(new Task("High priority task", 10));
        scheduler.add(new Task("Medium priority task", 5));

        Task first = scheduler.pollTask();

        if (first != null && first.getPriority() == 10) {
            System.out.println("PASS: Highest priority task was removed first.");
        } else {
            System.out.println("FAIL: Highest priority task was not removed first.");
        }

        SmartScheduler emptyScheduler = new SmartScheduler();

        if (emptyScheduler.peekTask() == null && emptyScheduler.pollTask() == null) {
            System.out.println("PASS: Empty scheduler returns null.");
        } else {
            System.out.println("FAIL: Empty scheduler did not handle empty case correctly.");
        }

        SmartScheduler tieScheduler = new SmartScheduler();

        tieScheduler.add(new Task("Task A", 5));
        tieScheduler.add(new Task("Task B", 5));

        if (tieScheduler.pollTask().getPriority() == 5 &&
                tieScheduler.pollTask().getPriority() == 5) {
            System.out.println("PASS: Scheduler handles tied priorities.");
        } else {
            System.out.println("FAIL: Scheduler did not handle tied priorities.");
        }
    }
}