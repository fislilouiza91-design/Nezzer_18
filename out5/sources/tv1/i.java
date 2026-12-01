package tv1;

import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements kv1.a<kotlin.reflect.jvm.internal.impl.types.n0> {
    public final /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f a;
    public final /* synthetic */ j b;

    public i(j jVar, kotlin.reflect.jvm.internal.impl.name.f fVar) {
        this.b = jVar;
        this.a = fVar;
    }

    @Override // kv1.a
    public final kotlin.reflect.jvm.internal.impl.types.n0 invoke() {
        c1.b.getClass();
        c1 c1Var = c1.c;
        e1 e1VarG = this.b.g();
        return kotlin.reflect.jvm.internal.impl.types.h0.e(Collections.EMPTY_LIST, c1Var, e1VarG, new nw1.h(LockBasedStorageManager.e, new h(this, 0)), false);
    }
}
