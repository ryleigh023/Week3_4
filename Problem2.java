class Client {
    String name;
    int riskScore;
    double accountBalance;

    public Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return name + ":" + riskScore;
    }
}

public class Problem2 {
    public static void bubbleSort(Client[] clients) {
        int n = clients.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("BubbleSort Swaps: " + swaps);
    }

    public static void insertionSortDesc(Client[] clients) {
        int n = clients.length;
        for (int i = 1; i < n; i++) {
            Client key = clients[i];
            int j = i - 1;
            while (j >= 0 && (clients[j].riskScore < key.riskScore || 
                 (clients[j].riskScore == key.riskScore && clients[j].accountBalance < key.accountBalance))) {
                clients[j + 1] = clients[j];
                j = j - 1;
            }
            clients[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Client[] clients = {
            new Client("clientC", 80, 5000),
            new Client("clientA", 20, 10000),
            new Client("clientB", 50, 2000)
        };

        Client[] bubbleClients = clients.clone();
        bubbleSort(bubbleClients);
        System.out.print("Bubble (asc): [");
        for (int i=0; i<bubbleClients.length; i++) {
            System.out.print(bubbleClients[i].name.replace("client", "") + ":" + bubbleClients[i].riskScore + (i < bubbleClients.length - 1 ? ", " : ""));
        }
        System.out.println("]");

        Client[] insertionClients = clients.clone();
        insertionSortDesc(insertionClients);
        System.out.print("Insertion (desc): [");
        for (int i=0; i<insertionClients.length; i++) {
             System.out.print(insertionClients[i].name.replace("client", "") + ":" + insertionClients[i].riskScore + (i < insertionClients.length - 1 ? ", " : ""));
        }
        System.out.println("]");

        System.out.print("Top 3 risks: ");
        int topN = Math.min(3, insertionClients.length);
        for (int i = 0; i < topN; i++) {
            System.out.print(insertionClients[i].name.replace("client", "") + "(" + insertionClients[i].riskScore + ")" + (i < topN - 1 ? ", " : ""));
        }
        System.out.println();
    }
}
