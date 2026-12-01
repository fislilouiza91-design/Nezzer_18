package androidx.p001activity;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.v;
import androidx.p002lifecycle.x;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
final class ImmLeaksCleaner implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f626e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ComponentActivity f627a;

    @Override // androidx.p002lifecycle.v
    public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        if (f623b == 0) {
            try {
                f623b = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f625d = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f626e = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f624c = declaredField3;
                declaredField3.setAccessible(true);
                f623b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f623b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f627a.getSystemService("input_method");
            try {
                Object obj = f624c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f625d.get(inputMethodManager);
                            if (view != null) {
                                if (!view.isAttachedToWindow()) {
                                    try {
                                        f626e.set(inputMethodManager, null);
                                        inputMethodManager.isActive();
                                    } catch (IllegalAccessException unused2) {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (ClassCastException unused3) {
                    } catch (IllegalAccessException unused4) {
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
