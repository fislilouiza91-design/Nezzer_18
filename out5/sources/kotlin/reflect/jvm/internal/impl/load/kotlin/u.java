package kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u {
    @Nullable
    public static final v a(@NotNull t tVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b classId, @NotNull gw1.c metadataVersion) {
        kotlin.jvm.internal.i.f(tVar, "<this>");
        kotlin.jvm.internal.i.f(classId, "classId");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        t.a.b bVarA = tVar.a(classId, metadataVersion);
        if (bVarA != null) {
            return bVarA.a;
        }
        return null;
    }
}
