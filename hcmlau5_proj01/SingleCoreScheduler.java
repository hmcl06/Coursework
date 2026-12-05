package singlecorescheduler;

/**
 * A application to simulate a non-preemptive scheduler for a single-core CPU
 * using a heap-based implementation of a priority queue
 * @author William Duncan, Heath McLaughlin
 * @see PQueue.java, PCB.java
 * <pre>
 * DATE: 09-27-2026
 * File:SingleCoreScheduler.java
 * Course: csc 3102
 * Programming Project # 1
 * Instructor: Dr. Duncan
 * Usage: SingleCoreScheduler <number of cylces> <-R or -r> <probability of a  process being created per cycle>  or,
 *        SingleCoreScheduler <number of cylces> <-F or -f> <file name of file containing processes>,
 *        The simulator runs in either random (-R or -r) or file (-F or -f) mode 
 * </pre>
 */


import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class SingleCoreScheduler
{
    /**
     * Single-core processor with non-preemptive scheduling simulator    
     * @param args an array of strings containing command line arguments
     * args[0] - number of cyles to run the simulation
     * args[1] - the mode: -r or -R for random mode and -f or -F for file mode
     * args[2] - if the mode is random, this entry contains the probability that
     * a process is created per cycle and if the simulator is running in
     *           file mode, this entry contains the name of the file containing the 
     *           the simulated jobs. In file mode, each line of the input file is  
     *           in this format: 
     * <process ID> <priority value> <cycle of process creation> <time required to execute> 
     */
    public static void main(String []args) throws PQueueException, IOException
    {
        if (args.length != 3)
        {
            System.out.println("Usage: SingleCoreScheduler <number of cycles> <-R or -r> <probability of a  process being created per cycle>  or ");
            System.out.println("       SingleCoreScheduler <number of cycles> <-F or -f> <file name of file containing processes>");
            System.out.println("The simulator runs in either random (-R or -r) or file (-F or -f) mode.");
            System.exit(1);
        }
		//Complete the implementation of this method
        Random rand = new Random(System.currentTimeMillis());
        
        int numCycles = 0;
        try {
        	numCycles = Integer.parseInt(args[0]);
        	if (numCycles <= 0) {
        		throw new NumberFormatException();
        	}
        }
        catch (NumberFormatException e) {
        	System.out.println("Usage: SingleCoreScheduler <number of cycles> <-R or -r> <probability of a process being created per cycle> or ");
        	System.out.println("       SingleCoreScheduler <number of cycles> <-F or -f> <file name of file containing processes>");
        	System.out.println("The simulator runs in either random (-R or -r) or file (-F or -f) mode.");
        	System.exit(1);
        }
        
        boolean randomMode;
        if (args[1].equalsIgnoreCase("-r")) {
        	randomMode = true;
        }
        else if (args[1].equalsIgnoreCase("-f")) {
        	randomMode = false;
        }
        else {
        	System.out.println("Usage: SingleCoreScheduler <number of cycles> <-R or -r> <probability of a process being created per cycle> or ");
        	System.out.println("       SingleCoreScheduler <number of cycles> <-F or -f> <file name of file containing processes>");
        	System.out.println("The simulator runs in either random (-R or -r) or file (-F or -f) mode.");
        	System.exit(1);
        	return;
        }
        
        double probability = 0.0;
        String filename = null;
        
        if (randomMode) {
        	try {
        		probability = Double.parseDouble(args[2]);
        		if (probability < 0.01 || probability > 1.00) {
        			throw new NumberFormatException();
        		}
        	}
        	catch (NumberFormatException e) {
        		System.out.println("Usage: SingleCoreScheduler <number of cycles> <-R or -r> <probability of a process being created per cycle> or");
        		System.out.println("       SingleCoreScheduler <number of cycles> <-F or -f> <file name of file containing processes>");
        		System.out.println("The simulator runs in either random (-R or -r) or file (-F or -f) mode.");
        		System.exit(1);
        	}
        }
        else {
        	filename = args[2];
        }
        
        Comparator<PCB> priorityOrder = Comparator.comparingInt(PCB::getPriority).thenComparingInt(PCB::getArrival);
        PQueue<PCB> readyQ = new PQueue<>(priorityOrder);
        
        List<PCB> pendingFileJobs = new java.util.ArrayList<>();
        if (!randomMode) {
        	Scanner fileScanner = new Scanner(new FileReader(filename));
        	while (fileScanner.hasNextInt()) {
        		int pid = fileScanner.nextInt();
        		int priority = fileScanner.nextInt();
        		int arrivalCycle = fileScanner.nextInt();
        		int burst = fileScanner.nextInt();
        		pendingFileJobs.add(new PCB(pid,priority, 0, arrivalCycle, burst));
        	}
        	fileScanner.close();
        }
        
        PCB current = null;
        int nextPid = 1;
        int processesCreated = 0;
        int completedCount = 0;
        long totalWait = 0;
        long totalBurstCompleted = 0;
        
        for (int cycle = 0; cycle < numCycles; cycle++) {
        	System.out.println("*** Cycle #: " + cycle);
        	
        	if (current == null) {
        		if (readyQ.isEmpty()) {
        			System.out.println("The CPU is idle.");
        		}
        		else {
        			current = readyQ.remove();
        			current.execute();
        			current.setStart(cycle);
        			current.setWait(cycle - current.getArrival());
        			System.out.println("Process #" + current.getPid() + " is executing.");
        		}
        	}
        	else if (cycle >= current.getStart() + current.getBurst()) {
        		System.out.println("Process #" + current.getPid() + " has just terminated.");
        		completedCount++;
        		totalWait += current.getWait();
        		totalBurstCompleted += current.getBurst();
        		current = null;
        	}
        	else {
        		System.out.println("Process #" + current.getPid() + " is executing.");
        	}
        	
        	PCB newProcess = null;
        	if (randomMode) {
        		double q = rand.nextDouble();
        		if (q <= probability) {
        			int priority = rand.nextInt(40) - 20;
        			int burst = rand.nextInt(100) + 1;
        			newProcess = new PCB(nextPid, priority, 0, cycle, burst);
        			nextPid++;
        		}
        	}
        	else {
        		for (int i = 0; i < pendingFileJobs.size(); i++) {
        			if (pendingFileJobs.get(i).getArrival() == cycle) {
        				newProcess = pendingFileJobs.remove(i);
        				break;
        			}
        		}
        	}
        	
        	if (newProcess != null) {
        		readyQ.add(newProcess);
        		processesCreated++;
        		System.out.println("Adding job with pid #" + newProcess.getPid() + " and priority " + newProcess.getPriority() + " and burst " + newProcess.getBurst() + ".");
        	}
        	else {
        		System.out.println("No new job this cycle.");
        	}
        }

    	double avgCreatedPerCycle = (double) processesCreated / numCycles;
    	double throughput = completedCount == 0 ? 0.0 : (double) totalBurstCompleted / completedCount;
    	double avgWait = completedCount == 0 ? 0.0 : (double) totalWait / completedCount;
    	
    	System.out.println("The average number of process created per cycle is " + avgCreatedPerCycle + ". ");
    	System.out.println("The throughput is " + throughput + " cycles. ");
    	System.out.println("The average wait time per process is " + avgWait + ".");
    }
}