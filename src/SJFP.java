package scheduling;

import java.util.List;

public class SJFPreemptive implements Scheduler {

    @Override
    public void schedule(List<Process> processes) {
        int n = processes.size();
        int completed = 0;
        int currentTime = 0;
        int minRem; 
        int idx = -1;
        boolean check = false;

        while (completed != n) {
            minRem = Integer.MAX_VALUE;
            idx = -1;
            check = false;
            for (int i = 0; i < n; i++) {
                Process p = processes.get(i);
                if (p.arrivalTime <= currentTime && p.remainingTime > 0) {
                    if (p.remainingTime < minRem) {
                        minRem = p.remainingTime;
                        idx = i;
                        check = true;
                    }
                }
            }
            if (!check) {
                currentTime++;
                continue;
            }
            Process cur = processes.get(idx);
            // if first time starting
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

        // Print results
        System.out.println("=== SJF (preemptive / SRTF) ===");
        for (Process p : processes) {
            System.out.println(p);
        }
        double avgWT = processes.stream().mapToDouble(p -> p.waitingTime).average().orElse(0);
        double avgTAT = processes.stream().mapToDouble(p -> p.turnAroundTime).average().orElse(0);
        System.out.printf("Average WT = %.2f, Average TAT = %.2f%n", avgWT, avgTAT);
    }
}
