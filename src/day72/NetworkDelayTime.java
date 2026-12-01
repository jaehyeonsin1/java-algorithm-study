package day72;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class NetworkDelayTime {

    /*
    [그래프/최단 경로] 네트워크 신호 전달 시간

    1번부터 n번까지 총 n개의 노드로 이루어진 네트워크가 있습니다.

    times[i] = [source, target, time]은 source 노드에서 target 노드로
    신호가 전달되는 데 time만큼의 시간이 걸린다는 뜻입니다.

    k번 노드에서 신호를 보낼 때 모든 노드가 신호를 받는 데 걸리는
    최소 시간을 반환하세요.

    모든 노드에 신호를 전달할 수 없다면 -1을 반환하세요.


    예시 1

    입력:
    times = [[2, 1, 1], [2, 3, 1], [3, 4, 1]]
    n = 4
    k = 2

    출력:
    2

    설명:
    2번 노드에서 1번과 3번 노드까지는 1만큼의 시간이 걸리고,
    3번 노드를 거쳐 4번 노드까지는 2만큼의 시간이 걸립니다.


    예시 2

    입력:
    times = [[1, 2, 1]]
    n = 2
    k = 1

    출력:
    1


    예시 3

    입력:
    times = [[1, 2, 1]]
    n = 2
    k = 2

    출력:
    -1

    설명:
    2번 노드에서 1번 노드로 신호를 전달할 수 없습니다.


    제한 사항

    1 <= k <= n <= 100
    1 <= times.length <= 6000
    times[i].length == 3
    1 <= source, target <= n
    source != target
    0 <= time <= 100
    모든 [source, target] 쌍은 서로 다릅니다.
    */

    public static void main(String[] args) {

        int[][] times = {
                {2, 1, 1},
                {2, 3, 1},
                {3, 4, 1}
        };
        int n = 4;
        int k = 2;

        int result = solution(times, n, k);

        System.out.println(result); // 2
    }

    public static int solution(int[][] times, int n, int k) {

        List<List<int[]>> graph = new ArrayList<>();

        for (int node = 0; node <= n; node++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : times) {
            int source = edge[0];
            int target = edge[1];
            int travelTime = edge[2];

            graph.get(source).add(new int[]{target, travelTime});
        }

        int[] minimumTimes = new int[n + 1];
        Arrays.fill(minimumTimes, Integer.MAX_VALUE);
        minimumTimes[k] = 0;

        PriorityQueue<int[]> priorityQueue =
                new PriorityQueue<>((first, second) -> Integer.compare(first[1], second[1]));
        priorityQueue.offer(new int[]{k, 0});

        while (!priorityQueue.isEmpty()) {
            int[] current = priorityQueue.poll();
            int currentNode = current[0];
            int currentTime = current[1];

            if (currentTime > minimumTimes[currentNode]) {
                continue;
            }

            for (int[] edge : graph.get(currentNode)) {
                int nextNode = edge[0];
                int nextTime = currentTime + edge[1];

                if (nextTime >= minimumTimes[nextNode]) {
                    continue;
                }

                minimumTimes[nextNode] = nextTime;
                priorityQueue.offer(new int[]{nextNode, nextTime});
            }
        }

        int totalTime = 0;

        for (int node = 1; node <= n; node++) {
            if (minimumTimes[node] == Integer.MAX_VALUE) {
                return -1;
            }

            totalTime = Math.max(totalTime, minimumTimes[node]);
        }

        return totalTime;
    }
}
