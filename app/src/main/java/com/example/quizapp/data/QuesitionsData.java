package com.example.quizapp.data;

import com.example.quizapp.R;

import java.util.ArrayList;

public class QuesitionsData {
    private  ArrayList<QuesitionModel> quesitionModelArrayList;
    private static QuesitionsData instance;
    private QuesitionsData(){
            quesitionModelArrayList = new ArrayList<>();
            quesitionModelArrayList.add(new QuesitionModel("Is this cat?",R.drawable.cat,true));
            quesitionModelArrayList.add(new QuesitionModel("Is this rabbit?",R.drawable.rabbit,true));
            quesitionModelArrayList.add(new QuesitionModel("Is this elephant?",R.drawable.dog,false));
            quesitionModelArrayList.add(new QuesitionModel("Is this lion?",R.drawable.lion,true));
            quesitionModelArrayList.add(new QuesitionModel("Is this dog?",R.drawable.elephant,false));

    }
    public static QuesitionsData getInstance(){
        if (instance ==null){
            instance = new QuesitionsData();
        }
        return instance;
    }
    public  ArrayList<QuesitionModel> getQuesitionModelArrayList() {
        return quesitionModelArrayList;
    }
}
