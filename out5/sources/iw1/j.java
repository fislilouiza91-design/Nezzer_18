package iw1;

import java.util.Comparator;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements Comparator<kotlin.reflect.jvm.internal.impl.descriptors.i> {
    public static final j a = new j();

    public static int a(kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (h.m(iVar)) {
            return 8;
        }
        if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) {
            return 7;
        }
        if (iVar instanceof n0) {
            return ((n0) iVar).J() == null ? 6 : 5;
        }
        if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.t) {
            return ((kotlin.reflect.jvm.internal.impl.descriptors.t) iVar).J() == null ? 4 : 3;
        }
        if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            return 2;
        }
        return iVar instanceof y0 ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(kotlin.reflect.jvm.internal.impl.descriptors.i iVar, kotlin.reflect.jvm.internal.impl.descriptors.i iVar2) {
        Integer numValueOf;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar3 = iVar;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar4 = iVar2;
        int iA = a(iVar4) - a(iVar3);
        if (iA != 0) {
            numValueOf = Integer.valueOf(iA);
        } else if (h.m(iVar3) && h.m(iVar4)) {
            numValueOf = 0;
        } else {
            int iCompareTo = iVar3.getName().a.compareTo(iVar4.getName().a);
            numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
