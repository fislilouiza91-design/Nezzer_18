package kotlin.reflect.jvm.internal;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ l0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        kotlin.reflect.jvm.internal.impl.resolve.constants.b bVarA;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                return z2.d(((KClassImpl.a) obj).a());
            default:
                cw1.b bVar = ((yv1.m) obj).d;
                if (bVar instanceof cw1.e) {
                    Object obj2 = yv1.g.a;
                    bVarA = yv1.g.a(((cw1.e) bVar).c());
                } else if (bVar instanceof cw1.m) {
                    Object obj3 = yv1.g.a;
                    bVarA = yv1.g.a(kotlin.collections.q.b(bVar));
                } else {
                    bVarA = null;
                }
                Map mapB = bVarA != null ? kotlin.collections.h0.b(new Pair(yv1.e.b, bVarA)) : null;
                return mapB == null ? kotlin.collections.i0.e() : mapB;
        }
    }
}
