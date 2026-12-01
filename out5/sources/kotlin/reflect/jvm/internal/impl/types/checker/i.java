package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return (ArrayList) this.b;
            default:
                return ((h0) this.b).c0(qv1.n.i).l();
        }
    }
}
