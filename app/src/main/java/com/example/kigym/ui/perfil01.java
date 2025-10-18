package com.example.kigym.ui; // Asegúrate que este sea tu paquete

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.kigym.R; // Asegúrate que este sea tu paquete
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;


public class perfil01 extends Fragment implements View.OnClickListener {

    private LinearLayout cardHipertrofia, cardDefinicion, cardPerderPeso;
    private List<LinearLayout> cardList;
    private LinearLayout selectedard = null;

    public perfil01() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_perfil01, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Encontrar las vistas por su ID
        cardHipertrofia = view.findViewById(R.id.cardHipertrofia);
        cardDefinicion = view.findViewById(R.id.cardDefinicion);
        cardPerderPeso = view.findViewById(R.id.cardPerderPeso);
        MaterialButton buttonComenzar = view.findViewById(R.id.buttonComenzar);
        MaterialButton buttonTengoCuenta = view.findViewById(R.id.buttonTengoCuenta);

        // Añadir las tarjetas a una lista para manejarlas fácilmente
        cardList = new ArrayList<>();
        cardList.add(cardHipertrofia);
        cardList.add(cardDefinicion);
        cardList.add(cardPerderPeso);

        // Establecer OnClickListener para cada tarjeta
        cardHipertrofia.setOnClickListener(this);
        cardDefinicion.setOnClickListener(this);
        cardPerderPeso.setOnClickListener(this);

        buttonComenzar.setOnClickListener(v -> {
            if (selectedard != null) {
                // Lógica para el botón comenzar
                Toast.makeText(getContext(), "Objetivo seleccionado. ¡A comenzar!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Por favor, selecciona un objetivo", Toast.LENGTH_SHORT).show();
            }
        });

        buttonTengoCuenta.setOnClickListener(v -> {
            // Lógica para ir a la pantalla de login
            Toast.makeText(getContext(), "Navegando a la pantalla de login...", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onClick(View v) {
        // Castear la vista a LinearLayout
        LinearLayout clickedCard = (LinearLayout) v;

        // Deseleccionar todas las tarjetas
        for (LinearLayout card : cardList) {
            card.setSelected(false);
        }

        // Seleccionar solo la tarjeta que fue clickeada
        clickedCard.setSelected(true);
        selectedard = clickedCard; // Guardar la referencia a la tarjeta seleccionada
    }
}
