public class Problem6 {
    public static void linearSearch(int[] risks, int target) {
        int comparisons = 0;
        boolean found = false;
        for (int i = 0; i < risks.length; i++) {
            comparisons++;
            if (risks[i] == target) {
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Linear: threshold=" + target + " -> not found (" + comparisons + " comps)");
        }
    }

    public static void binarySearchBands(int[] sortedRisks, int target) {
        int low = 0;
        int high = sortedRisks.length - 1;
        int floor = -1;
        int ceiling = -1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            if (sortedRisks[mid] == target) {
                floor = sortedRisks[mid];
                ceiling = sortedRisks[mid];
                break;
            } else if (sortedRisks[mid] < target) {
                floor = sortedRisks[mid];
                low = mid + 1;
            } else {
                ceiling = sortedRisks[mid];
                high = mid - 1;
            }
        }

        System.out.println("Binary floor(" + target + "): " + floor + ", ceiling: " + ceiling + " (" + comparisons + " comps)");
    }

    public static void main(String[] args) {
        int[] sortedRisks = {10, 25, 50, 100};
        linearSearch(sortedRisks, 30);
        binarySearchBands(sortedRisks, 30);
    }
}
