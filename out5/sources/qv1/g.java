package qv1;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends l {

    @NotNull
    public static final kotlin.e<g> f = kotlin.f.b(f.a);

    public g() {
        this(0);
    }

    public g(int i) {
        super(new LockBasedStorageManager("DefaultBuiltIns"));
        c(false);
    }
}
