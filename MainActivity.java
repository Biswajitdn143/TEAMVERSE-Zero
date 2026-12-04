package com.teamverse.game;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;
import java.util.Random;

public class MainActivity extends Activity {
    int score = 0, questionIndex = 0;
    TextView scoreView, questionView, feedbackView;
    EditText teamInput;
    String[][] questions = {
        {"Which planet is known as the Red Planet?", "Earth", "Mars", "Venus", "Jupiter", "Mars"},
        {"How many sides does a hexagon have?", "5", "6", "7", "8", "6"},
        {"Which animal is the largest mammal?", "Elephant", "Blue whale", "Giraffe", "Shark", "Blue whale"},
        {"What is the opposite of 'ancient'?", "Old", "Historic", "Modern", "Past", "Modern"},
        {"Which gas do plants absorb?", "Oxygen", "Nitrogen", "Carbon dioxide", "Helium", "Carbon dioxide"}
    };
    int[] order = {0,1,2,3,4};

    public void onCreate(Bundle b) {
        super.onCreate(b);
        showHome();
    }

    TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(Color.WHITE);
        t.setGravity(Gravity.CENTER); t.setPadding(12,12,12,12);
        return t;
    }

    LinearLayout page() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setGravity(Gravity.CENTER);
        l.setPadding(24,24,24,24);
        l.setBackgroundColor(Color.rgb(22, 27, 58));
        return l;
    }

    void showHome() {
        LinearLayout l = page();
        TextView title = text("TEAMVERSE", 34); title.setTypeface(null, Typeface.BOLD);
        l.addView(title);
        l.addView(text("MYSTERY • ADVENTURE • TEAM CHALLENGE", 14));
        teamInput = new EditText(this);
        teamInput.setSingleLine(true);
        teamInput.setHint("Enter your team name");
        teamInput.setTextColor(Color.WHITE); teamInput.setHintTextColor(Color.LTGRAY);
        teamInput.setInputType(InputType.TYPE_CLASS_TEXT);
        l.addView(teamInput, new LinearLayout.LayoutParams(-1, -2));
        Button start = new Button(this); start.setText("START CHALLENGE");
        l.addView(start);
        l.addView(text("Play a quick quiz adventure and collect points!", 16));
        start.setOnClickListener(v -> { score = 0; questionIndex = 0; showQuestion(); });
        setContentView(l);
    }

    void showQuestion() {
        if (questionIndex >= questions.length) { showResult(); return; }
        String[] q = questions[questionIndex];
        LinearLayout l = page();
        String team = teamInput.getText().toString().trim();
        if (team.isEmpty()) team = "Team Explorer";
        l.addView(text(team + "  |  Challenge " + (questionIndex+1) + "/" + questions.length, 18));
        scoreView = text("SCORE: " + score, 20);
        l.addView(scoreView);
        questionView = text(q[0], 23); questionView.setTypeface(null, Typeface.BOLD);
        l.addView(questionView);
        feedbackView = text("", 16); l.addView(feedbackView);
        for (int i=1; i<=4; i++) {
            final String answer = q[i];
            Button btn = new Button(this); btn.setText(answer);
            l.addView(btn, new LinearLayout.LayoutParams(-1, -2));
            btn.setOnClickListener(v -> {
                if (answer.equals(q[5])) { score += 10; feedbackView.setText("Correct! +10 points"); }
                else { feedbackView.setText("Good try! Correct answer: " + q[5]); }
                for (int j=0; j<l.getChildCount(); j++)
                    if (l.getChildAt(j) instanceof Button) l.getChildAt(j).setEnabled(false);
                Button next = new Button(this); next.setText("NEXT");
                l.addView(next); next.setOnClickListener(w -> { questionIndex++; showQuestion(); });
            });
        }
        setContentView(l);
    }

    void showResult() {
        LinearLayout l = page();
        l.addView(text("CHALLENGE COMPLETE!", 30));
        l.addView(text("Your team score: " + score + " / 50", 24));
        l.addView(text(score >= 40 ? "Amazing teamwork!" : "Great effort, explorers!", 18));
        Button again = new Button(this); again.setText("PLAY AGAIN");
        l.addView(again); again.setOnClickListener(v -> showHome());
        setContentView(l);
    }
}
