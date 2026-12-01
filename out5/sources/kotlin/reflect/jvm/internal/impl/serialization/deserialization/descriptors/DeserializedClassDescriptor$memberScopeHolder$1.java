package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public /* synthetic */ class DeserializedClassDescriptor$memberScopeHolder$1 extends FunctionReferenceImpl implements kv1.l<kotlin.reflect.jvm.internal.impl.types.checker.f, DeserializedClassDescriptor.a> {
    public DeserializedClassDescriptor$memberScopeHolder$1(Object obj) {
        super(1, obj, DeserializedClassDescriptor.a.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0);
    }

    @Override // kv1.l
    public final DeserializedClassDescriptor.a invoke(kotlin.reflect.jvm.internal.impl.types.checker.f p0) {
        kotlin.jvm.internal.i.f(p0, "p0");
        return ((DeserializedClassDescriptor) this.receiver).new a(p0);
    }
}
