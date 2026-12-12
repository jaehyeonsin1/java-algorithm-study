package day78;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class KeysAndRooms {

    /*
    [그래프/BFS] 열쇠와 방

    0번부터 n - 1번까지 번호가 붙은 방이 있습니다.
    처음에는 0번 방만 열려 있고, 나머지 방은 모두 잠겨 있습니다.

    rooms[i]에는 i번 방에서 얻을 수 있는 다른 방의 열쇠가 들어 있습니다.
    열쇠를 얻으면 해당 번호의 방을 열 수 있습니다.

    0번 방에서 시작해 모든 방을 방문할 수 있으면 true,
    방문할 수 없는 방이 하나라도 있으면 false를 반환하세요.


    예시 1

    입력:
    rooms = [[1], [2], [3], []]

    출력:
    true

    설명:
    0번 방에서 1번 열쇠를 얻고, 차례로 2번과 3번 방까지
    방문할 수 있습니다.


    예시 2

    입력:
    rooms = [[1, 3], [3, 0, 1], [2], [0]]

    출력:
    false

    설명:
    2번 방의 열쇠를 얻을 수 없어 모든 방을 방문할 수 없습니다.


    제한 사항

    1 <= rooms.size() <= 1,000
    0 <= rooms[i].size() <= 1,000
    0 <= rooms[i][j] < rooms.size()
    각 방의 열쇠 번호는 중복되지 않습니다.
    */

    public static void main(String[] args) {

        List<List<Integer>> rooms = Arrays.asList(
                Arrays.asList(1),
                Arrays.asList(2),
                Arrays.asList(3),
                Arrays.asList()
        );

        boolean result = solution(rooms);

        System.out.println(result); // true
    }

    public static boolean solution(List<List<Integer>> rooms) {

        boolean[] visited = new boolean[rooms.size()];
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(0);
        visited[0] = true;

        int visitedRoomCount = 0;

        while (!queue.isEmpty()) {
            int currentRoom = queue.poll();
            visitedRoomCount++;

            for (int key : rooms.get(currentRoom)) {
                if (visited[key]) {
                    continue;
                }

                visited[key] = true;
                queue.offer(key);
            }
        }

        return visitedRoomCount == rooms.size();
    }
}
