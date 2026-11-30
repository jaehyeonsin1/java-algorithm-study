package day71;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class AlienDictionary {

    /*
    [그래프/위상 정렬] 외계어 사전의 문자 순서 찾기

    외계 언어로 작성된 단어 배열 words가 해당 언어의 사전 순서대로 주어집니다.
    단어는 소문자 영어 알파벳으로만 이루어져 있지만, 문자들의 정렬 순서는 알 수 없습니다.

    단어들의 정렬 관계를 만족하는 문자 순서 하나를 문자열로 반환하세요.
    가능한 순서가 여러 개라면 그중 아무 순서나 반환할 수 있습니다.

    주어진 단어 순서가 올바른 문자 순서를 만들 수 없다면 빈 문자열을 반환하세요.


    예시 1

    입력:
    words = ["wrt", "wrf", "er", "ett", "rftt"]

    출력:
    "wertf"

    설명:
    인접한 단어를 비교하면 t < f, w < e, r < t, e < r 관계를 얻을 수 있습니다.


    예시 2

    입력:
    words = ["z", "x"]

    출력:
    "zx"


    예시 3

    입력:
    words = ["z", "x", "z"]

    출력:
    ""

    설명:
    z < x와 x < z가 동시에 필요하므로 문자 순서에 순환이 생깁니다.


    예시 4

    입력:
    words = ["abc", "ab"]

    출력:
    ""

    설명:
    앞 단어가 뒤 단어의 접두사이면서 더 길기 때문에 올바른 사전 순서가 아닙니다.


    제한 사항

    1 <= words.length <= 1000
    1 <= words[i].length <= 100
    words[i]는 소문자 영어 알파벳으로만 이루어져 있습니다.
    모든 단어 길이의 합은 10000 이하입니다.
    */

    public static void main(String[] args) {

        String[] words = {"wrt", "wrf", "er", "ett", "rftt"};

        String result = solution(words);

        System.out.println(result); // wertf
    }

    public static String solution(String[] words) {

        List<List<Integer>> graph = new ArrayList<>();
        boolean[][] connected = new boolean[26][26];
        boolean[] exists = new boolean[26];
        int[] indegrees = new int[26];
        int characterCount = 0;

        for (int character = 0; character < 26; character++) {
            graph.add(new ArrayList<>());
        }

        for (String word : words) {
            for (int index = 0; index < word.length(); index++) {
                int character = word.charAt(index) - 'a';

                if (!exists[character]) {
                    exists[character] = true;
                    characterCount++;
                }
            }
        }

        for (int index = 0; index < words.length - 1; index++) {
            String previousWord = words[index];
            String nextWord = words[index + 1];
            int commonLength = Math.min(previousWord.length(), nextWord.length());
            boolean differenceFound = false;

            for (int characterIndex = 0; characterIndex < commonLength; characterIndex++) {
                int previousCharacter = previousWord.charAt(characterIndex) - 'a';
                int nextCharacter = nextWord.charAt(characterIndex) - 'a';

                if (previousCharacter == nextCharacter) {
                    continue;
                }

                if (!connected[previousCharacter][nextCharacter]) {
                    connected[previousCharacter][nextCharacter] = true;
                    graph.get(previousCharacter).add(nextCharacter);
                    indegrees[nextCharacter]++;
                }

                differenceFound = true;
                break;
            }

            if (!differenceFound && previousWord.length() > nextWord.length()) {
                return "";
            }
        }

        Deque<Integer> queue = new ArrayDeque<>();

        for (int character = 0; character < 26; character++) {
            if (exists[character] && indegrees[character] == 0) {
                queue.offer(character);
            }
        }

        StringBuilder order = new StringBuilder();

        while (!queue.isEmpty()) {
            int currentCharacter = queue.poll();
            order.append((char) (currentCharacter + 'a'));

            for (int nextCharacter : graph.get(currentCharacter)) {
                indegrees[nextCharacter]--;

                if (indegrees[nextCharacter] == 0) {
                    queue.offer(nextCharacter);
                }
            }
        }

        return order.length() == characterCount ? order.toString() : "";
    }
}
