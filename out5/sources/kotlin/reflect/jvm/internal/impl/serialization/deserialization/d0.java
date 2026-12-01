package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 implements kv1.a {
    public final h0 a;
    public final GeneratedMessageLite.ExtendableMessage b;
    public final AnnotatedCallableKind c;

    public d0(h0 h0Var, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind annotatedCallableKind) {
        this.a = h0Var;
        this.b = extendableMessage;
        this.c = annotatedCallableKind;
    }

    @Override // kv1.a
    public final Object invoke() {
        h0 h0Var = this.a;
        k0 k0VarA = h0Var.a(h0Var.a.c);
        List listG = k0VarA != null ? h0Var.a.a.e.g(k0VarA, this.b, this.c) : null;
        return listG == null ? EmptyList.INSTANCE : listG;
    }
}
