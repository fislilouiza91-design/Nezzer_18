package iw1;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.types.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSealedClassInheritorsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n183#2,2:87\n1056#3:89\n*S KotlinDebug\n*F\n+ 1 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n*L\n73#1:87,2\n82#1:89\n*E\n"})
public final class b extends com.google.zxing.oned.l {
    public static final void a(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, LinkedHashSet<kotlin.reflect.jvm.internal.impl.descriptors.d> linkedHashSet, nw1.j jVar, boolean z) {
        for (kotlin.reflect.jvm.internal.impl.descriptors.i iVar : nw1.m.a.a(jVar, nw1.d.o, 2)) {
            if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarR = (kotlin.reflect.jvm.internal.impl.descriptors.d) iVar;
                if (dVarR.b0()) {
                    kotlin.reflect.jvm.internal.impl.name.f name = dVarR.getName();
                    kotlin.jvm.internal.i.e(name, "getName(...)");
                    kotlin.reflect.jvm.internal.impl.descriptors.f fVarE = jVar.e(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    dVarR = fVarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarE : fVarE instanceof y0 ? ((y0) fVarE).r() : null;
                }
                if (dVarR == null) {
                    continue;
                } else {
                    if (dVar == null) {
                        h.a(27);
                        throw null;
                    }
                    int i = h.a;
                    Iterator<e0> it = dVarR.g().getSupertypes().iterator();
                    while (it.hasNext()) {
                        if (h.p(it.next(), dVar.z0())) {
                            linkedHashSet.add(dVarR);
                            break;
                        }
                    }
                    if (z) {
                        nw1.j jVarN = dVarR.N();
                        kotlin.jvm.internal.i.e(jVarN, "getUnsubstitutedInnerClassesScope(...)");
                        a(dVar, linkedHashSet, jVarN, z);
                    }
                }
            }
        }
    }
}
