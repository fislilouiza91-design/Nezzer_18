package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class CoroutineContextKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final kotlin.coroutines.h a(kotlin.coroutines.h hVar, kotlin.coroutines.h hVar2, final boolean z) {
        Boolean bool = Boolean.FALSE;
        CoroutineContextKt$hasCopyableElements$1 coroutineContextKt$hasCopyableElements$1 = CoroutineContextKt$hasCopyableElements$1.INSTANCE;
        boolean zBooleanValue = ((Boolean) hVar.fold(bool, coroutineContextKt$hasCopyableElements$1)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) hVar2.fold(bool, coroutineContextKt$hasCopyableElements$1)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return hVar.plus(hVar2);
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = hVar2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlin.coroutines.h hVar3 = (kotlin.coroutines.h) hVar.fold(emptyCoroutineContext, new kv1.p<kotlin.coroutines.h, kotlin.coroutines.h.a, kotlin.coroutines.h>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$folded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [T, kotlin.coroutines.h] */
            @Override // kv1.p
            @NotNull
            public final kotlin.coroutines.h invoke(@NotNull kotlin.coroutines.h hVar4, @NotNull kotlin.coroutines.h.a aVar) {
                if (!(aVar instanceof x)) {
                    return hVar4.plus(aVar);
                }
                if (ref$ObjectRef.element.get(aVar.getKey()) != null) {
                    Ref$ObjectRef<kotlin.coroutines.h> ref$ObjectRef2 = ref$ObjectRef;
                    ref$ObjectRef2.element = ref$ObjectRef2.element.minusKey(aVar.getKey());
                    return hVar4.plus(((x) aVar).G());
                }
                x xVarA = (x) aVar;
                if (z) {
                    xVarA = xVarA.A();
                }
                return hVar4.plus(xVarA);
            }
        });
        if (zBooleanValue2) {
            ref$ObjectRef.element = ((kotlin.coroutines.h) ref$ObjectRef.element).fold(emptyCoroutineContext, new kv1.p<kotlin.coroutines.h, kotlin.coroutines.h.a, kotlin.coroutines.h>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$1
                @Override // kv1.p
                @NotNull
                public final kotlin.coroutines.h invoke(@NotNull kotlin.coroutines.h hVar4, @NotNull kotlin.coroutines.h.a aVar) {
                    return aVar instanceof x ? hVar4.plus(((x) aVar).A()) : hVar4.plus(aVar);
                }
            });
        }
        return hVar3.plus((kotlin.coroutines.h) ref$ObjectRef.element);
    }

    @InternalCoroutinesApi
    @NotNull
    public static final kotlin.coroutines.h b(@NotNull kotlin.coroutines.h hVar, @NotNull kotlin.coroutines.h hVar2) {
        return !((Boolean) hVar2.fold(Boolean.FALSE, CoroutineContextKt$hasCopyableElements$1.INSTANCE)).booleanValue() ? hVar.plus(hVar2) : a(hVar, hVar2, false);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final kotlin.coroutines.h c(@NotNull e0 e0Var, @NotNull kotlin.coroutines.h hVar) {
        kotlin.coroutines.h hVarA = a(e0Var.z(), hVar, true);
        ax1.b bVar = q0.a;
        return (hVarA == bVar || hVarA.get(kotlin.coroutines.f.a.a) != null) ? hVarA : hVarA.plus(bVar);
    }

    @Nullable
    public static final f2<?> d(@NotNull kotlin.coroutines.e<?> eVar, @NotNull kotlin.coroutines.h hVar, @Nullable Object obj) {
        f2<?> f2Var = null;
        if ((eVar instanceof gv1.b) && hVar.get(g2.a) != null) {
            gv1.b callerFrame = (gv1.b) eVar;
            while (!(callerFrame instanceof n0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof f2) {
                    f2Var = (f2) callerFrame;
                    break;
                }
            }
            if (f2Var != null) {
                f2Var.j0(hVar, obj);
            }
        }
        return f2Var;
    }
}
