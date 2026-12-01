package tv1;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements e1 {
    public final /* synthetic */ f a;

    public e(f fVar) {
        this.a = fVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final kotlin.reflect.jvm.internal.impl.descriptors.f b() {
        return this.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final boolean c() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> getParameters() {
        return this.a.z0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final Collection<kotlin.reflect.jvm.internal.impl.types.e0> getSupertypes() {
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> supertypes = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a0) this.a).l0().F0().getSupertypes();
        kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
        return supertypes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final qv1.l j() {
        return DescriptorUtilsKt.e(this.a);
    }

    public final String toString() {
        return "[typealias " + this.a.getName().b() + ']';
    }
}
