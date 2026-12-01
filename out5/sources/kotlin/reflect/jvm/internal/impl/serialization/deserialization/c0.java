package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 implements kv1.a {
    public final h0 a;
    public final boolean b;
    public final ProtoBuf$Property c;

    public c0(h0 h0Var, boolean z, ProtoBuf$Property protoBuf$Property) {
        this.a = h0Var;
        this.b = z;
        this.c = protoBuf$Property;
    }

    @Override // kv1.a
    public final Object invoke() {
        List listI0;
        h0 h0Var = this.a;
        k0 k0VarA = h0Var.a(h0Var.a.c);
        if (k0VarA != null) {
            boolean z = this.b;
            ProtoBuf$Property protoBuf$Property = this.c;
            o oVar = h0Var.a;
            listI0 = z ? kotlin.collections.y.i0(oVar.a.e.k(k0VarA, protoBuf$Property)) : kotlin.collections.y.i0(oVar.a.e.i(k0VarA, protoBuf$Property));
        } else {
            listI0 = null;
        }
        return listI0 == null ? EmptyList.INSTANCE : listI0;
    }
}
