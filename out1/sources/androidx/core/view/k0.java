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
    public final PointerIcon f1963a;

    @RequiresApi(24)
    public static class a {
        @DoNotInline
        public static PointerIcon a(Bitmap bitmap, float f10, float f11) {
            return PointerIcon.create(bitmap, f10, f11);
        }

        @DoNotInline
        public static PointerIcon b(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }

        @DoNotInline
        public static PointerIcon c(Resources resources, int i10) {
            return PointerIcon.load(resources, i10);
        }
    }

    public k0(PointerIcon pointerIcon) {
        this.f1963a = pointerIcon;
    }

    @NonNull
    public static k0 a(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 24 ? new k0(a.b(context, 1002)) : new k0(null);
    }
}
