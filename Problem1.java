import java.util.ArrayList;
import java.util.List;

class Transaction {
    String id;
    double fee;
    String timestamp;

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class Problem1 {
    public static void bubbleSort(List<Transaction> transactions) {
        int n = transactions.size();
        int passes = 0;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    Transaction temp = transactions.get(j);
                    transactions.set(j, transactions.get(j + 1));
                    transactions.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break;
        }
        System.out.println("BubbleSort passes: " + passes + ", swaps: " + swaps);
    }

    public static void insertionSort(List<Transaction> transactions) {
        int n = transactions.size();
        for (int i = 1; i < n; i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;
            while (j >= 0 && (transactions.get(j).fee > key.fee || 
                 (transactions.get(j).fee == key.fee && transactions.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                transactions.set(j + 1, transactions.get(j));
                j = j - 1;
            }
            transactions.set(j + 1, key);
        }
    }

    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));
        transactions.add(new Transaction("id4", 60.0, "11:00")); // High fee outlier

        List<Transaction> bubbleList = new ArrayList<>(transactions);
        bubbleSort(bubbleList);
        System.out.println("BubbleSort (fees): " + bubbleList);

        List<Transaction> insertionList = new ArrayList<>(transactions);
        insertionSort(insertionList);
        System.out.println("InsertionSort (fee+ts): " + insertionList);

        System.out.print("High-fee outliers: ");
        boolean foundOutlier = false;
        for (Transaction t : transactions) {
            if (t.fee > 50) {
                System.out.print(t.id + " ");
                foundOutlier = true;
            }
        }
        if (!foundOutlier) System.out.print("none");
        System.out.println();
    }
}
