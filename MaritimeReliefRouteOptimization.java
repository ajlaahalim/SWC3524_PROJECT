import java.util.*;

public class MaritimeReliefRouteOptimization {
    // Distance Matrix (Adjacency Matrix)
    static int[][] distanceMatrix = {
        {0, 15, 25, 35},
        {15, 0, 30, 28},
        {25, 30, 0, 20},
        {35, 28, 20, 0}
    };
    
    // Location names
    static String[] locations = {"Port A", "Port B", "Relief Center C", "Relief Center D"};
    
    // ---- Ajlaa ----
    // Greedy TSP
    public static String greedyTSP(int[][] dist) {
        int n = dist.length;
        boolean[] visited = new boolean[n];
        int[] path = new int[n + 1];
        int totalDistance = 0;
        
        // Start from Port A = index 0
        int current = 0;
        visited[current] = true;
        path[0] = current;
        
        // Visit all other locations
        for (int i = 1; i < n; i++) {
            int next = -1;
            int minDist = Integer.MAX_VALUE;
            
            for (int j = 0; j < n; j++) {
                if (!visited[j] && dist[current][j] < minDist) {
                    minDist = dist[current][j];
                    next = j;
                }
            }
            
            visited[next] = true;
            path[i] = next;
            totalDistance += minDist;
            current = next;
        }
        
        // Return to port A 
        totalDistance += dist[path[n-1]][0];
        path[n] = 0;
        
        // Build result string
        StringBuilder result = new StringBuilder();
        result.append("Greedy TSP Route: ");
        for (int i = 0; i < path.length; i++) {
            if (i > 0) result.append(" -> ");
            result.append(locations[path[i]]);
        }
        
        result.append(" | Total Distance: ").append(totalDistance).append( "nm");
        
        return result.toString();
    }//end of a static method
    // ---- Ajlaa end ----
    
    // ---- Alya Maisarah ----
    // Dynamic Programming TSP 
    public static String dynamicProgrammingTSP(int[][] dist) {
        int n = dist.length;
        int VISITED_ALL = (1 << n) - 1;
        int [][] memo = new int[n][1 << n];
        String[][] paths = new String[n][1 << n];
        
        // Initialize memo table with -1
        for (int[] row : memo)
            Arrays.fill(row, -1);
        
        // Start at Port A (index 0)
        int minCost = dynamicProgrammingTSPHelper(0, 1, dist, memo, VISITED_ALL, paths);
        
        // Build the final route string
        String route = paths[0][1] + locations[0];
        
        return "Dynamic Programming TSP Route: " + route + " | Total Distance: " + minCost +  " nm";
    }//end of a static method

    private static int dynamicProgrammingTSPHelper(int pos, int mask, int[][] dist, int[][] memo, int VISITED_ALL, String[][] paths) {
        int n = dist.length;
        
        // Base case: all ports visited, return to starting point (Port A)
        if (mask == VISITED_ALL)
        {
            paths[pos][mask] = locations[pos] + " -> ";
            return dist[pos][0];
        }
        
        // If this subproblem was already solved, reuse it
        if (memo[pos][mask] != -1)
            return memo[pos][mask];
            
        int ans = Integer.MAX_VALUE;
        String bestPath = "";
        
        // Explore each unvisited port/relief center
        for (int city = 0; city < n; city++)
        {
            if ((mask & (1 << city)) == 0)
            {
                int newMask = mask | (1 << city);
                int newCost = dist[pos][city] + dynamicProgrammingTSPHelper(city, newMask, dist, memo, VISITED_ALL, paths);
                
                // Update if a better (shorter) path is found
                if (newCost < ans)
                {
                    ans = newCost;
                    bestPath = locations[pos] + " -> " + paths[city][newMask];
                }
            }
        }
        
        memo[pos][mask] = ans;
        paths[pos][mask] = bestPath;
        return ans;
    }//end of a static method 
    // ---- Alya Maisarah end ----

    // ---- Qistina ----
    // Backtracking TSP 
    static int minCost = Integer.MAX_VALUE;
    static String bestPath = "";
    
