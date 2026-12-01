package qv1;

import java.util.LinkedHashSet;
import kotlin.collections.y;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static final boolean a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        LinkedHashSet linkedHashSet = d.a;
        if (!iw1.h.l(dVar)) {
            return false;
        }
        LinkedHashSet linkedHashSet2 = d.a;
        kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f(dVar);
        return y.A(linkedHashSet2, bVarF != null ? bVarF.e() : null);
    }
}
