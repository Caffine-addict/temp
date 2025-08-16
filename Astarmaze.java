import java.util.*;

public class Astarmaze{

    // Node class represents each cell in the maze
    static class Node implements Comparable<Node> {
        int x, y;              // coordinates
        int gCost, hCost;      // g = distance from start, h = heuristic to goal
        Node parent;           // to trace back the path

        Node(int x, int y, int gCost, int hCost, Node parent) {
            this.x = x;
            this.y = y;
            this.gCost = gCost;
            this.hCost = hCost;
            this.parent = parent;
        }

        // Total cost function: f = g + h
        int fCost() {
            return gCost + hCost;
        }

        // Allows nodes to be sorted by f-cost in the priority queue
        public int compareTo(Node other) {
            return Integer.compare(this.fCost(), other.fCost());
        }
    }

    // Movement directions: down, up, right, left
    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};

    // A* algorithm implementation
    public static List<Node> aStar(int[][] maze) {
        int n = maze.length;
        boolean[][] visited = new boolean[n][n];               // Track visited nodes
        PriorityQueue<Node> openList = new PriorityQueue<>();  // Nodes to explore

        // Start node: top-left corner
        Node start = new Node(0, 0, 0, manhattan(0, 0, n - 1, n - 1), null);
        openList.add(start);

        while (!openList.isEmpty()) {
            Node current = openList.poll(); // Get node with lowest f-cost

            // Goal condition: bottom-right corner
            if (current.x == n - 1 && current.y == n - 1)
                return reconstructPath(current); // Reconstruct the path from goal to start

            visited[current.x][current.y] = true;

            // Explore all four directions
            for (int i = 0; i < 4; i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];

                // Boundary check and wall (1) check
                if (nx >= 0 && ny >= 0 && nx < n && ny < n &&
                        maze[nx][ny] == 0 && !visited[nx][ny]) {

                    int g = current.gCost + 1;                         // Cost so far
                    int h = manhattan(nx, ny, n - 1, n - 1);           // Heuristic to goal
                    openList.add(new Node(nx, ny, g, h, current));     // Add to open list
                }
            }
        }

        return Collections.emptyList(); // If no path found
    }

    // Manhattan distance heuristic
    private static int manhattan(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    // Reconstruct path from goal to start using parent references
    private static List<Node> reconstructPath(Node end) {
        List<Node> path = new ArrayList<>();
        while (end != null) {
            path.add(end);
            end = end.parent;
        }
        Collections.reverse(path); // From start to goal
        return path;
    }

    // Helper method to take custom maze input from user
    private static int[][] inputCustomMaze(Scanner scanner) {
        System.out.print("Enter the size of the maze (e.g., 8 for 8x8): ");
        int size = scanner.nextInt();
        int[][] maze = new int[size][size];

        System.out.println("Enter the maze row by row (0 = path, 1 = wall):");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                maze[i][j] = scanner.nextInt();
            }
        }
        return maze;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] maze;

        // Ask user if they want to use default or custom maze
        System.out.println("Use default maze or enter your own?");
        System.out.print("Type '1' for default, '2' for custom: ");
        int choice = scanner.nextInt();

        if (choice == 2) {
            maze = inputCustomMaze(scanner);
        } else {
            // Default 8x8 maze
            maze = new int[][] {
                {0, 1, 0, 0, 0, 0, 1, 0},
                {0, 1, 0, 1, 1, 0, 1, 0},
                {0, 0, 0, 1, 0, 0, 1, 0},
                {1, 1, 0, 1, 0, 1, 1, 0},
                {0, 1, 0, 0, 0, 1, 0, 0},
                {0, 0, 0, 1, 0, 0, 0, 1},
                {1, 1, 1, 1, 0, 1, 1, 1},
                {0, 0, 0, 0, 0, 0, 0, 0}
            };
        }

        // Run A* on selected maze
        List<Node> path = aStar(maze);

        // Output result
        if (!path.isEmpty()) {
            System.out.println("Path found:");
            for (Node n : path)
                System.out.println("(" + n.x + ", " + n.y + ")");
        } else {
            System.out.println("No path found.");
        }

        scanner.close();
    }
}
