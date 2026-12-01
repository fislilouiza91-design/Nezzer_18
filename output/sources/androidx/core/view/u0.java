package androidx.core.view;

import android.view.ViewGroup;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(18)
public final class u0 {
    @DoNotInline
    public static int a(ViewGroup viewGroup) {
        return viewGroup.getLayoutMode();
    }

    @DoNotInline
    public static void b(ViewGroup viewGroup, int i12) {
        viewGroup.setLayoutMode(i12);
    }
}
