package zeev.fraiman.vectorsadditionsubtraction;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class StartFragment extends Fragment {

    private CountDownTimer timer;
    private TextView tvTimer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_start, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvTimer = view.findViewById(R.id.tvTimer);
        view.findViewById(R.id.btnStart).setOnClickListener(v -> navigateToDrawing());

        timer = new CountDownTimer(7000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                tvTimer.setText(getString(R.string.timer_auto_starting, millisUntilFinished / 1000));
            }

            @Override
            public void onFinish() {
                navigateToDrawing();
            }
        }.start();
    }

    private void navigateToDrawing() {
        if (timer != null) timer.cancel();
        if (isAdded()) {
            Navigation.findNavController(requireView()).navigate(R.id.action_start_to_drawing);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (timer != null) timer.cancel();
    }
}
