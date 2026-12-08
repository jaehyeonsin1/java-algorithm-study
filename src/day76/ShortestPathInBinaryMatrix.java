package day76;

import java.util.ArrayDeque;
import java.util.Queue;

public class ShortestPathInBinaryMatrix {

    private static final int[][] DIRECTIONS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
    };

    /*
    [그래프/BFS] 가장 짧은 이진 행렬 경로

    0과 1로 이루어진 n x n 크기의 2차원 배열 grid가 주어집니다.

    0은 이동할 수 있는 칸이고, 1은 이동할 수 없는 칸입니다.
    왼쪽 위 칸 (0, 0)에서 시작해 오른쪽 아래 칸 (n - 1, n - 1)까지
    이동하는 가장 짧은 경로의 길이를 반환하세요.

    한 번 이동할 때 상하좌우와 대각선을 포함한 8방향으로 이동할 수 있습니다.
    경로의 길이는 방문한 칸의 개수입니다.
    이동할 수 있는 경로가 없다면 -1을 반환하세요.


    예시 1

    입력:
    grid = [
        [0, 1],
        [1, 0]
    ]

    출력:
    2

    설명:
    왼쪽 위에서 오른쪽 아래로 대각선 이동하면
    2개의 칸을 방문하여 도착할 수 있습니다.


    예시 2

    입력:
    grid = [
        [0, 0, 0],
        [1, 1, 0],
        [1, 1, 0]
    ]

    출력:
    4


    예시 3

    입력:
    grid = [
        [1, 0],
        [0, 0]
    ]

    출력:
    -1

    설명:
    시작 칸이 막혀 있으므로 이동할 수 없습니다.


    제한 사항

    1 <= grid.length <= 100
    grid.length == grid[row].length
    grid[row][column]은 0 또는 1입니다.
    */

    public static void main(String[] args) {

        int[][] grid = {
                {0, 0, 0},
                {1, 1, 0},
                {1, 1, 0}
        };

        int result = solution(grid);

        System.out.println(result); // 4
    }

    public static int solution(int[][] grid) {

        int size = grid.length;

        if (grid[0][0] == 1 || grid[size - 1][size - 1] == 1) {
            return -1;
        }

        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[size][size];

        queue.offer(new int[]{0, 0});
        visited[0][0] = true;

        int pathLength = 1;

        while (!queue.isEmpty()) {
            int currentLevelSize = queue.size();

            for (int count = 0; count < currentLevelSize; count++) {
                int[] current = queue.poll();
                int row = current[0];
                int column = current[1];

                if (row == size - 1 && column == size - 1) {
                    return pathLength;
                }

                addNextPositions(row, column, grid, visited, queue);
            }

            pathLength++;
        }

        return -1;
    }

    private static void addNextPositions(
            int row,
            int column,
            int[][] grid,
            boolean[][] visited,
            Queue<int[]> queue
    ) {

        int size = grid.length;

        for (int[] direction : DIRECTIONS) {
            int nextRow = row + direction[0];
            int nextColumn = column + direction[1];

            if (nextRow < 0 || nextRow >= size
                    || nextColumn < 0 || nextColumn >= size) {
                continue;
            }

            if (grid[nextRow][nextColumn] == 1 || visited[nextRow][nextColumn]) {
                continue;
            }

            visited[nextRow][nextColumn] = true;
            queue.offer(new int[]{nextRow, nextColumn});
        }
    }
}
