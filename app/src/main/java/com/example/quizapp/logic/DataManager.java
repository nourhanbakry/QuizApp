package com.example.quizapp.logic;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.quizapp.R;
import com.example.quizapp.data.QuesitionModel;
import com.example.quizapp.data.QuesitionsData;
import com.example.quizapp.ui.ScoreActivity;

import java.util.ArrayList;

public class DataManager {
    QuesitionsData quesitionsDataInstance = QuesitionsData.getInstance();
    ArrayList<QuesitionModel> quesitionList= quesitionsDataInstance.getQuesitionModelArrayList();

    private int currentQuestionIndex = 0;
    private int userScore = 0;
    String correctANSColor = "#0EAD10";
    String wrongANSColor= "#D80E0E";
    String unClickedColor = "#78718A";
    String normalBTNColor = "#6750A4";
    private boolean isLastQ;
    private  int fullMark = quesitionList.size();
    public DataManager(){}

    public int getFullMark() {
        return fullMark;
    }

    public boolean isLastQ() {
        return isLastQ;
    }

    public int getUserScore() {
        return userScore;
    }


    public void next(TextView quesitonText, ImageView quesitionImage, Button yesBTN , Button noBTN, Button nextBTN, Context context){
        if (currentQuestionIndex<quesitionList.size()-1){
            currentQuestionIndex++;
            setNextQuesitons(quesitonText,quesitionImage);
            resetButtons(yesBTN ,noBTN, nextBTN);
            isLastQ=false;

        }
        if (currentQuestionIndex==quesitionList.size()-1){
            nextBTN.setText("Show Score");
            isLastQ = true;

        }
    }

    public void checkAnswer(boolean userAnswer,Button choosenANSBtn , Button otherBTN,Button nextBTN){

       if(isTheRightAnswer(userAnswer)){
          choosenANSBtn.setBackgroundColor(Color.parseColor(correctANSColor));
          otherBTN.setBackgroundColor(Color.parseColor(unClickedColor));

       }else{
           choosenANSBtn.setBackgroundColor(Color.parseColor(wrongANSColor));
           otherBTN.setBackgroundColor(Color.parseColor(unClickedColor));

       }
       choosenANSBtn.setClickable(false);
       otherBTN.setClickable(false);
       nextBTN.setEnabled(true);
  }

   private void resetButtons(Button choosenANSBtn , Button otherBTN,Button nextBTN){
        choosenANSBtn.setBackgroundColor(Color.parseColor(normalBTNColor));
        otherBTN.setBackgroundColor(Color.parseColor(normalBTNColor));
        choosenANSBtn.setClickable(true);
        otherBTN.setClickable(true);
        nextBTN.setEnabled(false);
  }

    private boolean isTheRightAnswer(boolean userAnswer){
       if (userAnswer == getQuesitionAnswer()){
           userScore++;
           return  true;
       } else{
           return  false;
       }
   }
    private boolean getQuesitionAnswer(){return getQuesition().quesitionAnswer();}
    private void setNextQuesitons(TextView quesitonText, ImageView quesitionImage){
        quesitonText.setText(getQuesition().quesitionText());
        quesitionImage.setImageResource(getQuesition().quesitionImage());
     }
    private QuesitionModel getQuesition(){
        return quesitionList.get(currentQuestionIndex);
    }

}
