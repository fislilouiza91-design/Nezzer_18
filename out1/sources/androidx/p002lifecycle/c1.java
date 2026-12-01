package androidx.p002lifecycle;

import i2.a;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "ViewModelProviderGetKt")
public final class c1 {
    @NotNull
    public static final a a(@NotNull f1 f1Var) {
        i.f(f1Var, "owner");
        return f1Var instanceof o ? ((o) f1Var).getDefaultViewModelCreationExtras() : a.C0134a.f13862b;
    }
}
