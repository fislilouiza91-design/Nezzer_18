package kotlin.coroutines;

import kotlin.jvm.internal.i;
import kv1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class g implements p {
    @Override // kv1.p
    public final Object invoke(Object obj, Object obj2) {
        h acc = (h) obj;
        h.a element = (h.a) obj2;
        i.f(acc, "acc");
        i.f(element, "element");
        h hVarMinusKey = acc.minusKey(element.getKey());
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (hVarMinusKey == emptyCoroutineContext) {
            return element;
        }
        f.a aVar = f.a.a;
        f fVar = (f) hVarMinusKey.get(aVar);
        if (fVar == null) {
            return new CombinedContext(hVarMinusKey, element);
        }
        h hVarMinusKey2 = hVarMinusKey.minusKey(aVar);
        return hVarMinusKey2 == emptyCoroutineContext ? new CombinedContext(element, fVar) : new CombinedContext(new CombinedContext(hVarMinusKey2, element), fVar);
    }
}
