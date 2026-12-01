package dw1;

import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ o(Object obj, int i) {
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
            default:
                int iIntValue = ((Number) obj).intValue();
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = ((TypeDeserializer) obj2).a;
                kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0.a(oVar.b, iIntValue);
                if (!bVarA.c) {
                    kotlin.reflect.jvm.internal.impl.descriptors.z zVar = oVar.a.b;
                    kotlin.jvm.internal.i.f(zVar, "<this>");
                    kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = FindClassInModuleKt.b(zVar, bVarA);
                    if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.y0) {
                        return (kotlin.reflect.jvm.internal.impl.descriptors.y0) fVarB;
                    }
                }
                return null;
        }
    }
}
