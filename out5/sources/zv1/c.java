package zv1;

import kotlin.LazyThreadSafetyMode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static k a(k kVar, kotlin.reflect.jvm.internal.impl.descriptors.e eVar, cw1.g gVar, int i) {
        if ((i & 2) != 0) {
            gVar = null;
        }
        kotlin.jvm.internal.i.f(kVar, "<this>");
        return new k(kVar.a, gVar != null ? new m(kVar, eVar, gVar, 0) : kVar.b, kotlin.f.a(LazyThreadSafetyMode.NONE, new a(kVar, eVar)));
    }

    @NotNull
    public static final k b(@NotNull k kVar, @NotNull rv1.g additionalAnnotations) {
        kotlin.jvm.internal.i.f(kVar, "<this>");
        kotlin.jvm.internal.i.f(additionalAnnotations, "additionalAnnotations");
        if (additionalAnnotations.isEmpty()) {
            return kVar;
        }
        return new k(kVar.a, kVar.b, kotlin.f.a(LazyThreadSafetyMode.NONE, new b(kVar, additionalAnnotations)));
    }
}
