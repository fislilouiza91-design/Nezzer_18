package s51;

import android.app.Activity;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface a {
    @Nullable
    View getView(Activity activity);

    @Nullable
    View getView(Activity activity, @Nullable String str);

    boolean performClick(Activity activity, @Nullable String str);
}
