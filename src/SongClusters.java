import java.util.*;

public class SongClusters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 读取整个输入行
        String input = scanner.nextLine().trim();

        // 去除最外层的方括号
        input = input.substring(1, input.length() - 1);

        // 分割行
        String[] rows = input.split("\\],\\[");

        // 创建二维字符数组
        int n = rows.length;
        char[][] grid = new char[n][n];

        for (int i = 0; i < n; i++) {
            // 去除行字符串中的引号和空格
            String row = rows[i].replace("'", "").replace("\"", "").replace(" ", "");
            for (int j = 0; j < n; j++) {
                grid[i][j] = row.charAt(j);
            }
        }

        // 初始化 visited 数组，记录节点是否被访问
        boolean[] visited = new boolean[n];
        int count = 0; // 簇计数器

        // 遍历所有节点
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                // 使用 BFS 遍历所有相连的节点
                Queue<Integer> queue = new LinkedList<>();
                queue.add(i);
                visited[i] = true;

                while (!queue.isEmpty()) {
                    int current = queue.poll();
                    for (int j = 0; j < n; j++) {
                        // 如果当前节点与 j 有关系且 j 未被访问，则加入队列
                        if (grid[current][j] == '1' && !visited[j]) {
                            visited[j] = true;
                            queue.add(j);
                        }
                    }
                }
                count++; // 增加簇计数
            }
        }

        System.out.println(count);
    }
}