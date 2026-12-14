package day79;

import java.util.ArrayList;
import java.util.List;

public class AllPathsFromSourceToTarget {

    /*
    [그래프/DFS] 출발점에서 도착점까지 모든 경로 찾기

    0번부터 n - 1번까지 번호가 붙은 노드로 이루어진 방향성 비순환 그래프가
    인접 리스트 graph로 주어집니다.
    graph[node]에는 node에서 이동할 수 있는 다음 노드들이 들어 있습니다.

    0번 노드에서 n - 1번 노드까지 이동할 수 있는 모든 경로를 반환하세요.


    예시 1

    입력:
    graph = [[1, 2], [3], [3], []]

    출력:
    [[0, 1, 3], [0, 2, 3]]


    예시 2

    입력:
    graph = [[4, 3, 1], [3, 2, 4], [3], [4], []]

    출력:
    [[0, 4], [0, 3, 4], [0, 1, 3, 4],
     [0, 1, 2, 3, 4], [0, 1, 4]]


    제한 사항

    2 <= graph.length <= 15
    0 <= graph[node].length < graph.length
    0 <= graph[node][i] < graph.length
    graph[node]의 다음 노드는 서로 다릅니다.
    그래프에는 자기 자신으로 향하는 간선과 순환이 없습니다.
    */

    public static void main(String[] args) {

        int[][] graph = {
                {1, 2},
                {3},
                {3},
                {}
        };

        List<List<Integer>> result = solution(graph);

        System.out.println(result); // [[0, 1, 3], [0, 2, 3]]
    }

    public static List<List<Integer>> solution(int[][] graph) {

        List<List<Integer>> allPaths = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();

        currentPath.add(0);
        findPaths(0, graph, currentPath, allPaths);

        return allPaths;
    }

    private static void findPaths(
            int currentNode,
            int[][] graph,
            List<Integer> currentPath,
            List<List<Integer>> allPaths
    ) {

        int targetNode = graph.length - 1;

        if (currentNode == targetNode) {
            allPaths.add(new ArrayList<>(currentPath));
            return;
        }

        for (int nextNode : graph[currentNode]) {
            currentPath.add(nextNode);
            findPaths(nextNode, graph, currentPath, allPaths);
            currentPath.remove(currentPath.size() - 1);
        }
    }
}
