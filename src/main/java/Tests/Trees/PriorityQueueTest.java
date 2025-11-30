package Tests.Trees;

import Classes.PriorityQueue;

/**
 *
 * @author ruben
 */
public class PriorityQueueTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        PriorityQueue<String> pq = new PriorityQueue<String>();

        System.out.println("RULE: lower priority = out firstly");

        // scenes identically to last PEI project lmao - waiting line at the hospital
        pq.addElement("PATIENT A (HEADACHE)", 5);
        pq.addElement("PATIENT B (BAD FALL)", 2);
        pq.addElement("PATIENT C (HIGH FEVER)", 3);
        pq.addElement("PATIENT D (CARDIAC ARREST)", 1);
        pq.addElement("PATIENT E (SMALL PAIN)", 5);

        System.out.println("Attending patients in order of priority:");

        while (!pq.isEmpty()) {
            String next = pq.removeNext();
            System.out.println(" -> " + next);
        }
    }
}
