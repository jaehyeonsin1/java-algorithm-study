package day77;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class OpenLock {

    /*
    [그래프/BFS] 자물쇠 열기

    네 개의 원형 다이얼로 이루어진 자물쇠가 있습니다.
    각 다이얼에는 0부터 9까지 숫자가 있고, 한 번 돌릴 때 현재 숫자의
    앞이나 뒤 숫자로 이동합니다. 9의 다음은 0이고, 0의 이전은 9입니다.

    자물쇠의 초기 상태는 "0000"입니다.
    deadends에는 도달하면 더 이상 다이얼을 돌릴 수 없는 금지 조합들이,
    target에는 열어야 하는 목표 조합이 주어집니다.

    금지 조합을 피해서 target에 도달하기 위한 최소 회전 횟수를 반환하세요.
    자물쇠를 열 수 없다면 -1을 반환하세요.


    예시 1

    입력:
    deadends = ["0201", "0101", "0102", "1212", "2002"]
    target = "0202"

    출력:
    6

    설명:
    "0000" -> "1000" -> "1100" -> "1200" ->
    "1201" -> "1202" -> "0202" 순서로 열 수 있습니다.


    예시 2

    입력:
    deadends = ["8888"]
    target = "0009"

    출력:
    1


    예시 3

    입력:
    deadends = ["0000"]
    target = "8888"

    출력:
    -1

    설명:
    초기 상태가 금지 조합이므로 다이얼을 돌릴 수 없습니다.


    제한 사항

    1 <= deadends.length <= 500
    deadends[i].length() == 4
    target.length() == 4
    deadends[i]와 target은 숫자로만 이루어져 있습니다.
    deadends의 모든 조합은 서로 다릅니다.
    */

    public static void main(String[] args) {

        String[] deadends = {"0201", "0101", "0102", "1212", "2002"};
        String target = "0202";

        int result = solution(deadends, target);

        System.out.println(result); // 6
    }

    public static int solution(String[] deadends, String target) {

        String start = "0000";
        Set<String> blocked = new HashSet<>(Arrays.asList(deadends));

        if (blocked.contains(start)) {
            return -1;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        queue.offer(start);
        visited.add(start);

        int turnCount = 0;

        while (!queue.isEmpty()) {
            int currentLevelSize = queue.size();

            for (int count = 0; count < currentLevelSize; count++) {
                String current = queue.poll();

                if (current.equals(target)) {
                    return turnCount;
                }

                addNextStates(current, blocked, visited, queue);
            }

            turnCount++;
        }

        return -1;
    }

    private static void addNextStates(
            String current,
            Set<String> blocked,
            Set<String> visited,
            Queue<String> queue
    ) {

        char[] digits = current.toCharArray();

        for (int index = 0; index < digits.length; index++) {
            char originalDigit = digits[index];

            digits[index] = originalDigit == '9' ? '0' : (char) (originalDigit + 1);
            addIfAvailable(new String(digits), blocked, visited, queue);

            digits[index] = originalDigit == '0' ? '9' : (char) (originalDigit - 1);
            addIfAvailable(new String(digits), blocked, visited, queue);

            digits[index] = originalDigit;
        }
    }

    private static void addIfAvailable(
            String next,
            Set<String> blocked,
            Set<String> visited,
            Queue<String> queue
    ) {

        if (!blocked.contains(next) && visited.add(next)) {
            queue.offer(next);
        }
    }
}
