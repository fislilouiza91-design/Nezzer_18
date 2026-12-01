package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointerIcon f2491a;

    @RequiresApi(24)
    public static class a {
        @DoNotInline
        public static PointerIcon a(Bitmap bitmap, float f12, float f13) {
            return PointerIcon.create(bitmap, f12, f13);
        }

        @DoNotInline
        public static PointerIcon b(Context context, int i12) {
            return PointerIcon.getSystemIcon(context, i12);
        }

        @DoNotInline
        public static PointerIcon c(Resources resources, int i12) {
            return PointerIcon.load(resources, i12);
        }
    }

    public k0(PointerIcon pointerIcon) {
        this.f2491a = pointerIcon;
    }

    @NonNull
    public static k0 a(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 24 ? new k0(a.b(context, 1002)) : new k0(null);
    }
}
