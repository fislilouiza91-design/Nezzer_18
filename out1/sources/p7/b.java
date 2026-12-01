package p7;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public WeakReference<Context> f15290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15291b;

    @JvmOverloads
    public b(@NotNull String str, @NotNull String str2) {
        i.g(str, "businessID");
        this.f15291b = str;
    }

    @Nullable
    public final Context a() {
        WeakReference<Context> weakReference = this.f15290a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
