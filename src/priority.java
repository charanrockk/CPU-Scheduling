package scheduling;

import java.util.List;
import java.util.Comparator;

public class PriorityNonPreemptive implements Scheduler {
    @Override
    public void schedule(List<Process> processes) {
        // sort by arrival time
        processes.sort(Comparator.comparingInt(p -> p.arrivalTime));

        int n = processes.size();
        int completed = 0;
        int currentTime = 0;
        boolean[] done = new boolean[n];

        while (completed < n) {
            int idx = -1;
            int highestPrio = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                Process p = processes.get(i);
                if (!done[i] && p.arrivalTime <= currentTime) {
                    if (p.priority > highestPrio) {
                        highestPrio = p.priority;
                        idx = i;
                    }
                }
            }
            if (idx == -1) {
                currentTime++;
                continue;
            }
            Process p = processes.get(idx);
            p.startTime = currentTime;
            p.completionTime = currentTime + p.burstTime;
            p.turnAroundTime = p.completionTime - p.arrivalTime;
            p.waitingTime = p.startTime - p.arrivalTime;

            done[idx] = true;
            completed++;
            currentTime = p.completionTime;
        }

        System.out.println("=== Priority (non‑preemptive) ===");
        for (Process p : processes) {
            System.out.println(p + " (prio=" + p.priority + ")");
        }
        double avgWT = processes.stream().mapToDouble(p -> p.waitingTime).average().orElse(0);
        double avgTAT = processes.stream().mapToDouble(p -> p.turnAroundTime).average().orElse(0);
        System.out.printf("Average WT = %.2f, Average TAT = %.2f%n", avgWT, avgTAT);
    }
}