    public static String backtrackingTSP(int[][] dist) {
        int n = dist.length;
        boolean[] visited = new boolean[n];
        visited[0] = true; // start from Port A
        StringBuilder path = new StringBuilder("Port A");
        minCost = Integer.MAX_VALUE;
        bestPath = "";
        
        tspBacktracking(0, dist, visited, n, 1, 0, path);
        
        return "Backtracking TSP Route: " + bestPath + " | Total Distance: " + minCost + " nm";
    }//end of a static method

    private static void tspBacktracking(int pos, int[][] dist, boolean[] visited, int n, int count, int cost, StringBuilder path) {
        if (count == n) {
            cost += dist[pos][0]; // return to start
            path.append(" -> Port A");
            
            if (cost < minCost) {
                minCost = cost;
                bestPath = path.toString();
            }
            
            // backtrack path to previous state
            path.delete(path.length() - " -> Port A".length(), path.length());
            return;
        }
        
        for (int city = 0; city < n; city++) {
            if (!visited[city]) {
                visited[city] = true;
                path.append(" -> ").append(locations[city]);
                
                tspBacktracking(city, dist, visited, n, count + 1, cost + dist[pos][city], path);
                
                // backtrack: remove last added city and mark as unvisited
                path.delete(path.lastIndexOf(" -> "), path.length());
                visited[city] = false;
            }
        }
    }//end of a static method 
    // ---- Qistina end ----
    
    // ---- Zulaikha ----
    // Divide & Conquer TSP 
    public static String divideAndConquerTSP(int[][] dist) {
        int n = dist.length;
        List<Integer> tour = new ArrayList<>();
        boolean[] visited = new boolean[n];
        
        tour.add(0);
        visited[0] = true;
        
        divideAndConquerRecursive(0, visited, dist, tour, n);
        
        tour.add(0);
        
        // Bangun string laluan
        StringBuilder path = new StringBuilder();
        int totalDistance = 0;
        for (int i = 0; i < tour.size(); i++) {
            path.append(locations[tour.get(i)]);
            if (i < tour.size() - 1) {
                path.append(" -> ");
                totalDistance += dist[tour.get(i)][tour.get(i + 1)];
            }
        }
        
        return "Divide & Conquer TSP Route: " + path.toString() + " | Total Distance: " + totalDistance + " nm";
    }//end of a static method

    private static void divideAndConquerRecursive(int current, boolean[] visited, int[][] dist, List<Integer> tour, int n) {
        if (tour.size() == n) return; 
        
        int nearestNeighbor = -1;
        int minDistance = Integer.MAX_VALUE;
        
        for (int next = 0; next < n; next++) {
            if (!visited[next] && dist[current][next] < minDistance) {
                minDistance = dist[current][next];
                nearestNeighbor = next;
            }
        }
        
        if (nearestNeighbor != -1) {
            visited[nearestNeighbor] = true;
            tour.add(nearestNeighbor);
            divideAndConquerRecursive(nearestNeighbor, visited, dist, tour, n);
        }
    }//end of a static method

    private static boolean allVisited(boolean[] visited) {
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }//end of a static method 
    // ---- Zulaikha end ----

