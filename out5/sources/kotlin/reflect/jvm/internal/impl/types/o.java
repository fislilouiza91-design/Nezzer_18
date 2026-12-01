package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements b1 {

    @NotNull
    public static final o a = new o();

    @Override // kotlin.reflect.jvm.internal.impl.types.b1
    @NotNull
    public final c1 a(@NotNull rv1.g gVar) {
        if (gVar.isEmpty()) {
            c1.b.getClass();
            return c1.c;
        }
        c1.a aVar = c1.b;
        List listB = kotlin.collections.q.b(new j(gVar));
        aVar.getClass();
        return c1.a.a(listB);
    }
}
