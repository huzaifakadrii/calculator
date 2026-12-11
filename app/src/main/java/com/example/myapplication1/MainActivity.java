
package com.example.prac3;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText display;
    int firstNumber = -1;
    String op = "";

    int calculate(int firstNumber, int secondNumber, String op) {

        if(op.equals("+")) {
            int res = firstNumber + secondNumber;
            display.setText(Integer.toString(res));
            return res;

        } else if(op.equals("-")) {
            int res = firstNumber - secondNumber;
            display.setText(Integer.toString(res));
            return res;

        } else if(op.equals("*")) {
            int res = firstNumber * secondNumber;
            display.setText(Integer.toString(res));
            return res;

        } else if(op.equals("/")) {
            int res = firstNumber / secondNumber;
            display.setText(Integer.toString(res));
            return res;

        } else {
            return -1;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button equalsButton = findViewById(R.id.equals);
        Button clearButton = findViewById(R.id.clear);

        Button num9Button = findViewById(R.id.nine);
        Button plusButton = findViewById(R.id.plus);

        Button num6Button = findViewById(R.id.six);
        Button num7Button = findViewById(R.id.seven);
        Button num8Button = findViewById(R.id.eight);
        Button minusButton = findViewById(R.id.minus);

        Button num5Button = findViewById(R.id.five);
        Button num4Button = findViewById(R.id.four);
        Button num3Button = findViewById(R.id.three);
        Button divideButton = findViewById(R.id.divide);

        Button num0Button = findViewById(R.id.zero);
        Button num1Button = findViewById(R.id.one);
        Button num2Button = findViewById(R.id.two);
        Button multiplyButton = findViewById(R.id.multiply);

        display = findViewById(R.id.display);

        clearButton.setOnClickListener(e -> {
            display.setText("");
            firstNumber = -1;
            op = "";
        });

        num9Button.setOnClickListener(e -> {
            int secondNumber = 9;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num8Button.setOnClickListener(e -> {
            int secondNumber = 8;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num7Button.setOnClickListener(e -> {
            int secondNumber = 7;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num6Button.setOnClickListener(e -> {
            int secondNumber = 6;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num5Button.setOnClickListener(e -> {
            int secondNumber = 5;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num4Button.setOnClickListener(e -> {
            int secondNumber = 4;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num3Button.setOnClickListener(e -> {
            int secondNumber = 3;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num2Button.setOnClickListener(e -> {
            int secondNumber = 2;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num1Button.setOnClickListener(e -> {
            int secondNumber = 1;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        num0Button.setOnClickListener(e -> {
            int secondNumber = 0;
            if(!op.equals("") && firstNumber != -1) {
                firstNumber = calculate(firstNumber, secondNumber, op);
                op = "";
            } else {
                firstNumber = secondNumber;
                display.setText(Integer.toString(firstNumber));
            }
        });

        plusButton.setOnClickListener(e -> {
            op = "+";
            display.setText(op);
        });

        minusButton.setOnClickListener(e -> {
            op = "-";
            display.setText(op);
        });

        multiplyButton.setOnClickListener(e -> {
            op = "*";
            display.setText(op);
        });

        divideButton.setOnClickListener(e -> {
            op = "/";
            display.setText(op);
        });

        equalsButton.setOnClickListener(e -> {
            Toast.makeText(this, "Equal button clicked",
                    Toast.LENGTH_SHORT).show();
        });

    }
}
