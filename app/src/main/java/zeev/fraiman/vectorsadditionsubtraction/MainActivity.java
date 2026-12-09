package zeev.fraiman.vectorsadditionsubtraction;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.MenuCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavOptions;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class MainActivity extends AppCompatActivity {

    @Nullable
    private NavHostFragment navHostFragment;
    @Nullable
    private NavController navController;
    @Nullable
    private AppBarConfiguration appBarConfiguration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LanguageManager.applySavedLanguage(this);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        View navContainer = findViewById(R.id.nav_host_fragment);
        setSupportActionBar(topAppBar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            topAppBar.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            navContainer.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        Fragment host = getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        if (host instanceof NavHostFragment) {
            navHostFragment = (NavHostFragment) host;
            navController = navHostFragment.getNavController();
            appBarConfiguration = new AppBarConfiguration.Builder(R.id.startFragment).build();
            NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        if (navController != null && appBarConfiguration != null) {
            return NavigationUI.navigateUp(navController, appBarConfiguration)
                    || super.onSupportNavigateUp();
        }
        return super.onSupportNavigateUp();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        MenuCompat.setGroupDividerEnabled(menu, true);
        updateLanguageMenuSelection(menu);
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        updateLanguageMenuSelection(menu);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onMenuOpened(int featureId, Menu menu) {
        cancelStartAutoTimerIfActive();
        return super.onMenuOpened(featureId, menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_menu_drawing) {
            navigateToTopLevelMode(R.id.drawingFragment);
            return true;
        } else if (id == R.id.action_menu_practice) {
            navigateToTopLevelMode(R.id.practiceFragment);
            return true;
        } else if (id == R.id.action_menu_history) {
            navigateToHistory();
            return true;
        } else if (id == R.id.action_lang_en) {
            switchLanguage(LanguageManager.LANG_ENGLISH);
            return true;
        } else if (id == R.id.action_lang_ru) {
            switchLanguage(LanguageManager.LANG_RUSSIAN);
            return true;
        } else if (id == R.id.action_lang_uk) {
            switchLanguage(LanguageManager.LANG_UKRAINIAN);
            return true;
        } else if (id == R.id.action_lang_pl) {
            switchLanguage(LanguageManager.LANG_POLISH);
            return true;
        } else if (id == R.id.action_lang_cs) {
            switchLanguage(LanguageManager.LANG_CZECH);
            return true;
        } else if (id == R.id.action_lang_he) {
            switchLanguage(LanguageManager.LANG_HEBREW);
            return true;
        } else if (id == R.id.action_menu_exit) {
            showExitConfirmationDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void navigateToTopLevelMode(@IdRes int destinationId) {
        if (navController == null) return;
        cancelStartAutoTimerIfActive();
        NavDestination current = navController.getCurrentDestination();
        if (current != null && current.getId() == destinationId) {
            return;
        }
        NavOptions options = new NavOptions.Builder()
                .setLaunchSingleTop(true)
                .setPopUpTo(R.id.startFragment, false)
                .build();
        navController.navigate(destinationId, null, options);
    }

    private void navigateToHistory() {
        if (navController == null) return;
        cancelStartAutoTimerIfActive();
        NavDestination current = navController.getCurrentDestination();
        if (current != null && current.getId() == R.id.historyFragment) {
            return;
        }
        if (!navController.popBackStack(R.id.historyFragment, false)) {
            navController.navigate(R.id.historyFragment);
        }
    }

    private void switchLanguage(@NonNull String languageCode) {
        cancelStartAutoTimerIfActive();
        LanguageManager.setAndApplyLanguage(this, languageCode);
    }

    private void updateLanguageMenuSelection(@NonNull Menu menu) {
        String currentLang = LanguageManager.getSavedLanguage(this);
        int checkedItemId;
        switch (currentLang) {
            case LanguageManager.LANG_RUSSIAN:
                checkedItemId = R.id.action_lang_ru;
                break;
            case LanguageManager.LANG_UKRAINIAN:
                checkedItemId = R.id.action_lang_uk;
                break;
            case LanguageManager.LANG_POLISH:
                checkedItemId = R.id.action_lang_pl;
                break;
            case LanguageManager.LANG_CZECH:
                checkedItemId = R.id.action_lang_cs;
                break;
            case LanguageManager.LANG_HEBREW:
                checkedItemId = R.id.action_lang_he;
                break;
            case LanguageManager.LANG_ENGLISH:
            default:
                checkedItemId = R.id.action_lang_en;
                break;
        }
        MenuItem item = menu.findItem(checkedItemId);
        if (item != null) {
            item.setChecked(true);
        }
    }

    private void showExitConfirmationDialog() {
        cancelStartAutoTimerIfActive();
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialog_exit_title)
                .setMessage(R.string.dialog_exit_message)
                .setNegativeButton(R.string.btn_cancel, null)
                .setPositiveButton(R.string.btn_exit, (dialog, which) -> finishAffinity())
                .show();
    }

    private void cancelStartAutoTimerIfActive() {
        if (navHostFragment == null) return;
        Fragment primary = navHostFragment.getChildFragmentManager().getPrimaryNavigationFragment();
        if (primary instanceof StartFragment) {
            ((StartFragment) primary).cancelAutoStart();
        }
    }
}
