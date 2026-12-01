package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ o0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                KClassImpl kClassImpl = (KClassImpl) this.b;
                Collection<kotlin.reflect.jvm.internal.impl.descriptors.h> constructorDescriptors = kClassImpl.getConstructorDescriptors();
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(constructorDescriptors));
                Iterator<T> it = constructorDescriptors.iterator();
                while (it.hasNext()) {
                    arrayList.add(new d1(kClassImpl, (kotlin.reflect.jvm.internal.impl.descriptors.h) it.next()));
                }
                return arrayList;
            default:
                tv1.b0 b0Var = (tv1.b0) this.b;
                tv1.h0 h0Var = b0Var.c;
                h0Var.w0();
                return Boolean.valueOf(kotlin.reflect.jvm.internal.impl.descriptors.h0.b((tv1.n) h0Var.k.getValue(), b0Var.d));
        }
    }
}
