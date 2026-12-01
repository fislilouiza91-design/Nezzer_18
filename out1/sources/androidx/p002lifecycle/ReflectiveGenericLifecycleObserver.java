package androidx.p002lifecycle;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f2849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClassesInfoCache.a f2850b;

    public ReflectiveGenericLifecycleObserver(w wVar) {
        this.f2849a = wVar;
        this.f2850b = ClassesInfoCache.sInstance.getInfo(wVar.getClass());
    }

    @Override // androidx.p002lifecycle.v
    public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
        HashMap map = this.f2850b.f2804a;
        List list = (List) map.get(event);
        w wVar = this.f2849a;
        ClassesInfoCache.a.a(list, xVar, event, wVar);
        ClassesInfoCache.a.a((List) map.get(Lifecycle.Event.ON_ANY), xVar, event, wVar);
    }
}
