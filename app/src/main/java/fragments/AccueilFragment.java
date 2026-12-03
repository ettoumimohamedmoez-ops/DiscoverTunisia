package fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.discove_tunisia.R;

public class AccueilFragment extends Fragment {

    public AccueilFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_accueil,
                container,
                false
        );

        Button btnExplorer = view.findViewById(R.id.btnExplorer);

        btnExplorer.setOnClickListener(v -> {

            SitesFragment sitesFragment = new SitesFragment();

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.ConteneurFragment, sitesFragment)
                    .commit();

            requireActivity().findViewById(R.id.Toolbar);
            if (requireActivity() instanceof com.example.discove_tunisia.MainActivity) {
                ((com.example.discove_tunisia.MainActivity) requireActivity())
                        .setTitle("Sites Touristiques");
            }
        });

        return view;
    }
}