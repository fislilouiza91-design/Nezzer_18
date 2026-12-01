package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i0 {

    @NotNull
    public static final l0 a;

    static {
        String property;
        l0 l0Var;
        int i = kotlinx.coroutines.internal.e0.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            ax1.b bVar = q0.a;
            kotlin.coroutines.h.a aVar = kotlinx.coroutines.internal.u.a;
            aVar.getClass();
            l0Var = !(aVar instanceof l0) ? h0.j : (l0) aVar;
        } else {
            l0Var = h0.j;
        }
        a = l0Var;
    }
}
