
package com.codereview.aicodereview.service;

import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class StaticAnalysisService {

    public String analyzeCode(String sourceCode) {

        if (sourceCode == null || sourceCode.isBlank()) {
            return "No source code provided.";
        }

        StringBuilder result = new StringBuilder();

        int high = 0;
        int medium = 0;
        int low = 0;

        result.append("STATIC CODE ANALYSIS REPORT\n");
        result.append("===========================\n");

        result.append("\n1. SECURITY CHECKS\n");
        result.append("==================\n");

        if (Pattern.compile(
                "(?i)(password|secret|api[_-]?key)\\s*=\\s*\"[^\"]+\"")
                .matcher(sourceCode).find()) {

            result.append("\n[HIGH] Possible hardcoded credentials detected.\n");
            high++;
        }

        result.append("\n2. CODE QUALITY CHECKS\n");
        result.append("======================\n");

        if (Pattern.compile("\\bcatch\\s*\\([^)]*\\)\\s*\\{\\s*\\}")
                .matcher(sourceCode).find()) {

            result.append("\n[MEDIUM] Empty catch block detected.\n");
            medium++;
        }

        if (sourceCode.contains("System.out.println")) {
            result.append("\n[LOW] Consider using a logging framework.\n");
            low++;
        }

        if (sourceCode.contains("TODO")) {
            result.append("\n[LOW] TODO comment found. Complete the pending task.\n");
            low++;
        }

        result.append("\n3. JAVA BEST PRACTICES\n");
        result.append("======================\n");

        if (Pattern.compile(
                "\\w+\\s*==\\s*\"[^\"]*\"|\"[^\"]*\"\\s*==\\s*\\w+")
                .matcher(sourceCode).find()) {

            result.append("\n[MEDIUM] String comparison using == detected. "
                    + "Use .equals().\n");
            medium++;
        }

        result.append("\n4. ANALYSIS SUMMARY\n");
        result.append("===================\n");

        result.append("HIGH severity issues: ").append(high).append("\n");
        result.append("MEDIUM severity issues: ").append(medium).append("\n");
        result.append("LOW severity issues: ").append(low).append("\n");

        result.append("\nTotal findings: ")
                .append(high + medium + low);

        result.append("\n\nStatic analysis completed.");

        return result.toString();
    }
}
