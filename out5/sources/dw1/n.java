package dw1;

import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ n(Object obj, int i) {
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
                return kotlin.l.a;
            case 1:
                Pair pair = (Pair) obj;
                kotlin.jvm.internal.i.f(pair, "<destruct>");
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                List listB = kotlin.collections.q.b(rv1.f.a(((JvmBuiltInsCustomizer) obj2).a.d, android.taobao.windvane.extra.uc.m.a("'", str, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str2, "()' stdlib extension instead"), android.taobao.windvane.jsbridge.api.d.b(str2, "()"), "HIDDEN"));
                return listB.isEmpty() ? rv1.g.a.a : new rv1.h(listB);
            default:
                int iIntValue = ((Number) obj).intValue();
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = ((TypeDeserializer) obj2).a;
                kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0.a(oVar.b, iIntValue);
                boolean z = bVarA.c;
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = oVar.a;
                return z ? mVar.b(bVarA) : FindClassInModuleKt.b(mVar.b, bVarA);
        }
    }
}
