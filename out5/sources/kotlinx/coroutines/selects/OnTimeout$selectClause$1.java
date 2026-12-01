package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.m0;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements q<b, i<?>, Object, kotlin.l> {
    public static final OnTimeout$selectClause$1 INSTANCE = new OnTimeout$selectClause$1();

    public OnTimeout$selectClause$1() {
        super(3, b.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kv1.q
    public /* bridge */ /* synthetic */ kotlin.l invoke(b bVar, i<?> iVar, Object obj) {
        invoke2(bVar, iVar, obj);
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull b bVar, @NotNull i<?> iVar, @Nullable Object obj) {
        long j = bVar.a;
        if (j <= 0) {
            iVar.b(kotlin.l.a);
            return;
        }
        a aVar = new a(iVar, bVar);
        kotlin.jvm.internal.i.d(iVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        kotlin.coroutines.h context = iVar.getContext();
        iVar.c(m0.b(context).z(j, aVar, context));
    }
}
