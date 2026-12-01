package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static TypeCheckerState a(boolean z, p pVar, e eVar, f.a aVar, int i) {
        if ((i & 4) != 0) {
            pVar = p.a;
        }
        p pVar2 = pVar;
        if ((i & 8) != 0) {
            eVar = e.a.a;
        }
        e kotlinTypePreparator = eVar;
        if ((i & 16) != 0) {
            aVar = f.a.a;
        }
        f.a kotlinTypeRefiner = aVar;
        kotlin.jvm.internal.i.f(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new TypeCheckerState(z, true, pVar2, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
