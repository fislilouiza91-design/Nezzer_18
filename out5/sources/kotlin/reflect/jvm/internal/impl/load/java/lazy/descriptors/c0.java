package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ c0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                kotlin.reflect.jvm.internal.impl.name.f name = (kotlin.reflect.jvm.internal.impl.name.f) obj;
                kotlin.jvm.internal.i.f(name, "name");
                h0 h0Var = (h0) this.b;
                v vVar = h0Var.c;
                if (vVar != null) {
                    return (Collection) ((LockBasedStorageManager.k) vVar.f).invoke(name);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<cw1.q> it = h0Var.e.invoke().d(name).iterator();
                while (it.hasNext()) {
                    JavaMethodDescriptor javaMethodDescriptorT = h0Var.t(it.next());
                    if (h0Var.r(javaMethodDescriptorT)) {
                        h0Var.b.a.g.getClass();
                        arrayList.add(javaMethodDescriptorT);
                    }
                }
                h0Var.j(arrayList, name);
                return arrayList;
            default:
                tv1.a aVar = (tv1.a) ((kotlin.reflect.jvm.internal.d0) this.b).b;
                ((kotlin.reflect.jvm.internal.impl.types.checker.f) obj).d(aVar);
                return aVar.b.invoke();
        }
    }
}
