package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class DistinctFlowImpl<T> implements c<T> {

    @NotNull
    public final c<T> a;

    @JvmField
    @NotNull
    public final kv1.l<T, Object> b;

    @JvmField
    @NotNull
    public final Lambda c;

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctFlowImpl(@NotNull c<? extends T> cVar, @NotNull kv1.l<? super T, ? extends Object> lVar, @NotNull kv1.p<Object, Object, Boolean> pVar) {
        this.a = cVar;
        this.b = lVar;
        this.c = (Lambda) pVar;
    }

    @Override // kotlinx.coroutines.flow.c
    @Nullable
    public final Object d(@NotNull d<? super T> dVar, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) kotlinx.coroutines.flow.internal.n.a;
        Object objD = this.a.d(new DistinctFlowImpl$collect$2(this, ref$ObjectRef, dVar), eVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.l.a;
    }
}
