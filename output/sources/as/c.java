package as;

import android.content.Intent;
import android.content.res.Configuration;
import android.view.View;
import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c {
    @Nullable
    jq.c a();

    @Nullable
    Fragment b();

    @Nullable
    View getView();

    @Nullable
    g getWebview();

    void onActivityResult(int i12, int i13, @Nullable Intent intent);

    void onConfigurationChange(@Nullable Configuration configuration);

    void onVisibilityChange(boolean z12);

    void reload();
}
