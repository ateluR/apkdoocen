package com.onaar.apkadlanauczyciela;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<String> ocenyList;
    private ArrayList<Integer> ocenyWartosci;
    private ArrayAdapter<String> adapter;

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

        ocenyList = new ArrayList<>();
        ocenyWartosci = new ArrayList<>();

        Spinner spinner = findViewById(R.id.spinner);
        ListView listView = findViewById(R.id.listViewID);
        Button button = findViewById(R.id.button);
        TextView tvSrednia = findViewById(R.id.textView7);
        CheckBox checkBox = findViewById(R.id.checkBox);
        RadioButton radioButton1 = findViewById(R.id.radioButton);
        RadioButton radioButton2 = findViewById(R.id.radioButton2);
        RadioButton radioButton3 = findViewById(R.id.radioButton3);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, ocenyList);
        listView.setAdapter(adapter);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
String za = "";
                String wybranaOcenaStr = spinner.getSelectedItem().toString();
                if(radioButton1.isChecked()){
                     za = "Odpowiedź ustną";
                } else if (radioButton2.isChecked()) {
                     za = "Odpowiedź spawdzian";
                } else if (radioButton3.isChecked()) {
                     za = "Odpowiedź aktywność";
                }
                else{
                     za = "";
                }
                ocenyList.add("Ocena: " + wybranaOcenaStr + " Za: " + za);
                adapter.notifyDataSetChanged();


                if (checkBox.isChecked()) {
                        if (radioButton1.isChecked()) {
                            int ocenaInt = Integer.parseInt(wybranaOcenaStr);
                            ocenyWartosci.add(ocenaInt);
                        }
                }


                if (!ocenyWartosci.isEmpty()) {
                    double suma = 0;
                    for (int o : ocenyWartosci) {
                        suma += o;
                    }
                    double srednia = suma / ocenyWartosci.size();
                    tvSrednia.setText(String.format("Średnia z ocen: %.2f", srednia ));
                }
            }
        });
    }
}
