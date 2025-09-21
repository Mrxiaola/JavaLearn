import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line1 = scanner.nextLine();
        String line2 = scanner.nextLine();

        int[] A = parseArray(line1);
        int[] B = parseArray(line2);

        int n = A.length;
        int m = B.length;

        // 计算最长公共子序列（LCS）的长度
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (A[i - 1] == B[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        int lcsLength = dp[n][m];
        int result = n - lcsLength;
        System.out.println(result);
    }

    private static int[] parseArray(String s) {
        s = s.trim();
        if (s.equals("[]")) {
            return new int[0];
        }
        // 去除括号并分割逗号
        String[] parts = s.substring(1, s.length() - 1).split(",");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i].trim());
        }
        return arr;
    }
}











/*import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                break;
            }
            String[] parts = line.split(" ");
            int M = Integer.parseInt(parts[0]);
            int N = Integer.parseInt(parts[1]);
            List<String[]> rules = new ArrayList<>();
            for (int i = 0; i < M; i++) {
                String ruleLine = scanner.nextLine().trim();
                String[] ruleParts = ruleLine.split(" ");
                rules.add(new String[]{ruleParts[0], ruleParts[1]});
            }
            List<String> alarms = new ArrayList<>();
            for (int i = 0; i < N; i++) {
                alarms.add(scanner.nextLine().trim());
            }
            processGroup(M, N, rules, alarms);
        }
    }

    private static void processGroup(int M, int N, List<String[]> rules, List<String> alarms) {
        Set<String> allNodes = new HashSet<>();
        for (String[] rule : rules) {
            allNodes.add(rule[0]);
            allNodes.add(rule[1]);
        }
        Map<String, List<String>> graph = new HashMap<>();
        for (String node : allNodes) {
            graph.put(node, new ArrayList<>());
        }
        for (String[] rule : rules) {
            String A = rule[0];
            String B = rule[1];
            graph.get(A).add(B);
        }
        if (hasCycle(graph, allNodes)) {
            System.out.println("CYCLE DETECTED");
        } else {
            Map<String, List<String>> suppressionMap = new HashMap<>();
            for (String[] rule : rules) {
                String A = rule[0];
                String B = rule[1];
                if (!suppressionMap.containsKey(B)) {
                    suppressionMap.put(B, new ArrayList<>());
                }
                suppressionMap.get(B).add(A);
            }
            Set<String> alarmSet = new HashSet<>(alarms);
            List<String> result = new ArrayList<>();
            for (String alarm : alarms) {
                if (suppressionMap.containsKey(alarm)) {
                    List<String> suppressors = suppressionMap.get(alarm);
                    boolean suppressed = false;
                    for (String suppressor : suppressors) {
                        if (alarmSet.contains(suppressor)) {
                            suppressed = true;
                            break;
                        }
                    }
                    if (!suppressed) {
                        result.add(alarm);
                    }
                } else {
                    result.add(alarm);
                }
            }
            Collections.sort(result);
            for (String s : result) {
                System.out.println(s);
            }
        }
    }

    private static boolean hasCycle(Map<String, List<String>> graph, Set<String> allNodes) {
        Map<String, Integer> visited = new HashMap<>();
        for (String node : allNodes) {
            visited.put(node, 0);
        }
        for (String node : allNodes) {
            if (visited.get(node) == 0) {
                if (dfs(node, graph, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean dfs(String node, Map<String, List<String>> graph, Map<String, Integer> visited) {
        visited.put(node, 1);
        for (String neighbor : graph.get(node)) {
            if (visited.get(neighbor) == 1) {
                return true;
            } else if (visited.get(neighbor) == 0) {
                if (dfs(neighbor, graph, visited)) {
                    return true;
                }
            }
        }
        visited.put(node, 2);
        return false;
    }
}*/