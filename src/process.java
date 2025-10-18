package scheduling;

public class Process {
    public String pid;
    public int arrivalTime;
    public int burstTime;
    public int remainingTime;  // for preemptive
    public int priority;

    public int startTime = -1;
    public int completionTime;
    public int waitingTime;
    public int turnAroundTime;

    public Process(String pid, int at, int bt) {
        this.pid = pid;
        this.arrivalTime = at;
        this.burstTime = bt;
        this.remainingTime = bt;
        this.priority = 0;
    }

    public Process(String pid, int at, int bt, int prio) {
        this(pid, at, bt);
        this.priority = prio;
    }

    @Override
    public String toString() {
        return String.format("%s: AT=%d, BT=%d, WT=%d, TAT=%d", 
            pid, arrivalTime, burstTime, waitingTime, turnAroundTime);
    }
}
