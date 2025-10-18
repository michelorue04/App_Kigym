package com.example.kigym.ui.home;
 // CORRECCIÓN: El paquete debe ser 'ui.registro'

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.example.kigym.R;

// Este nombre DEBE coincidir con el nombre del archivo: RegistroFragment.java
public class registro extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_registro, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // --- 1. ANIMACIÓN DEL CÍRCULO ---
        ImageView loadingCircle = view.findViewById(R.id.loading_circle);
        RotateAnimation rotate = new RotateAnimation(0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        rotate.setDuration(4000);
        rotate.setRepeatCount(Animation.INFINITE);
        rotate.setInterpolator(new LinearInterpolator());
        loadingCircle.startAnimation(rotate);

        // --- 2. REFERENCIAS A LOS ELEMENTOS DEL LAYOUT ---
        EditText userEditText = view.findViewById(R.id.edit_text_user);
        EditText emailEditText = view.findViewById(R.id.edit_text_email);
        EditText passwordEditText = view.findViewById(R.id.edit_text_password);
        Button registerButton = view.findViewById(R.id.button_register);
        Button goBackButton = view.findViewById(R.id.button_go_back);

        // --- 3. LÓGICA DEL BOTÓN DE REGISTRO ---
        registerButton.setOnClickListener(v -> {
            String user = userEditText.getText().toString().trim();
            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString().trim();

            if (user.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(getContext(), "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(getContext(), "¡Cuenta creada exitosamente!", Toast.LENGTH_SHORT).show();

            registerButton.setEnabled(false);
            registerButton.setAlpha(0.5f);
        });

        // --- 4. LÓGICA DEL BOTÓN "REGRESAR" ---
        goBackButton.setOnClickListener(v -> {
            // Regresa a la pantalla anterior (HomeFragment)
            Navigation.findNavController(v).popBackStack();
        });

        // --- 5. LÓGICA DEL OTRO BOTÓN (button_go_to_login) ---
        // Lo busco para evitar que la app crashee si no lo encuentra
        Button goToLoginButton = null;
        try {
            goToLoginButton = view.findViewById(R.id.button_go_to_login);
        } catch (Exception e) {
            // No hacer nada si no existe
        }

        if (goToLoginButton != null) {
            goToLoginButton.setOnClickListener(v -> {
                // Va a la pantalla de login
                Navigation.findNavController(v).navigate(R.id.action_registro_to_login);
            });
        }
    }
}