    // ---- Izzati ----
    // Insertion Sort 
    public static String insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1;i < n; i++) {
            int key = arr[i];
            int j = i -1;
            
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
        return Arrays.toString(arr);
    }//end of a static method

    // Binary Search
    public static String binarySearch(int[] arr, int target) {
        
        int result = binarySearchRecursive(arr, 0, arr.length - 1, target);
        return String.valueOf(result);
    }//end of a static method 
    
    //Binary Search (Recursive)
    private static int binarySearchRecursive(int[] arr, int low, int high, int key) {
        if (low <= high) {
            int mid = (low + high) / 2;
            
            if (arr[mid] == key)
                return mid;
            else if (arr[mid] < key)
                return binarySearchRecursive(arr, mid + 1, high, key);
            else
                return binarySearchRecursive(arr, low, mid - 1, key);
        }
        else {
            return -1;
        }
    }//end of a static method 
    // ---- Izzati end ----

    // ---- Individual Ajlaa ----
    // Min-Heap (Ajlaa)
    static class MinHeap {
        private PriorityQueue<Integer> heap = new PriorityQueue<>();

        public void insert(int value) {
            heap.offer(value);
        }

        public int extractMin() {
            return heap.isEmpty() ? -1 : heap.poll();
        }

        public boolean isEmpty() {
            return heap.isEmpty();
        }
        
        public int size() {
            return heap.size();
        }
    }//end of a static method
    
    // Max Heap (Ajlaa)
    static class MaxHeap {
        private PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        
        public void insert(int value) {
            heap.offer(value);
        }
        
        public int extractMax() {
            return heap.isEmpty() ? -1 : heap.poll();
        }
        
        public boolean isEmpty() {
            return heap.isEmpty();
        }
        
        public int size() {
            return heap.size();
        }
    }

    // Splay Tree (Ajlaa)
    static class SplayTree {
        static class Node {
            int key;
            Node left, right;
            Node(int key) {
                this.key = key;
            }
        }
        
        private Node root;
        
        public void insert(int key) {
            root = insert(root, key);
        }
        
        private Node insert(Node node, int key) {
            if (node == null) return new Node(key);
            
            if (key < node.key) {
                node.left = insert(node.left, key);
            } else if (key > node.key) {
                node.right = insert(node.right, key);
            }
            return node;
        }
        
        public boolean search(int key) {
            root = splay(root, key);
            return root != null && root.key == key;
        }
        
        private Node splay(Node node, int key) {
            if (node == null || node.key == key) return node;
            
            if (key < node.key) {
                if (node.left == null) return node;
                if (key < node.left.key) {
                    node.left.left = splay(node.left.left, key);
                    node = rotateRight(node);
                } else if (key > node.left.key) {
                    node.left.right = splay(node.left.right, key);
                    if (node.left.right != null)
                        node.left = rotateLeft(node.left);
                }
                return (node.left == null) ? node : rotateRight(node);
            } else {
                if (node.right == null) return node;
                if (key < node.right.key) {
                    node.right.left = splay(node.right.left, key);
                    if (node.right.left != null)
                        node.right = rotateRight(node.right);
                } else if (key > node.right.key) {
                    node.right.right = splay(node.right.right, key);
                    node = rotateLeft(node);
                }
                return (node.right == null) ? node : rotateLeft(node);
            }
        }
        
        private Node rotateRight(Node node) {
            if (node.left == null) return node;
            Node newRoot = node.left;
            node.left = newRoot.right;
            newRoot.right = node;
            return newRoot;
        }
        
        private Node rotateLeft(Node node) {
            if (node.right == null) return node;
            Node newRoot = node.right;
            node.right = newRoot.left;
            newRoot.left = node;
            return newRoot;
        }
    }//end of a static method
    // ---- Individual Ajlaa end ----
    // Driver method
    public static void main(String[] args) {
        System.out.println(greedyTSP(distanceMatrix));
        System.out.println(dynamicProgrammingTSP(distanceMatrix));
        System.out.println(backtrackingTSP(distanceMatrix));
        System.out.println(divideAndConquerTSP(distanceMatrix));

        // Sorting & Searching
        int[] arr = {8, 3, 5, 1, 9, 2};
        insertionSort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
        System.out.println("Binary Search (5 found at index): " + binarySearch(arr, 5));

        // Min-Heap Test for urgent deliveries (Ajlaa)
        MinHeap urgentDeliveries = new MinHeap();
        urgentDeliveries.insert(15);
        urgentDeliveries.insert(35);
        urgentDeliveries.insert(20);
        System.out.println("Min-Heap Extract Min: " + urgentDeliveries.extractMin());
        
        // Max-Heap Test for bulk deliveries (Ajlaa)
        MaxHeap bulkDeliveries = new MaxHeap();
        bulkDeliveries.insert(100);
        bulkDeliveries.insert(50);
        bulkDeliveries.insert(200);
        System.out.println("Max-Heap Extract Max: " + bulkDeliveries.extractMax());

        // Splay Tree Test for inventory management (Ajlaa)
        SplayTree tree = new SplayTree(); 
        tree.insert(101); 
        tree.insert(102); 
        tree.insert(103); 
        System.out.println("Splay Tree Search (101 found): " + tree.search(101));
    }
}