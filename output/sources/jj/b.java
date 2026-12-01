package jj;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Drawable drawable, @Nullable c cVar, @Nullable c cVar2) {
        if (drawable != 0) {
            drawable.setCallback(cVar);
            if (drawable instanceof d) {
                ((d) drawable).setTransformCallback(cVar2);
            }
        }
    }
}
