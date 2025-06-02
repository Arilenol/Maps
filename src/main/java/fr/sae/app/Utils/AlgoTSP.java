    
    public class AlgoTSP{
    
    private static int N;
    private static double[][] distances;
    private static double[][] dp;
    // Méthode TSP avec masquage binaire (programmation dynamique)

    private static double tsp(int mask, int pos) {
        if (mask == (1 << N) - 1) {
            return distances[pos][0];
        }
        if (dp[mask][pos] != -1) {
            return dp[mask][pos];
        }

        double ans = Double.MAX_VALUE;

        for (int city = 0; city < N; city++) {
            if ((mask & (1 << city)) == 0) {
                double newAns = distances[pos][city] + tsp(mask | (1 << city), city);
                ans = Math.min(ans, newAns);
            }
        }

        return dp[mask][pos] = ans;
    }

    private static void calculerDistances(ArrayList<Lieux> lieux) {
        N = lieux.size();
        distances = new double[N][N];
        dp = new double[1 << N][N];

        for (double[] row : dp) {
            Arrays.fill(row, -1);
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                distances[i][j] = lieux.get(i).distance_entre_deux_points(lieux.get(j));
            }
        }
    }
    }