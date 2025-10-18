package scheduling;

import java.util.List;
import java.util.Comparator;

public class FCFS implements Scheduler {

    @Override
    public void schedule(List<Process> processes) {
        // sort by arrival time
        processes.sort(Comparator.comparingInt(p -> p.arrivalTime));

        int currentTime = 0;
        for (Process p : processes) {
            if (currentTime < p.arrivalTime) {
                currentTime = p.arrivalTime;
            }
            p.startTime = currentTime;
            p.completionTime = currentTime + p.burstTime;
            p.turnAroundTime = p.completionTime - p.arrivalTime;
            p.waitingTime = p.startTime - p.arrivalTime;

            currentTime = p.completionTime;
        }

        // Print results
        System.out.println("=== FCFS Scheduling ===");
        for (Process p : processes) {
            System.out.println(p);
        }
        double avgWT = processes.stream().mapToDouble(p -> p.waitingTime).average().orElse(0);
        double avgTAT = processes.stream().mapToDouble(p -> p.turnAroundTime).average().orElse(0);
        System.out.printf("Average WT = %.2f, Average TAT = %.2f%n", avgWT, avgTAT);
    }
}
