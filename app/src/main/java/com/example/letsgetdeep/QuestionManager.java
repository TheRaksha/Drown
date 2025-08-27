package com.example.letsgetdeep; // Ersetze dies mit deinem Paketnamen

import android.content.Context;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class QuestionManager {

    private final Context context;
    private List<String> availableLevel1Questions;
    private List<String> availableLevel2Questions;
    private List<String> availableLevel3Questions;
    private List<String> availableLevel4Questions;
    private List<String> availableRandomModeQuestions;

    public QuestionManager(Context context) {
        this.context = context;
        resetAvailableQuestions();
    }

    private List<String> getQuestionsFromResources(int resourceId) {
        return new ArrayList<>(Arrays.asList(context.getResources().getStringArray(resourceId)));
    }

    public String getRandomQuestion(int levelNumber) {
        List<String> targetList;
        int resourceId;

        switch (levelNumber) {
            case 1:
                targetList = availableLevel1Questions;
                resourceId = R.array.level_1_questions;
                break;
            case 2:
                targetList = availableLevel2Questions;
                resourceId = R.array.level_2_questions;
                break;
            case 3:
                targetList = availableLevel3Questions;
                resourceId = R.array.level_3_questions;
                break;
            case 4:
                targetList = availableLevel4Questions;
                resourceId = R.array.level_4_questions;
                break;
            case 5:
            default:
                targetList = availableRandomModeQuestions;
                resourceId = -1; // Random mode has its own master list
                break;
        }

        if (targetList.isEmpty()) {
            if (resourceId != -1) {
                targetList.addAll(getQuestionsFromResources(resourceId));
            } else { // Special case for random mode
                targetList.addAll(buildRandomModeMasterList());
            }
            if(targetList.isEmpty()){
                return context.getString(R.string.no_questions_available);
            }
        }

        Collections.shuffle(targetList);
        String question = targetList.get(0);
        targetList.remove(0);

        return question;
    }

    private List<String> buildRandomModeMasterList() {
        List<String> masterList = new ArrayList<>();
        masterList.addAll(getQuestionsFromResources(R.array.level_1_questions));
        masterList.addAll(getQuestionsFromResources(R.array.level_2_questions));
        masterList.addAll(getQuestionsFromResources(R.array.level_3_questions));
        masterList.addAll(getQuestionsFromResources(R.array.level_4_questions));
        return masterList;
    }

    public void resetAvailableQuestions() {
        availableLevel1Questions = new ArrayList<>();
        availableLevel2Questions = new ArrayList<>();
        availableLevel3Questions = new ArrayList<>();
        availableLevel4Questions = new ArrayList<>();
        availableRandomModeQuestions = new ArrayList<>();
    }
}
