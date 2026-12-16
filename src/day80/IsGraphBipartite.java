package day80;

import java.util.ArrayDeque;
import java.util.Queue;

public class IsGraphBipartite {

    /*
    [그래프/BFS] 이분 그래프 판별

    0번부터 n - 1번까지 번호가 붙은 노드로 이루어진 무방향 그래프가
    인접 리스트 graph로 주어집니다.
    graph[node]에는 node와 연결된 모든 이웃 노드가 들어 있습니다.

    모든 노드를 두 그룹으로 나누되, 연결된 두 노드가 항상 서로 다른
    그룹에 속하도록 나눌 수 있으면 true를 반환하세요.
    나눌 수 없다면 false를 반환하세요.


    예시 1

    입력:
    graph = [[1, 2, 3], [0, 2], [0, 1, 3], [0, 2]]

    출력:
    false

    설명:
    0, 1, 2번 노드가 삼각형을 이루므로 두 그룹으로 나눌 수 없습니다.


    예시 2

    입력:
    graph = [[1, 3], [0, 2], [1, 3], [0, 2]]

    출력:
    true

    설명:
    [0, 2]와 [1, 3] 두 그룹으로 나눌 수 있습니다.


    제한 사항

    1 <= graph.length <= 100
    0 <= graph[node].length < graph.length
    0 <= graph[node][i] < graph.length
    graph[node]에는 node 자신이 포함되지 않습니다.
    중복 간선은 없으며 그래프는 연결되지 않을 수도 있습니다.
    */

    public static void main(String[] args) {

        int[][] graph = {
                {1, 3},
                {0, 2},
                {1, 3},
                {0, 2}
        };

        boolean result = solution(graph);

        System.out.println(result); // true
    }

    public static boolean solution(int[][] graph) {

        int[] colors = new int[graph.length];

        for (int startNode = 0; startNode < graph.length; startNode++) {
            if (colors[startNode] != 0) {
                continue;
            }

            if (!colorComponent(startNode, graph, colors)) {
                return false;
            }
        }

        return true;
    }

    private static boolean colorComponent(int startNode, int[][] graph, int[] colors) {

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(startNode);
        colors[startNode] = 1;

        while (!queue.isEmpty()) {
            int currentNode = queue.poll();

            for (int nextNode : graph[currentNode]) {
                if (colors[nextNode] == 0) {
                    colors[nextNode] = -colors[currentNode];
                    queue.offer(nextNode);
                    continue;
                }

                if (colors[nextNode] == colors[currentNode]) {
                    return false;
                }
            }
        }

        return true;
    }
}
