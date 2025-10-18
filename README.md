# CPU-Scheduling
# ⚙️ CPU Scheduling Algorithms in Java

A complete, **menu-driven Java project** that demonstrates how different **CPU Scheduling algorithms** work in Operating Systems.  
This program allows you to **simulate and compare** various scheduling techniques, calculate average waiting and turnaround times, and understand how process scheduling impacts CPU performance.

---

## 🧠 Overview

In modern operating systems, **CPU scheduling** is the process of deciding which process in the ready queue will be assigned the CPU next.  
Efficient CPU scheduling improves **CPU utilization**, **throughput**, and **system responsiveness**.

This project aims to help students and developers **visualize and compare** how different scheduling algorithms behave using a simple console-based interface.

---

## 🚀 Features

✅ All major CPU scheduling algorithms implemented  
✅ Menu-driven interface for easy switching between algorithms  
✅ Displays Gantt chart-style results (WT, TAT for each process)  
✅ Calculates average waiting time and turnaround time  
✅ Preemptive and non-preemptive methods included  
✅ Fully open-source and ready to use for OS lab or GitHub portfolio  

---

## 🧩 Algorithms Implemented

| No. | Algorithm | Type | Description |
|-----|------------|------|-------------|
| 1️⃣ | **First Come First Serve (FCFS)** | Non-preemptive | Processes are executed in the order they arrive. Simple but may cause **Convoy Effect**. |
| 2️⃣ | **Shortest Job First (SJF)** | Non-preemptive | Executes the process with the shortest burst time first — minimizes waiting time. |
| 3️⃣ | **Shortest Remaining Time First (SRTF)** | Preemptive | Like SJF, but can preempt running process if a new one arrives with a shorter burst time. |
| 4️⃣ | **Priority Scheduling** | Non-preemptive | Processes with higher priority are executed first. Priorities are user-assigned. |
| 5️⃣ | **Round Robin (RR)** | Preemptive | Each process is assigned a fixed time quantum. Fair scheduling used in time-sharing systems. |

---

## 🧮 Key Terms

| Term | Description |
|------|-------------|
| **Burst Time (BT)** | Time required by a process to complete execution |
| **Arrival Time (AT)** | Time when process enters the ready queue |
| **Waiting Time (WT)** | Time a process waits before getting CPU |
| **Turnaround Time (TAT)** | Total time taken from arrival to completion |
| **Response Time (RT)** | Time from arrival until first CPU allocation |






