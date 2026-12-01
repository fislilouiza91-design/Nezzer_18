package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ v(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return (kotlin.reflect.jvm.internal.impl.descriptors.q0) this.b;
            case 1:
                HashMap map = new HashMap();
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w wVar = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w) this.b;
                wVar.getClass();
                for (Map.Entry entry : ((Map) kotlin.reflect.jvm.internal.impl.storage.m.a(wVar.j, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w.n[0])).entrySet()) {
                    String str = (String) entry.getKey();
                    kotlin.reflect.jvm.internal.impl.load.kotlin.v vVar = (kotlin.reflect.jvm.internal.impl.load.kotlin.v) entry.getValue();
                    lw1.d dVarC = lw1.d.c(str);
                    KotlinClassHeader kotlinClassHeaderC = vVar.c();
                    int i = kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w.a.a[kotlinClassHeaderC.a.ordinal()];
                    if (i == 1) {
                        String str2 = kotlinClassHeaderC.a == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART ? kotlinClassHeaderC.f : null;
                        if (str2 != null) {
                            map.put(dVarC, lw1.d.c(str2));
                        }
                    } else if (i == 2) {
                        map.put(dVarC, dVarC);
                    }
                }
                return map;
            case 2:
                return (ArrayList) this.b;
            default:
                return PrimitiveType.arrayTypeFqName_delegate$lambda$1((PrimitiveType) this.b);
        }
    }
}
