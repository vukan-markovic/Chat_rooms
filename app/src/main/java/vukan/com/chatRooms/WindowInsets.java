package vukan.com.chatRooms;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

final class WindowInsets {
    private WindowInsets() {}

    static void apply(Window window) {
        if (Build.VERSION.SDK_INT < 35) {
            return;
        }
        View decor = window.getDecorView();
        WindowCompat.getInsetsController(window, decor).setAppearanceLightStatusBars(true);
        ViewCompat.setOnApplyWindowInsetsListener(decor, (view, insets) -> {
            Insets padding = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
            view.setPadding(padding.left, padding.top, padding.right, padding.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        ViewCompat.requestApplyInsets(decor);
    }
}
