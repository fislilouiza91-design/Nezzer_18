package androidx.p005savedstate;

import android.view.View;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "ViewTreeSavedStateRegistryOwner")
public final class e {
    @JvmName(name = "set")
    public static final void a(@NotNull View view, @Nullable d dVar) {
        i.f(view, "<this>");
        view.setTag(2131368491, dVar);
    }
}
