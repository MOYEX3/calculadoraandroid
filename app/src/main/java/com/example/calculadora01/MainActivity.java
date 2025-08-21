package com.example.calculadora01;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btn_Suma;
    private Button btn_Resta;
    private Button btn_Multiplicacion;
    private Button btn_Divicion;
    private TextView Resultado;
    private EditText Numero1;
    private  EditText Numero2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Resultado = findViewById(R.id.textViewRespuesta);
        Numero1 = findViewById(R.id.editTextNumero1);
        Numero2 = findViewById(R.id.editTextNumero2);
        btn_Suma = findViewById(R.id.Bt_Suma);
        btn_Suma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!validar()) {
                    return;
                }
              Resultado.setText(  Sumar(Integer.parseInt(Numero1.getText().toString()),Integer.parseInt(Numero2.getText().toString()))+"");
            }
        });
        btn_Resta = findViewById(R.id.Bt_Resta);
        btn_Resta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!validar()) {
                    return;
                }
                Resultado.setText(Restar(Integer.parseInt(Numero1.getText().toString()), Integer.parseInt(Numero2.getText().toString())) + "");
            }
        });
        btn_Multiplicacion = findViewById(R.id.Bt_Multiplicacion);
        btn_Multiplicacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!validar()) {
                    return;
                }
                    Resultado.setText(Multiplicar(Integer.parseInt(Numero1.getText().toString()), Integer.parseInt(Numero2.getText().toString())) + "");
                }

        });
        btn_Divicion = findViewById(R.id.Bt_Divicion);
        btn_Divicion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!validar()) {
                    return;
                }
                Resultado.setText(  Dividir(Integer.parseInt(Numero1.getText().toString()),Integer.parseInt(Numero2.getText().toString()))+"");
            }
        });









        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    public  int Sumar (int a, int b){

        return a+b;

    }
    public  int Restar (int a, int b){

        return a-b;

    }
    public  int Multiplicar (int a, int b){

        return a*b;

    }
    public  int Dividir (int a, int b){
        int respuesta = 0;
        if (b!=0){
            return respuesta = a/b;
        }

        return respuesta;

    }
    private boolean validar(){
        String numero1 = Numero1.getText().toString().trim();
        String numero2 = Numero2.getText().toString().trim();
        if (numero1.isEmpty() || numero2.isEmpty()){
            Resultado.setText("pon algo");
            return false;
        }else {
            return true;
        }
    }

}

