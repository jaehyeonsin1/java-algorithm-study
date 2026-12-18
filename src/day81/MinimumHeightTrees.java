package day81;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class MinimumHeightTrees {

    /*
    [그래프/위상 정렬] 최소 높이 트리의 루트 찾기

    0번부터 n - 1번까지 번호가 붙은 n개의 노드와 트리를 이루는
    무방향 간선 edges가 주어집니다.

    어떤 노드를 루트로 정했을 때 트리의 높이는 루트에서 가장 먼
    노드까지의 간선 수입니다.

    트리의 높이를 최소로 만드는 모든 루트 번호를 반환하세요.
    정답의 순서는 상관없습니다.


    예시 1

    입력:
    n = 4
    edges = [[1, 0], [1, 2], [1, 3]]

    출력:
    [1]


    예시 2

    입력:
    n = 6
    edges = [[3, 0], [3, 1], [3, 2], [3, 4], [5, 4]]

    출력:
    [3, 4]


    제한 사항

    1 <= n <= 20,000
    edges.length == n - 1
    edges[i].length == 2
    0 <= edges[i][0], edges[i][1] < n
    주어진 간선은 하나의 트리를 이룹니다.
    */

    public static void main(String[] args) {

        int n = 6;
        int[][] edges = {
                {3, 0},
                {3, 1},
                {3, 2},
                {3, 4},
                {5, 4}
        };

        List<Integer> result = solution(n, edges);

        System.out.println(result); // [3, 4]
    }

    public static List<Integer> solution(int n, int[][] edges) {

        if (n == 1) {
            return Arrays.asList(0);
        }

        List<List<Integer>> graph = new ArrayList<>();
        int[] degree = new int[n];

        for (int node = 0; node < n; node++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int nodeA = edge[0];
            int nodeB = edge[1];

            graph.get(nodeA).add(nodeB);
            graph.get(nodeB).add(nodeA);
            degree[nodeA]++;
            degree[nodeB]++;
        }

        Queue<Integer> leaves = new ArrayDeque<>();

        for (int node = 0; node < n; node++) {
            if (degree[node] == 1) {
                leaves.offer(node);
            }
        }

        int remainingNodeCount = n;

        while (remainingNodeCount > 2) {
            int leafCount = leaves.size();
            remainingNodeCount -= leafCount;

            for (int count = 0; count < leafCount; count++) {
                int leaf = leaves.poll();

                for (int neighbor : graph.get(leaf)) {
                    degree[neighbor]--;

                    if (degree[neighbor] == 1) {
                        leaves.offer(neighbor);
                    }
                }
            }
        }

        return new ArrayList<>(leaves);
    }
}
