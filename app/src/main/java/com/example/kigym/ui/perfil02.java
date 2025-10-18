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


public class perfil02 extends Fragment implements View.OnClickListener {

    private LinearLayout cardHipertrofia, cardDefinicion, cardPerderPeso;
    private List<LinearLayout> cardList;
    private LinearLayout selectedCard = null;

    public perfil02() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_perfil02, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Encontrar las vistas por su ID
        cardHipertrofia = view.findViewById(R.id.cardHipertrofia);
        cardDefinicion = view.findViewById(R.id.cardDefinicion);
        cardPerderPeso = view.findViewById(R.id.cardPerderPeso);
        MaterialButton buttonComenzar = view.findViewById(R.id.buttonComenzar);
        ImageView buttonBack = view.findViewById(R.id.buttonBack);

        cardList = new ArrayList<>();
        cardList.add(cardHipertrofia);
        cardList.add(cardDefinicion);
        cardList.add(cardPerderPeso);

        // Establecer OnClickListener para cada tarjeta
        cardHipertrofia.setOnClickListener(this);
        cardDefinicion.setOnClickListener(this);
        cardPerderPeso.setOnClickListener(this);

        buttonComenzar.setOnClickListener(v -> {
            if (selectedCard != null) {
                Toast.makeText(getContext(), "¡Empezando tu plan personalizado!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Por favor, selecciona un objetivo", Toast.LENGTH_SHORT).show();
            }
        });

        buttonBack.setOnClickListener(v -> {
            // Lógica para volver a la pantalla anterior
            Toast.makeText(getContext(), "Volviendo...", Toast.LENGTH_SHORT).show();
            // Esto hace que el fragmento se quite de la pila, volviendo al anterior
            FragmentManager fm = getParentFragmentManager();
            if (fm.getBackStackEntryCount() > 0) {
                fm.popBackStack();
            }
        });
    }

    @Override
    public void onClick(View v) {
        LinearLayout clickedCard = (LinearLayout) v;

        for (LinearLayout card : cardList) {
            card.setSelected(false);
        }

        clickedCard.setSelected(true);
        selectedCard = clickedCard;
    }
}
