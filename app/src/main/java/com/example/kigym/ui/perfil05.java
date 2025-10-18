package com.example.kigym.ui; // Asegúrate que este sea tu paquete

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.kigym.R; // Asegúrate que este sea tu paquete
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class perfil05 extends Fragment implements View.OnClickListener {

    private LinearLayout cardGimnasioBasico, cardGimnasioAvanzado;
    private List<LinearLayout> cardList;
    private LinearLayout selectedCard = null;

    public perfil05() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_perfil05, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Encontrar las vistas por su ID
        cardGimnasioBasico = view.findViewById(R.id.cardGimnasioBasico);
        cardGimnasioAvanzado = view.findViewById(R.id.cardGimnasioAvanzado);
        MaterialButton buttonContinuar = view.findViewById(R.id.buttonContinuar);
        ImageView buttonBack = view.findViewById(R.id.buttonBack);

        cardList = new ArrayList<>();
        cardList.add(cardGimnasioBasico);
        cardList.add(cardGimnasioAvanzado);

        // Establecer OnClickListener para cada tarjeta
        for (LinearLayout card : cardList) {
            card.setOnClickListener(this);
        }

        // Pre-seleccionar la primera opción como en la imagen
        cardGimnasioBasico.setSelected(true);
        selectedCard = cardGimnasioBasico;


        buttonContinuar.setOnClickListener(v -> {
            if (selectedCard != null) {
                // Aquí iría la lógica para finalizar el perfil y navegar a la pantalla principal
                Toast.makeText(getContext(), "¡Perfil completado!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Por favor, selecciona dónde entrenas", Toast.LENGTH_SHORT).show();
            }
        });

        buttonBack.setOnClickListener(v -> {
            // Lógica para volver a la pantalla anterior
            FragmentManager fm = getParentFragmentManager();
            if (fm.getBackStackEntryCount() > 0) {
                fm.popBackStack();
            }
        });
    }

    @Override
    public void onClick(View v) {
        LinearLayout clickedCard = (LinearLayout) v;

        // Deseleccionar todas las tarjetas
        for (LinearLayout card : cardList) {
            card.setSelected(false);
        }

        // Seleccionar solo la tarjeta que fue clickeada
        clickedCard.setSelected(true);
        selectedCard = clickedCard;
    }
}
