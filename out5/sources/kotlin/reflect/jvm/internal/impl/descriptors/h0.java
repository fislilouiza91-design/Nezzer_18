package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h0 {
    public static final void a(@NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull ArrayList arrayList) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        if (e0Var instanceof i0) {
            ((i0) e0Var).b(fqName, arrayList);
        } else {
            arrayList.addAll(e0Var.a(fqName));
        }
    }

    public static final boolean b(@NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return e0Var instanceof i0 ? ((i0) e0Var).c(fqName) : c(e0Var, fqName).isEmpty();
    }

    @NotNull
    public static final ArrayList c(@NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        a(e0Var, fqName, arrayList);
        return arrayList;
    }
}
