package scheduling;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class SJFNonPreemptive implements Scheduler {

    @Override
    public void schedule(List<Process> processes) {
        // sort by arrival time initially
        processes.sort(Comparator.comparingInt(p -> p.arrivalTime));

        int n = processes.size();
        int completed = 0;
        int currentTime = 0;
        boolean[] isDone = new boolean[n];

        while (completed < n) {
            int idx = -1;
            int minBurst = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                Process p = processes.get(i);
                if (!isDone[i] && p.arrivalTime <= currentTime) {
                    if (p.burstTime < minBurst) {
                        minBurst = p.burstTime;
                        idx = i;
                    }
                }
            }
            if (idx == -1) {
                // no process has arrived yet
                currentTime++;
                continue;
            }
            Process p = processes.get(idx);
            p.startTime = currentTime;
            p.completionTime = currentTime + p.burstTime;
            p.turnAroundTime = p.completionTime - p.arrivalTime;
            p.waitingTime = p.startTime - p.arrivalTime;

            isDone[idx] = true;
            completed++;
            currentTime = p.completionTime;
        }

        // Print results
        System.out.println("=== SJF (non‑preemptive) ===");
        for (Process p : processes) {
            System.out.println(p);
        }
        double avgWT = processes.stream().mapToDouble(p -> p.waitingTime).average().orElse(0);
        double avgTAT = processes.stream().mapToDouble(p -> p.turnAroundTime).average().orElse(0);
        System.out.printf("Average WT = %.2f, Average TAT = %.2f%n", avgWT, avgTAT);
    }
}
