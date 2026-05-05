# Exam 3 Capstone Project: 

## Option B - Smart Scheduler

For this project, I will build a Smart Scheduler using a priority queue with a max-heap. The real-world problem is task scheduling, where some requests are more urgent than others. For example, in an emergency room, Banking loan processing, or job scheduling system, the most important task should be handled first, even if it was not added first.

A regular queue processes items in FIFO order. However, that does not work well when some tasks have higher priority. A heap based priority queue is better because it allows the program to always remove the highest priority task first.The Smart Scheduler will use a max heap. Adding a task will take O(log n) time because the task may need to bubble up the heap. Removing the highest priority task will also take O(log n) time because the heap must bubble down after removal. Looking at the highest priority task with peek will take O(1) time because the highest priority task is always stored at the root of the heap. The space complexity will be O(n) because the scheduler must store all tasks in the heap.

## UML Diagram: 

![UML Diagram](capstone_uml.png)
![](/Users/guapguap/Desktop/Capstone_UML.png)