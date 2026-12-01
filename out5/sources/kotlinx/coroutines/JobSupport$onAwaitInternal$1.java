package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.n1.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class JobSupport$onAwaitInternal$1 extends FunctionReferenceImpl implements kv1.q<n1, kotlinx.coroutines.selects.i<?>, Object, kotlin.l> {
    public static final JobSupport$onAwaitInternal$1 INSTANCE = new JobSupport$onAwaitInternal$1();

    public JobSupport$onAwaitInternal$1() {
        super(3, n1.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kv1.q
    public /* bridge */ /* synthetic */ kotlin.l invoke(n1 n1Var, kotlinx.coroutines.selects.i<?> iVar, Object obj) {
        invoke2(n1Var, iVar, obj);
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull n1 n1Var, @NotNull kotlinx.coroutines.selects.i<?> iVar, @Nullable Object obj) {
        Object objP;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n1.a;
        do {
            objP = n1Var.P();
            if (!(objP instanceof d1)) {
                if (!(objP instanceof t)) {
                    objP = p1.a(objP);
                }
                iVar.b(objP);
                return;
            }
        } while (n1Var.b0(objP) < 0);
        iVar.c(n1Var.k(false, true, n1Var.new c(iVar)));
    }
}
