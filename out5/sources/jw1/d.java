package jw1;

import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.i1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements kv1.a {
    public final i1 a;

    public d(i1 i1Var) {
        this.a = i1Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        e0 type = this.a.getType();
        i.e(type, "getType(...)");
        return type;
    }
}
