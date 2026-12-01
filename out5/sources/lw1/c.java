package lw1;

import cw1.g;
import kotlin.collections.y;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.z;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zv1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    @NotNull
    public final j a;

    public c(@NotNull j jVar) {
        this.a = jVar;
    }

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d a(@NotNull g gVar) {
        kotlin.reflect.jvm.internal.impl.name.c cVarC = gVar.c();
        if (cVarC == null || LightClassOriginKind.SOURCE != null) {
            o oVarL = gVar.l();
            if (oVarL != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarA = a(oVarL);
                nw1.j jVarN = dVarA != null ? dVarA.N() : null;
                f fVarE = jVarN != null ? jVarN.e(gVar.getName(), NoLookupLocation.FROM_JAVA_LOADER) : null;
                if (fVarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                    return (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarE;
                }
            } else if (cVarC != null) {
                w wVar = (w) y.I(this.a.a(cVarC.b()));
                if (wVar != null) {
                    z zVar = wVar.k.d;
                    zVar.getClass();
                    return zVar.v(gVar.getName(), gVar);
                }
            }
        }
        return null;
    }
}
