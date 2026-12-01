package s2;

import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f67827a = true;

    public static void a(@NonNull ViewGroup viewGroup, boolean z12) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z12);
        } else if (f67827a) {
            try {
                viewGroup.suppressLayout(z12);
            } catch (NoSuchMethodError unused) {
                f67827a = false;
            }
        }
    }
}
