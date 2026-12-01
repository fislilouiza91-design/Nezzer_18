package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.h2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public final h2 f59881a;

    public s(@NotNull h2 h2Var) {
        this.f59881a = h2Var;
    }

    @NotNull
    public final String toString() {
        return "WaiterEB(" + this.f59881a + ')';
    }
}
