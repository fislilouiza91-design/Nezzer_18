package androidx.p002lifecycle;

import android.view.View;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.i;
import kotlin.sequences.s;
import kotlin.sequences.v;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "ViewTreeLifecycleOwner")
public final class ViewTreeLifecycleOwner {
    @JvmName(name = "get")
    @Nullable
    public static final x a(@NotNull View view) {
        i.f(view, "<this>");
        return (x) v.h(v.k(s.c(view, new l<View, View>() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1
            @Nullable
            public final View invoke(@NotNull View view2) {
                i.f(view2, "currentView");
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new l<View, x>() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2
            @Nullable
            public final x invoke(@NotNull android.view.View view2) {
                i.f(view2, "viewParent");
                Object tag = view2.getTag(2131368489);
                if (tag instanceof x) {
                    return (x) tag;
                }
                return null;
            }
        }));
    }

    @JvmName(name = "set")
    public static final void b(@NotNull View view, @Nullable x xVar) {
        i.f(view, "<this>");
        view.setTag(2131368489, xVar);
    }
}
