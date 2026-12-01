package dw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ y(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Object obj2 = this.b;
        boolean z = false;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                h hVar = c1.b;
                String str = (String) obj2;
                function.a(str, hVar);
                function.a(str, hVar);
                function.b(str, c1.a);
                return kotlin.l.a;
            default:
                kotlin.reflect.jvm.internal.impl.name.c it = (kotlin.reflect.jvm.internal.impl.name.c) obj;
                kotlin.jvm.internal.i.f(it, "it");
                if (!it.a.c() && it.b().equals((kotlin.reflect.jvm.internal.impl.name.c) obj2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
