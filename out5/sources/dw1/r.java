package dw1;

import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ r(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean z = false;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                function.b((String) obj2, c1.b);
                return kotlin.l.a;
            default:
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) obj;
                if (callableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.DECLARATION) {
                    ((JvmBuiltInsCustomizer) obj2).getClass();
                    kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = callableMemberDescriptor.d();
                    kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
                    if (kotlin.reflect.jvm.internal.impl.builtins.jvm.c.j.containsKey(iw1.h.g((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD))) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
