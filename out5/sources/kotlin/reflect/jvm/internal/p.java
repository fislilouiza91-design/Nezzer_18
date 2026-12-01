package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements kv1.a {
    public final y a;

    public p(y yVar) {
        this.a = yVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        int i;
        y yVar = this.a;
        CallableMemberDescriptor callableMemberDescriptorI = yVar.i();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (yVar.l()) {
            i = 0;
        } else {
            kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarG = z2.g(callableMemberDescriptorI);
            if (q0VarG != null) {
                arrayList.add(new s1(yVar, 0, KParameter.Kind.INSTANCE, new u(q0VarG, 0)));
                i = 1;
            } else {
                i = 0;
            }
            kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarJ = callableMemberDescriptorI.J();
            if (q0VarJ != null) {
                arrayList.add(new s1(yVar, i, KParameter.Kind.EXTENSION_RECEIVER, new v(q0VarJ, 0)));
                i++;
            }
        }
        int size = callableMemberDescriptorI.e().size();
        while (i2 < size) {
            arrayList.add(new s1(yVar, i, KParameter.Kind.VALUE, new w(callableMemberDescriptorI, i2)));
            i2++;
            i++;
        }
        if (yVar.k() && (callableMemberDescriptorI instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.a) && arrayList.size() > 1) {
            kotlin.collections.v.x(arrayList, new y.a());
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
