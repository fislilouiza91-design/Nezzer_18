package dw1;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ w(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                h hVar = c1.b;
                function.a((String) obj2, hVar, hVar, hVar);
                return kotlin.l.a;
            default:
                kotlin.reflect.jvm.internal.impl.descriptors.c0.a aVar = (kotlin.reflect.jvm.internal.impl.descriptors.c0.a) obj;
                kotlin.jvm.internal.i.f(aVar, "<destruct>");
                kotlin.reflect.jvm.internal.impl.name.b bVar = aVar.a;
                if (bVar.c) {
                    throw new UnsupportedOperationException("Unresolved local class: " + bVar);
                }
                kotlin.reflect.jvm.internal.impl.name.b bVarE = bVar.e();
                kotlin.reflect.jvm.internal.impl.descriptors.c0 c0Var = (kotlin.reflect.jvm.internal.impl.descriptors.c0) obj2;
                List<Integer> list = aVar.b;
                kotlin.reflect.jvm.internal.impl.descriptors.e eVarA = bVarE != null ? c0Var.a(bVarE, kotlin.collections.y.C(list, 1)) : (kotlin.reflect.jvm.internal.impl.descriptors.e) ((LockBasedStorageManager.k) c0Var.c).invoke(bVar.a);
                boolean zG = bVar.g();
                LockBasedStorageManager lockBasedStorageManager = c0Var.a;
                kotlin.reflect.jvm.internal.impl.name.f fVarF = bVar.f();
                Integer num = (Integer) kotlin.collections.y.I(list);
                return new kotlin.reflect.jvm.internal.impl.descriptors.c0.b(lockBasedStorageManager, eVarA, fVarF, zG, num != null ? num.intValue() : 0);
        }
    }
}
