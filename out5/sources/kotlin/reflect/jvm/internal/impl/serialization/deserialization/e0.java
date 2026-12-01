package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e0 implements kv1.a {
    public final h0 a;
    public final k0 b;
    public final GeneratedMessageLite.ExtendableMessage c;
    public final AnnotatedCallableKind d;
    public final int e;
    public final ProtoBuf$ValueParameter f;

    public e0(h0 h0Var, k0 k0Var, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind annotatedCallableKind, int i, ProtoBuf$ValueParameter protoBuf$ValueParameter) {
        this.a = h0Var;
        this.b = k0Var;
        this.c = extendableMessage;
        this.d = annotatedCallableKind;
        this.e = i;
        this.f = protoBuf$ValueParameter;
    }

    @Override // kv1.a
    public final Object invoke() {
        return kotlin.collections.y.i0(this.a.a.a.e.c(this.b, this.c, this.d, this.e, this.f));
    }
}
