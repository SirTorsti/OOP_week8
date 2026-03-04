package virta.viivainen.uus;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.math.BigDecimal;

public class MainActivity extends AppCompatActivity {
    private EditText firstNumber;
    private EditText secondNumber;
    private TextView textOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        firstNumber = findViewById(R.id.inputFirstNumber);
        secondNumber = findViewById(R.id.inputSecondNumber);
        textOutput = findViewById(R.id.resultText);
    }

    public void addition(View view) {
        int first = Integer.parseInt(firstNumber.getText().toString());
        int second = Integer.parseInt(secondNumber.getText().toString());

        int result = first + second;

        textOutput.setText(String.valueOf(result));
    }

    public void subtract(View view) {
        int first = Integer.parseInt(firstNumber.getText().toString());
        int second = Integer.parseInt(secondNumber.getText().toString());

        int result = first - second;

        textOutput.setText(String.valueOf(result));
    }

    public void multiplication(View view) {
        int first = Integer.parseInt(firstNumber.getText().toString());
        int second = Integer.parseInt(secondNumber.getText().toString());

        int result = first * second;

        textOutput.setText(String.valueOf(result));
    }

    public void divide(View view) {
        int first = Integer.parseInt(firstNumber.getText().toString());
        int second = Integer.parseInt(secondNumber.getText().toString());

        double result = (float)first / (float)second;

        textOutput.setText(String.valueOf(result));
    }
}