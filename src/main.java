import scheduling.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of processes: ");
        int n = sc.nextInt();

        List<Process> processes = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.printf("Process %d — arrival time, burst time, (priority): ", i);
            int at = sc.nextInt();
            int bt = sc.nextInt();
            System.out.print("Priority (enter 0 if not used): ");
            int prio = sc.nextInt();
            processes.add(new Process("P" + i, at, bt, prio));
        }

        System.out.println("\nChoose algorithm:");
        System.out.println("1. FCFS");
        System.out.println("2. SJF non‑preemptive");
        System.out.println("3. SJF preemptive");
        System.out.println("4. Priority non‑preemptive");
        System.out.println("5. Priority preemptive");
        System.out.println("6. Round Robin");
        int choice = sc.nextInt();

        Scheduler scheduler = null;
        switch (choice) {
            case 1:
                scheduler = new FCFS();
                break;
            case 2:
                scheduler = new SJFNonPreemptive();
                break;
            case 3:
                scheduler = new SJFPreemptive();
                break;
            case 4:
                scheduler = new PriorityNonPreemptive();
                break;
            case 5:
                scheduler = new PriorityPreemptive();
                break;
            case 6:
                System.out.print("Enter time quantum: ");
                int q = sc.nextInt();
                scheduler = new RoundRobin(q);
                break;
            default:
                System.out.println("Invalid choice");
                System.exit(1);
        }

        scheduler.schedule(processes);
        sc.close();
    }
}
