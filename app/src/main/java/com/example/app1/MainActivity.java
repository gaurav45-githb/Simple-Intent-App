package com.example.app1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {
    Button btn;
    EditText user, pass;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        btn = findViewById(R.id.btnLogin);
        user = findViewById(R.id.etUsername);
         pass = findViewById(R.id.etPassword);

        btn.setOnClickListener(v ->{
            if(user.getText().toString().equals("Sai") && pass.getText().toString().equals("Sai")){
                Toast.makeText(MainActivity.this,
                        "Hello Wanda ",
                        Toast.LENGTH_SHORT).show();

            }
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            startActivity(intent);



        });

            /*Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;*/

    }
}