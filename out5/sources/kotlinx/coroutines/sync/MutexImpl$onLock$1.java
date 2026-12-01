package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.l;
import kotlinx.coroutines.selects.i;
import kotlinx.coroutines.selects.j;
import kotlinx.coroutines.sync.b.C0115b;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class MutexImpl$onLock$1 extends FunctionReferenceImpl implements q<b, i<?>, Object, l> {
    public static final MutexImpl$onLock$1 INSTANCE = new MutexImpl$onLock$1();

    public MutexImpl$onLock$1() {
        super(3, b.class, "onLockRegFunction", "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull b bVar, @NotNull i<?> iVar, @Nullable Object obj) {
        int andDecrement;
        if (obj != null) {
            bVar.getClass();
            while (Math.max(SemaphoreImpl.f.get(bVar), 0) == 0) {
                Object obj2 = b.h.get(bVar);
                if (obj2 != c.a) {
                    if (obj2 != obj) {
                        break;
                    }
                    iVar.b(c.b);
                    return;
                }
            }
        } else {
            bVar.getClass();
        }
        kotlin.jvm.internal.i.d(iVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
        b.C0115b c0115b = bVar.new C0115b((j) iVar, obj);
        do {
            bVar.getClass();
            do {
                andDecrement = SemaphoreImpl.f.getAndDecrement(bVar);
            } while (andDecrement > 1);
            if (andDecrement > 0) {
                c0115b.b(l.a);
                return;
            }
        } while (!bVar.c(c0115b));
    }

    @Override // kv1.q
    public /* bridge */ /* synthetic */ l invoke(b bVar, i<?> iVar, Object obj) {
        invoke2(bVar, iVar, obj);
        return l.a;
    }
}
