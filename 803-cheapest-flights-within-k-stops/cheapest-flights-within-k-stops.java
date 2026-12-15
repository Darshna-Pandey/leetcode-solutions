
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
       
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] flight : flights) {
            adj.get(flight[0]).add(new int[]{flight[1], flight[2]});
        }

       
        int[] minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);
        minCost[src] = 0;

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{src, 0});

        int stops = 0;

        
        while (!queue.isEmpty() && stops <= k) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();
                int city = curr[0];
                int cost = curr[1];

                for (int[] edge : adj.get(city)) {
                    int nextCity = edge[0];
                    int price = edge[1];

                    if (cost + price < minCost[nextCity]) {
                        minCost[nextCity] = cost + price;
                        queue.offer(new int[]{nextCity, minCost[nextCity]});
                    }
                }
            }
            stops++;
        }

        
        return minCost[dst] == Integer.MAX_VALUE ? -1 : minCost[dst];
    }
}
