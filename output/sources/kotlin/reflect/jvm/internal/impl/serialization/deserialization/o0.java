package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o0 implements kv1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f59397a = new o0();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        ProtoBuf$Type it = (ProtoBuf$Type) obj;
        kotlin.jvm.internal.i.f(it, "it");
        return Integer.valueOf(it.getArgumentCount());
    }
}
