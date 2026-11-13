
package com.kratharth.indivexa.service.judge;

public interface ProblemJudge {

    String getJudgeType();

    String generateRunnerCode();

    default String generateRunnerCode(String language) {
        return generateRunnerCode();
    }

    default boolean supportsLanguage(String language) {
        return language != null
                && language.equalsIgnoreCase("Java");
    }
}
