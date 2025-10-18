package com.example.kigym.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
// import android.widget.TextView; // Ya no se necesita
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import com.example.kigym.R;

public class HomeFragment extends Fragment {

    private HomeViewModel homeViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        View root = inflater.inflate(R.layout.fragment_home, container, false);

        // --- CORRECCIÓN ---
        // Se eliminan las líneas de 'text_home' que daban error.
        // final TextView textView = root.findViewById(R.id.text_home);
        // homeViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // --- LÓGICA PARA BOTÓN 1 (LOGIN) ---
        Button buttonGoToLogin = view.findViewById(R.id.fragment_login);
        buttonGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navega a Login usando la acción
                Navigation.findNavController(v).navigate(R.id.action_navigation_home_to_login);
            }
        });

        // --- LÓGICA AÑADIDA PARA BOTÓN 2 (REGISTRO) ---
        // 1. Encontrar el botón de registro por su ID
        Button buttonGoToRegistro = view.findViewById(R.id.fragment_registro);

        // 2. Configurar el listener para el clic
        buttonGoToRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 3. Navegar a Registro usando la acción
                Navigation.findNavController(v).navigate(R.id.action_navigation_home_to_registro);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}