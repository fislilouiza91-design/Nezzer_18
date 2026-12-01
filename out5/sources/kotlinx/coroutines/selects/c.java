package kotlinx.coroutines.selects;

import kotlin.jvm.internal.p;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    @ExperimentalCoroutinesApi
    public static final void a(@NotNull h hVar, long j, @NotNull kv1.l lVar) {
        b bVar = new b(j);
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.INSTANCE;
        kotlin.jvm.internal.i.d(onTimeout$selectClause$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        p.e(3, onTimeout$selectClause$1);
        hVar.k(new h.a(bVar, onTimeout$selectClause$1, SelectKt.a, SelectKt.f, lVar, null), false);
    }
}
