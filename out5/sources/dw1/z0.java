package dw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ z0(Object obj, int i) {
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
                function.a((String) obj2, c1.b);
                return kotlin.l.a;
            default:
                kotlin.reflect.jvm.internal.impl.types.e0 e0Var = (kotlin.reflect.jvm.internal.impl.types.e0) obj;
                kotlin.jvm.internal.i.c(e0Var);
                return ((kv1.l) obj2).invoke(e0Var).toString();
        }
    }
}
