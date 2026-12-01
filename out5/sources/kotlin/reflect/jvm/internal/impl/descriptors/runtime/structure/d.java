package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements kv1.l {
    public static final d a = new d();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        List<kotlin.reflect.d<? extends Object>> list = f.a;
        kotlin.jvm.internal.i.f(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }
}
