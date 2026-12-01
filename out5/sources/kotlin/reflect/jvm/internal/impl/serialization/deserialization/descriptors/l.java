package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l extends iw1.k {
    public final /* synthetic */ ArrayList a;

    public l(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // iw1.k
    public final void a(CallableMemberDescriptor fakeOverride) {
        kotlin.jvm.internal.i.f(fakeOverride, "fakeOverride");
        OverridingUtil.r(fakeOverride, null);
        this.a.add(fakeOverride);
    }

    @Override // iw1.k
    public final void b(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor fromCurrent) {
        kotlin.jvm.internal.i.f(fromCurrent, "fromCurrent");
        if (fromCurrent instanceof tv1.z) {
            ((tv1.z) fromCurrent).I0(kotlin.reflect.jvm.internal.impl.descriptors.r.a, callableMemberDescriptor);
        }
    }
}
