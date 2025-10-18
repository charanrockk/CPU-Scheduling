package scheduling;

import java.util.List;
import java.util.LinkedList;
import java.util.Queue;

public class RoundRobin implements Scheduler {
    private int timeQuantum;

    public RoundRobin(int timeQuantum) {
        this.timeQuantum = timeQuantum;
    }

    @Override
    public void schedule(List<Process> processes) {
        // sort by arrival time
        processes.sort((p1, p2) -> Integer.compare(p1.arrivalTime, p2.arrivalTime));

        int currentTime = 0;
        Queue<Process> readyQueue = new LinkedList<>();
        int n = processes.size();
        int completed = 0;
        boolean[] taken = new boolean[n];

        while (completed < n) {
            // add arrived processes to ready queue
            for (int i = 0; i < n; i++) {
                Process p = processes.get(i);
                if (!taken[i] && p.arrivalTime <= currentTime) {
                    readyQueue.add(p);
                    taken[i] = true;
                }
            }
            if (readyQueue.isEmpty()) {
                currentTime++;
                continue;
            }
            Process cur = readyQueue.poll();
            if (cur.startTime == -1) {
                cur.startTime = currentTime;
            }
            int execTime = Math.min(timeQuantum, cur.remainingTime);
            cur.remainingTime -= execTime;
            currentTime += execTime;

            // add new arrivals during this time slice
            for (int i = 0; i < n; i++) {
                Process p = processes.get(i);
                if (!taken[i] && p.arrivalTime <= currentTime) {
                    readyQueue.add(p);
                    taken[i] = true;
                }
            }

            if (cur.remainingTime > 0) {
                readyQueue.add(cur);
            } else {
                completed++;
                cur.completionTime = currentTime;
                cur.turnAroundTime = cur.completionTime - cur.arrivalTime;
                cur.waitingTime = cur.turnAroundTime - cur.burstTime;
            }
        }

        System.out.println("=== Round Robin (q = " + timeQuantum + ") ===");
        for (Process p : processes) {
            System.out.println(p);
        }
        double avgWT = processes.stream().mapToDouble(p -> p.waitingTime).average().orElse(0);
        double avgTAT = processes.stream().mapToDouble(p -> p.turnAroundTime).average().orElse(0);
        System.out.printf("Average WT = %.2f, Average TAT = %.2f%n", avgWT, avgTAT);
    }
}
