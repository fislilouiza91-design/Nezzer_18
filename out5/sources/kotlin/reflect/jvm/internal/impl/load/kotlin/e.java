package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.k0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e<A, C> extends AbstractBinaryClassAnnotationLoader<A, h<? extends A, ? extends C>> implements kotlin.reflect.jvm.internal.impl.serialization.deserialization.d<A, C> {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.g<v, h<A, C>> b;

    public e(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull vv1.g gVar) {
        super(gVar);
        this.b = lockBasedStorageManager.e(new a(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.d
    @Nullable
    public final C e(@NotNull k0 k0Var, @NotNull ProtoBuf$Property proto, @NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
        kotlin.jvm.internal.i.f(proto, "proto");
        return s(k0Var, proto, AnnotatedCallableKind.PROPERTY_GETTER, e0Var, b.a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.d
    @Nullable
    public final C f(@NotNull k0 k0Var, @NotNull ProtoBuf$Property proto, @NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
        kotlin.jvm.internal.i.f(proto, "proto");
        return s(k0Var, proto, AnnotatedCallableKind.PROPERTY, e0Var, c.a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C s(k0 k0Var, ProtoBuf$Property protoBuf$Property, AnnotatedCallableKind annotatedCallableKind, kotlin.reflect.jvm.internal.impl.types.e0 e0Var, kv1.p<? super h<? extends A, ? extends C>, ? super y, ? extends C> pVar) {
        C cInvoke;
        v vVarA = AbstractBinaryClassAnnotationLoader.b.a(k0Var, true, true, gw1.b.B.c(protoBuf$Property.getFlags()), hw1.g.d(protoBuf$Property), this.a, ((i) this).f);
        if (vVarA == null) {
            if (k0Var instanceof k0.a) {
                u0 u0Var = ((k0.a) k0Var).c;
                x xVar = u0Var instanceof x ? (x) u0Var : null;
                if (xVar != null) {
                    vVarA = xVar.b;
                } else {
                    vVarA = null;
                }
            } else {
                vVarA = null;
            }
        }
        if (vVarA != null) {
            gw1.c cVar = vVarA.c().b;
            gw1.c version = n.e;
            kotlin.jvm.internal.i.f(version, "version");
            y yVarN = AbstractBinaryClassAnnotationLoader.n(protoBuf$Property, k0Var.a, k0Var.b, annotatedCallableKind, cVar.a(version.b, version.c, version.d));
            if (yVarN != null && (cInvoke = pVar.invoke((Object) ((LockBasedStorageManager.k) this.b).invoke(vVarA), yVarN)) != null) {
                if (qv1.p.a(e0Var)) {
                    cInvoke = (C) ((kotlin.reflect.jvm.internal.impl.resolve.constants.g) cInvoke);
                    if (cInvoke instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.d) {
                        return (C) new kotlin.reflect.jvm.internal.impl.resolve.constants.y(((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.d) cInvoke).a).byteValue());
                    }
                    if (cInvoke instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.u) {
                        return (C) new kotlin.reflect.jvm.internal.impl.resolve.constants.b0(((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.u) cInvoke).a).shortValue());
                    }
                    if (cInvoke instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.n) {
                        return (C) new kotlin.reflect.jvm.internal.impl.resolve.constants.z(((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.n) cInvoke).a).intValue());
                    }
                    if (cInvoke instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.s) {
                        return (C) new kotlin.reflect.jvm.internal.impl.resolve.constants.a0(((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.s) cInvoke).a).longValue());
                    }
                }
                return (C) cInvoke;
            }
        }
        return null;
    }
}
