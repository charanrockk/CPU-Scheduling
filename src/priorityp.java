package scheduling;

import java.util.List;

public class PriorityPreemptive implements Scheduler {

    @Override
    public void schedule(List<Process> processes) {
        int n = processes.size();
        int completed = 0;
        int currentTime = 0;

        while (completed < n) {
            int idx = -1;
            int highestPrio = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                Process p = processes.get(i);
                if (p.arrivalTime <= currentTime && p.remainingTime > 0) {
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
            Process cur = processes.get(idx);
            if (cur.startTime == -1) {
                cur.startTime = currentTime;
            }
            cur.remainingTime--;
            currentTime++;

            if (cur.remainingTime == 0) {
                completed++;
                cur.completionTime = currentTime;
                cur.turnAroundTime = cur.completionTime - cur.arrivalTime;
                cur.waitingTime = cur.turnAroundTime - cur.burstTime;
            }
        }

        System.out.println("=== Priority (preemptive) ===");
        for (Process p : processes) {
            System.out.println(p + " (prio=" + p.priority + ")");
        }
        double avgWT = processes.stream().mapToDouble(p -> p.waitingTime).average().orElse(0);
        double avgTAT = processes.stream().mapToDouble(p -> p.turnAroundTime).average().orElse(0);
        System.out.printf("Average WT = %.2f, Average TAT = %.2f%n", avgWT, avgTAT);
    }
}
