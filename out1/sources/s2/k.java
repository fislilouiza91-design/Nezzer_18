package s2;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f15730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f15731b;

    public static class a extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(k.f15730a.a(view));
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            float fFloatValue = f10.floatValue();
            k.f15730a.c(view, fFloatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        @Override // android.util.Property
        public final Rect get(View view) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            return ViewCompat.f.a(view);
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.f.c(view, rect);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f15730a = new p();
        } else if (i10 >= 23) {
            f15730a = new o();
        } else if (i10 >= 22) {
            f15730a = new n();
        } else {
            f15730a = new m();
        }
        f15731b = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    public static void a(@NonNull View view, int i10, int i11, int i12, int i13) {
        f15730a.b(view, i10, i11, i12, i13);
    }
}
