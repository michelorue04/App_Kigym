package com.example.kigym.ui; // Asegúrate que este sea tu paquete

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.kigym.R; // Asegúrate que este sea tu paquete
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;


public class perfil03 extends Fragment implements View.OnClickListener {

    // Lista para guardar todas las vistas seleccionables
    private List<View> optionList;
    private View selectedOption = null;

    public perfil03() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_perfil03, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Encontrar vistas
        ImageView buttonBack = view.findViewById(R.id.buttonBack);
        MaterialButton buttonContinuar = view.findViewById(R.id.buttonContinuar);

        // Inicializar la lista
        optionList = new ArrayList<>();

        // Añadir todas las opciones a la lista y asignarles el listener
        View optionBalanceado = view.findViewById(R.id.optionBalanceado);
        optionList.add(optionBalanceado);
        optionBalanceado.setOnClickListener(this);

        TextView optionPecho = view.findViewById(R.id.optionPecho);
        optionList.add(optionPecho);
        optionPecho.setOnClickListener(this);

        TextView optionEspalda = view.findViewById(R.id.optionEspalda);
        optionList.add(optionEspalda);
        optionEspalda.setOnClickListener(this);

        TextView optionBrazos = view.findViewById(R.id.optionBrazos);
        optionList.add(optionBrazos);
        optionBrazos.setOnClickListener(this);

        TextView optionPiernas = view.findViewById(R.id.optionPiernas);
        optionList.add(optionPiernas);
        optionPiernas.setOnClickListener(this);

        TextView optionAbdomen = view.findViewById(R.id.optionAbdomen);
        optionList.add(optionAbdomen);
        optionAbdomen.setOnClickListener(this);

        TextView optionGluteos = view.findViewById(R.id.optionGluteos);
        optionList.add(optionGluteos);
        optionGluteos.setOnClickListener(this);

        // Preseleccionar "Balanceado" como en la imagen
        optionBalanceado.setSelected(true);
        selectedOption = optionBalanceado;


        // Listener para el botón de continuar
        buttonContinuar.setOnClickListener(v -> {
            if (selectedOption != null) {
                Toast.makeText(getContext(), "Selección guardada. ¡Continuando!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Por favor, selecciona un enfoque", Toast.LENGTH_SHORT).show();
            }
        });

        // Listener para el botón de volver
        buttonBack.setOnClickListener(v -> {
            FragmentManager fm = getParentFragmentManager();
            if (fm.getBackStackEntryCount() > 0) {
                fm.popBackStack();
            }
        });
    }

    @Override
    public void onClick(View v) {
        // Deseleccionar todas las opciones
        for (View option : optionList) {
            option.setSelected(false);
        }

        // Seleccionar la opción clickeada
        v.setSelected(true);
        selectedOption = v;
    }
}
