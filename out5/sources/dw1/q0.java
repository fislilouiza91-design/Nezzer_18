package dw1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ q0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, java.util.Map] */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        Object next;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                function.a((String) obj2, c1.b);
                return kotlin.l.a;
            default:
                kotlin.reflect.jvm.internal.impl.name.c cVar = (kotlin.reflect.jvm.internal.impl.name.c) obj;
                kotlin.jvm.internal.i.c(cVar);
                ?? r7 = ((kotlin.reflect.jvm.internal.impl.load.java.d0) obj2).b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = r7.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (linkedHashMap.isEmpty()) {
                            linkedHashMap = null;
                        }
                        if (linkedHashMap == null) {
                            return null;
                        }
                        Iterator it2 = linkedHashMap.entrySet().iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (it2.hasNext()) {
                                int length = kotlin.reflect.jvm.internal.impl.name.e.b((kotlin.reflect.jvm.internal.impl.name.c) ((Map.Entry) next).getKey(), cVar).a.a.length();
                                do {
                                    Object next2 = it2.next();
                                    int length2 = kotlin.reflect.jvm.internal.impl.name.e.b((kotlin.reflect.jvm.internal.impl.name.c) ((Map.Entry) next2).getKey(), cVar).a.a.length();
                                    if (length > length2) {
                                        next = next2;
                                        length = length2;
                                    }
                                } while (it2.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null) {
                            return entry.getValue();
                        }
                        return null;
                    }
                    Map.Entry entry2 = (Map.Entry) it.next();
                    kotlin.reflect.jvm.internal.impl.name.c packageName = (kotlin.reflect.jvm.internal.impl.name.c) entry2.getKey();
                    if (!cVar.equals(packageName)) {
                        kotlin.jvm.internal.i.f(packageName, "packageName");
                        if (kotlin.jvm.internal.i.a(cVar.a.c() ? null : cVar.b(), packageName)) {
                        }
                    }
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
                break;
        }
    }
}
