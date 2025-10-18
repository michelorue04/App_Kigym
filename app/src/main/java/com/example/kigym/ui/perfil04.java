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

public class perfil04 extends Fragment implements View.OnClickListener {

    private LinearLayout cardPrincipiante, cardIntermedio, cardAvanzado;
    private List<LinearLayout> cardList;
    private LinearLayout selectedCard = null;

    public perfil04() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_perfil04, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Encontrar las vistas por su ID
        cardPrincipiante = view.findViewById(R.id.cardPrincipiante);
        cardIntermedio = view.findViewById(R.id.cardIntermedio);
        cardAvanzado = view.findViewById(R.id.cardAvanzado);
        MaterialButton buttonContinuar = view.findViewById(R.id.buttonContinuar);
        ImageView buttonBack = view.findViewById(R.id.buttonBack);

        cardList = new ArrayList<>();
        cardList.add(cardPrincipiante);
        cardList.add(cardIntermedio);
        cardList.add(cardAvanzado);

        // Establecer OnClickListener para cada tarjeta
        for (LinearLayout card : cardList) {
            card.setOnClickListener(this);
        }

        buttonContinuar.setOnClickListener(v -> {
            if (selectedCard != null) {
                // Aquí iría la lógica para guardar la selección y navegar a la siguiente pantalla
                Toast.makeText(getContext(), "Nivel de experiencia guardado.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Por favor, selecciona tu experiencia", Toast.LENGTH_SHORT).show();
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
