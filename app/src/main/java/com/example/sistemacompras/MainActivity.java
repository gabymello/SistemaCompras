package com.example.sistemacompras;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.appcompat.app.AlertDialog;

public class MainActivity extends Activity {

    CheckBox chkarroz, chkleite, chkcarne, chkfeijao;
    Button bttotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chkarroz = findViewById(R.id.chkarroz);
        chkleite = findViewById(R.id.chkleite);
        chkcarne = findViewById(R.id.chkcarne);
        chkfeijao = findViewById(R.id.chkfeijao);
        bttotal = findViewById(R.id.bttotal);

        bttotal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double total = 0;
                if (chkarroz.isChecked()) {
                    total += 2.69;
                }
                if (chkleite.isChecked()) {
                    total += 5.00;
                }
                if (chkcarne.isChecked()) {
                    total += 9.70;
                }
                if (chkfeijao.isChecked()) {
                    total += 2.30;
                }

                AlertDialog.Builder dialogo =
                        new AlertDialog.Builder(MainActivity.this);

                dialogo.setTitle("Aviso");
                dialogo.setMessage("Valor total da compra: R$ " + total);
                dialogo.setNeutralButton("OK", null);
                dialogo.show();
            }
        });
    }
}