package services.score.stages;

import java.util.Map;

public class ScoreStrategy {

    private final Map<String, Stage> stageStrategyMap;

    private static final String FIRST_STAGE = "firstStage";
    private static final String SECOND_STAGE = "secondStage";
    private static final String TAI_BREAK = "tai-break";

    public ScoreStrategy() {
        stageStrategyMap = Map.of(FIRST_STAGE, new FirstStage(),
                                  SECOND_STAGE, new SecondStage(),
                                  TAI_BREAK, new TaiBreak());
    }

    public Stage getStrategy (String stage) {
        return stageStrategyMap.get(stage);
    }
}
