package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends qv1.l {

    @NotNull
    public static final b f;

    static {
        b bVar = new b(new LockBasedStorageManager("FallbackBuiltIns"));
        bVar.c(true);
        f = bVar;
    }

    @Override // qv1.l
    public final /* bridge */ /* synthetic */ sv1.c p() {
        return sv1.c.a.a;
    }
}
