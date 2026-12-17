package edu.estudiantat.upc.EETACEscape;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class QuestionActivity extends AppCompatActivity {
    private EditText editDate;
    private EditText editTitle;
    private EditText editMessage;
    private EditText editSender;
    private TextView textStatus;
    private ApiService api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        editDate = findViewById(R.id.editDate);
        editTitle = findViewById(R.id.editTitle);
        editMessage = findViewById(R.id.editMessage);
        editSender = findViewById(R.id.editSender);
        textStatus = findViewById(R.id.textStatus);
        api = RetrofitClient.getApiService();

        findViewById(R.id.buttonSend).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendQuestion();
            }
        });

        findViewById(R.id.buttonBack).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void sendQuestion() {
        String date = editDate.getText().toString();
        String title = editTitle.getText().toString();
        String message = editMessage.getText().toString();
        String sender = editSender.getText().toString();

        Question question = new Question(date, title, message, sender);
        textStatus.setText("Enviant...");

        api.sendQuestion(question).enqueue(new Callback<Question>() {
            @Override
            public void onResponse(Call<Question> call, Response<Question> response) {
                if (response.isSuccessful()) {
                    textStatus.setText("Consulta enviada correctament (HTTP " + response.code() + ")");
                    Toast.makeText(QuestionActivity.this, "Consulta enviada", Toast.LENGTH_SHORT).show();
                } else {
                    textStatus.setText("Error en enviar la consulta (HTTP " + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<Question> call, Throwable t) {
                textStatus.setText("Error de connexió: " + t.getMessage());
            }
        });
    }
}
