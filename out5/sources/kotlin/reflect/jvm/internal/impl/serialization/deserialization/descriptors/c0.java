package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.x0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.l0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDeserializedTypeParameterDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedTypeParameterDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1563#2:59\n1634#2,3:60\n*S KotlinDebug\n*F\n+ 1 DeserializedTypeParameterDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor\n*L\n51#1:59\n51#1:60,3\n*E\n"})
public final class c0 extends tv1.b {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.o k;

    @NotNull
    public final ProtoBuf$TypeParameter l;

    @NotNull
    public final a m;

    /* JADX WARN: Illegal instructions before constructor call */
    public c0(@NotNull kotlin.reflect.jvm.internal.impl.serialization.deserialization.o c, @NotNull ProtoBuf$TypeParameter protoBuf$TypeParameter, int i) {
        Variance variance;
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = c.a;
        LockBasedStorageManager lockBasedStorageManager = mVar.a;
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        kotlin.reflect.jvm.internal.impl.name.f fVarB = i0.b(c.b, protoBuf$TypeParameter.getName());
        ProtoBuf$TypeParameter.Variance variance2 = protoBuf$TypeParameter.getVariance();
        kotlin.jvm.internal.i.e(variance2, "getVariance(...)");
        int i2 = l0.a.c[variance2.ordinal()];
        if (i2 == 1) {
            variance = Variance.IN_VARIANCE;
        } else if (i2 == 2) {
            variance = Variance.OUT_VARIANCE;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            variance = Variance.INVARIANT;
        }
        Variance variance3 = variance;
        super(lockBasedStorageManager, c.c, c0153a, fVarB, variance3, protoBuf$TypeParameter.getReified(), i, x0.a.a);
        this.k = c;
        this.l = protoBuf$TypeParameter;
        this.m = new a(mVar.a, new b0(this));
    }

    @Override // tv1.j
    public final void D0(e0 type) {
        kotlin.jvm.internal.i.f(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    @Override // tv1.j
    @NotNull
    public final List<e0> E0() {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = this.k;
        gw1.h hVar = oVar.d;
        ProtoBuf$TypeParameter protoBuf$TypeParameter = this.l;
        kotlin.jvm.internal.i.f(protoBuf$TypeParameter, "<this>");
        List<ProtoBuf$Type> upperBoundList = protoBuf$TypeParameter.getUpperBoundList();
        boolean zIsEmpty = upperBoundList.isEmpty();
        ?? arrayList = upperBoundList;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> upperBoundIdList = protoBuf$TypeParameter.getUpperBoundIdList();
            kotlin.jvm.internal.i.e(upperBoundIdList, "getUpperBoundIdList(...)");
            List<Integer> list = upperBoundIdList;
            arrayList = new ArrayList(kotlin.collections.s.m(list));
            for (Integer num : list) {
                kotlin.jvm.internal.i.c(num);
                arrayList.add(hVar.a(num.intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            return kotlin.collections.q.b(DescriptorUtilsKt.e(this).o());
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(oVar.h.g((ProtoBuf$Type) it.next()));
        }
        return arrayList2;
    }

    @Override // rv1.b, rv1.a
    public final rv1.g getAnnotations() {
        return this.m;
    }
}
