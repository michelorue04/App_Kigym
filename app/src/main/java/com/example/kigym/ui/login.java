package com.example.kigym.ui;
 // Asegúrate que el paquete sea el correcto

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.example.kigym.R;
import com.google.android.material.button.MaterialButton;

public class login extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Carga el layout para este fragmento
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Referencias a los botones
        MaterialButton googleBtn = view.findViewById(R.id.buttonGoogle);
        MaterialButton facebookBtn = view.findViewById(R.id.buttonFacebook);
        MaterialButton emailBtn = view.findViewById(R.id.buttonEmail);
        MaterialButton continuarBtn = view.findViewById(R.id.buttonContinuar);

        // Configurar los 'listeners' para los clics

        googleBtn.setOnClickListener(v -> {
            // Aquí iría la lógica para iniciar sesión con Google
            Toast.makeText(getContext(), "Iniciando con Google...", Toast.LENGTH_SHORT).show();
        });

        facebookBtn.setOnClickListener(v -> {
            // Aquí iría la lógica para iniciar sesión con Facebook
            Toast.makeText(getContext(), "Iniciando con Facebook...", Toast.LENGTH_SHORT).show();
        });

        emailBtn.setOnClickListener(v -> {
            // Aquí iría la lógica para iniciar sesión con Email
            Toast.makeText(getContext(), "Iniciando con E-mail...", Toast.LENGTH_SHORT).show();
        });

        continuarBtn.setOnClickListener(v -> {
            // Navega al siguiente fragmento (ej: perfil02)
            // Asegúrate de que la acción 'action_login_to_perfil02' exista en tu navigation.xml
            Navigation.findNavController(v).navigate(R.id.action_login_to_perfil02);
        });
    }
}
