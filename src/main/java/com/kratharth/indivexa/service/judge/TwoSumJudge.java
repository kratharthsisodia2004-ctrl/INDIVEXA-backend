
package com.kratharth.indivexa.service.judge;

import org.springframework.stereotype.Component;

@Component
public class TwoSumJudge implements ProblemJudge {

    @Override
    public String getJudgeType() {
        return "TWO_SUM";
    }

    @Override
    public String generateRunnerCode() {
        return generateRunnerCode("JAVA");
    }

    @Override
    public String generateRunnerCode(String language) {

        if (language == null) {
            throw new IllegalArgumentException(
                    "Programming language is required");
        }

        return switch (language.trim().toUpperCase()) {

            case "JAVA" -> """
                    import java.util.*;
                    public class Runner {
                        public static void main(String[] args) {
                            Scanner scanner = new Scanner(System.in);
                            String input = scanner.nextLine();
                            int target = Integer.parseInt(
                                    scanner.nextLine().trim());
                            input = input.replace("[", "")
                                         .replace("]", "").trim();
                            String[] parts = input.split(",");
                            int[] nums = new int[parts.length];
                            for (int i = 0; i < parts.length; i++) {
                                nums[i] = Integer.parseInt(parts[i].trim());
                            }
                            int[] result = new Solution().twoSum(nums, target);
                            System.out.println(Arrays.toString(result));
                        }
                    }
                    """;

            case "PYTHON", "PYTHON3" -> """
                    import json
                    import sys
                    nums = json.loads(sys.stdin.readline())
                    target = int(sys.stdin.readline().strip())
                    result = Solution().twoSum(nums, target)
                    print(json.dumps(result, separators=(",", ":")))
                    """;

            case "JAVASCRIPT", "JS", "NODE" -> """
                    const lines = require("fs").readFileSync(0, "utf8").split(/\r?\n/);
                    const nums = JSON.parse(lines[0]);
                    const target = Number(lines[1]);
                    const result = new Solution().twoSum(nums, target);
                    console.log(JSON.stringify(result));
                    """;

            case "CPP", "C++" -> """
                    int main() {
                        string line;
                        getline(cin, line);
                        int target;
                        cin >> target;
                        for (char& c : line) {
                            if (c == '[' || c == ']' || c == ',') c = ' ';
                        }
                        stringstream ss(line);
                        vector<int> nums;
                        int value;
                        while (ss >> value) nums.push_back(value);
                        Solution solution;
                        vector<int> result = solution.twoSum(nums, target);
                        cout << "[";
                        for (size_t i = 0; i < result.size(); i++) {
                            if (i) cout << ",";
                            cout << result[i];
                        }
                        cout << "]" << endl;
                        return 0;
                    }
                    """;

            default -> throw new IllegalArgumentException(
                    "Unsupported language: " + language);
        };
    }
    @Override
public boolean supportsLanguage(String language) {
    if (language == null) {
        return false;
    }

    return switch (language.trim().toUpperCase(java.util.Locale.ROOT)){
        case "JAVA", "PYTHON", "CPP", "JAVASCRIPT" -> true;
        default -> false;
    };
}
}
