package androidx.p004lifecycle;

import i2.a;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "ViewModelProviderGetKt")
public final class c1 {
    @NotNull
    public static final a a(@NotNull f1 owner) {
        i.f(owner, "owner");
        return owner instanceof o ? ((o) owner).getDefaultViewModelCreationExtras() : a.C0619a.f55558b;
    }
}
