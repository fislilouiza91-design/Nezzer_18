package dw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ v0(Object obj, int i) {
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
                function.b((String) obj2, c1.b);
                break;
            default:
                kotlin.reflect.jvm.internal.impl.types.e0 it = (kotlin.reflect.jvm.internal.impl.types.e0) obj;
                kotlin.jvm.internal.i.f(it, "it");
                ((kotlin.reflect.jvm.internal.impl.types.h) obj2).l(it);
                break;
        }
        return kotlin.l.a;
    }
}
