import java.util.Arrays;

public class Problem5 {
    public static void linearSearch(String[] logs, String target) {
        int firstIndex = -1;
        int lastIndex = -1;
        int comparisons = 0;

        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].equals(target)) {
                if (firstIndex == -1) {
                    firstIndex = i;
                }
                lastIndex = i;
            }
        }
        System.out.println("Linear first " + target + ": index " + firstIndex + " (" + comparisons + " comparisons)");
    }

    public static void binarySearch(String[] sortedLogs, String target) {
        int low = 0;
        int high = sortedLogs.length - 1;
        int firstOccurrence = -1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            int cmp = sortedLogs[mid].compareTo(target);
            
            if (cmp == 0) {
                firstOccurrence = mid;
                high = mid - 1; // Keep searching left for the first occurrence
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (firstOccurrence != -1) {
            int count = 0;
            for (int i = firstOccurrence; i < sortedLogs.length && sortedLogs[i].equals(target); i++) {
                count++;
            }
            System.out.println("Binary " + target + ": index " + firstOccurrence + " (" + comparisons + " comparisons), count=" + count);
        } else {
            System.out.println("Binary " + target + ": not found");
        }
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};
        linearSearch(logs, "accB");

        String[] sortedLogs = logs.clone();
        Arrays.sort(sortedLogs); // [accA, accB, accB, accC]
        binarySearch(sortedLogs, "accB");
    }
}
