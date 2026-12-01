package kotlinx.coroutines.internal;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.b2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h0 {

    @JvmField
    @NotNull
    public final kotlin.coroutines.h a;

    @NotNull
    public final Object[] b;

    @NotNull
    public final b2<Object>[] c;
    public int d;

    public h0(int i, @NotNull kotlin.coroutines.h hVar) {
        this.a = hVar;
        this.b = new Object[i];
        this.c = new b2[i];
    }
}
