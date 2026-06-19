package thread_problems;

import java.util.PriorityQueue;

public class TaskSchedular {

    public static void main(String[] args) {

        PriorityQueue<Job> queue = new PriorityQueue<>(3,(j1, j2) -> Integer.compare(j2.priority, j1.priority));

        queue.add(new Job("Email Report", 2));
        queue.add(new Job("Database Backup", 5));
        queue.add(new Job("UI Refresh", 3));

        while (!queue.isEmpty()){
            Job job = queue.poll();
            System.out.println("Executing " + job);
        }

    }

    static class Job{
        Integer priority;
        String taksName;

        public Job(String taksName,Integer priority) {
            this.priority = priority;
            this.taksName = taksName;
        }

        @Override
        public String toString() {
            return "Job{" +
                    "priority=" + priority +
                    ", taksName='" + taksName + '\'' +
                    '}';
        }

    }
}
