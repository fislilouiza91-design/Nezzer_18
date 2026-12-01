package nw1;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends iw1.k {
    public final /* synthetic */ ArrayList<kotlin.reflect.jvm.internal.impl.descriptors.i> a;
    public final /* synthetic */ f b;

    public e(ArrayList<kotlin.reflect.jvm.internal.impl.descriptors.i> arrayList, f fVar) {
        this.a = arrayList;
        this.b = fVar;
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
        throw new IllegalStateException(("Conflict in scope of " + this.b.b + ": " + callableMemberDescriptor + " vs " + fromCurrent).toString());
    }
}
