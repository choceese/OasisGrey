import java.util.Scanner;
public class Map{
    public static class Node {
        public final int id;
        public final String nodeType;
        public final int[] nextIds;
        public boolean visited;

        public Node(int id, String nodeType, int[] nextIds, boolean visited){
            this.id = id;
            this.nodeType = nodeType;
            this.nextIds = nextIds;
            this.visited = false;
        }
    }
    public static final String CYAN= "\u001B[38;5;117m";
    public static final String CYAN2= "\u001B[38;5;085m";
    public static final String GREY = "\u001B[38;5;103m";
    public static final String RESET = "\u001B[0m";
    private final Node[] nodes;  
    private Node currentNode;   
    private final Scanner scan;
    private DataCenter compRate;
    public Map(Scanner scan, DataCenter compRate){
        this.scan = scan;
        this.compRate = compRate;
        this.nodes = new Node[]{
            new Node(0, "START", new int[] { 1 }, false),
            new Node(1, "CAMP", new int[] { 2, 3 }, false),
            new Node(2, "OASIS", new int[] { 4 }, false),
            new Node(3, "CAMP", new int[] { 5 }, false),
            new Node(4, "CAMP", new int[] { 6 }, false),
            new Node(5, "OASIS", new int[] { 6, 7 }, false),
            new Node(6, "CAMP", new int[] { 7, 8 }, false),
            new Node(7, "CAMP", new int[] { 9 }, false),
            new Node(8, "OASIS",       new int[] { 10 }, false),
            new Node(9, "CAMP",        new int[] { 11 }, false),
            new Node(10, "CAMP",       new int[] { 11 }, false),
            new Node(11, "FINAL BOSS", new int[] {}, false)
        };
        nodes[0].visited = true;
        this.currentNode = nodes[0];
    }

    private Node findNode(int id){
            for (Node n : nodes){
                if (n.id == id){
                    return n;
                }
            }
            return null;
        }

        private boolean accessibleNode(int targetId) {
            for(int allowedId : currentNode.nextIds){
                if (allowedId == targetId){
                    return true;
                }
            }
            return false;
        }
        private String getNodeStatus(Node n){
            if (n.visited) {
                return CYAN + "Done" + RESET;
            }
            if (accessibleNode(n.id)){
                return CYAN2 + "Available" + RESET;
            }
            return GREY + "Locked" + RESET;
        }

        public void printMap() {
            MenuStory.clearScreen();
            System.out.println("\n=========================== DESERT PATH MAP ===========================");
            System.out.println("Route:");
            System.out.println("(0) START -> (1) CAMP -> [(2) OASIS -> (4) CAMP | (3) CAMP -> (5) OASIS]");
            System.out.println("-> (5) OASIS -> [(6) CAMP | (7) CAMP]");
            System.out.println("-> (6) CAMP -> [(7) CAMP | (8) OASIS]");
            System.out.println("-> (7) CAMP -> (9) CAMP -> (11) FINAL BOSS");
            System.out.println("-> (8) OASIS -> (10) CAMP [detour] -> (11) FINAL BOSS");
            System.out.println("-------------------------------------------------------------------------");
            System.out.println();
            compRate.progressRate();
            for (Node n : nodes) {
                String extraSpace = (n.id < 10) ? "  " : " ";
                System.out.printf("(%d)" + extraSpace + " [%-12s] - %s%n", n.id, n.nodeType, getNodeStatus(n));
            }
            System.out.println("===========================================================");
            System.out.println("Current Node: (" + currentNode.id + ") " + currentNode.nodeType);
        }
        public Node chooseNextNode() {
            if (currentNode.nextIds.length == 0) {
                return null;
            }
            
            MenuStory.clearScreen();
            printMap();
            while (true) { 
                System.out.print("Choose next node ID: ");

                if (!scan.hasNextInt()) {
                    scan.nextLine();
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }

                int choice = scan.nextInt();
                scan.nextLine();

                Node target = findNode(choice);
                if (target == null) {
                    System.out.println("Node ID does not exist.");
                    continue;
                }

                if (target.visited) {
                    System.out.println("This node is already Done.");
                    continue;
                }

                if (!accessibleNode(choice)) {
                    System.out.println("Node (" + target.id + ") is Locked from your current position.");
                    continue;
                }

                target.visited = true;
                MenuStory.clearScreen();
                currentNode = target;
                return currentNode;
            }
        }

    public Node getCurrentNode() {
        return currentNode;
    }

    public boolean isAtFinalBoss() {
        return "FINAL BOSS".equals(currentNode.nodeType);
    }
}
