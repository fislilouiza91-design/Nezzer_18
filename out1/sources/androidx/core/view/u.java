package androidx.core.view;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.p002lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f1978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<y> f1979b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1980c = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lifecycle f1981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.p002lifecycle.v f1982b;

        public a(@NonNull Lifecycle lifecycle, @NonNull androidx.p002lifecycle.v vVar) {
            this.f1981a = lifecycle;
            this.f1982b = vVar;
            lifecycle.a(vVar);
        }
    }

    public u(@NonNull Runnable runnable) {
        this.f1978a = runnable;
    }

    public final void a(@NonNull final y yVar, @NonNull androidx.p002lifecycle.x xVar) {
        this.f1979b.add(yVar);
        this.f1978a.run();
        Lifecycle lifecycle = xVar.getLifecycle();
        HashMap map = this.f1980c;
        a aVar = (a) map.remove(yVar);
        if (aVar != null) {
            aVar.f1981a.c(aVar.f1982b);
            aVar.f1982b = null;
        }
        map.put(yVar, new a(lifecycle, new androidx.p002lifecycle.v() { // from class: androidx.core.view.t
            @Override // androidx.p002lifecycle.v
            public final void r(androidx.p002lifecycle.x xVar2, Lifecycle.Event event) {
                u uVar = this.f1975a;
                uVar.getClass();
                if (event == Lifecycle.Event.ON_DESTROY) {
                    uVar.c(yVar);
                }
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public final void b(@NonNull final y yVar, @NonNull androidx.p002lifecycle.x xVar, @NonNull final Lifecycle.State state) {
        Lifecycle lifecycle = xVar.getLifecycle();
        HashMap map = this.f1980c;
        a aVar = (a) map.remove(yVar);
        if (aVar != null) {
            aVar.f1981a.c(aVar.f1982b);
            aVar.f1982b = null;
        }
        map.put(yVar, new a(lifecycle, new androidx.p002lifecycle.v() { // from class: androidx.core.view.s
            @Override // androidx.p002lifecycle.v
            public final void r(androidx.p002lifecycle.x xVar2, Lifecycle.Event event) {
                u uVar = this.f1971a;
                uVar.getClass();
                Lifecycle.State state2 = state;
                Lifecycle.Event eventUpTo = Lifecycle.Event.upTo(state2);
                Runnable runnable = uVar.f1978a;
                CopyOnWriteArrayList<y> copyOnWriteArrayList = uVar.f1979b;
                y yVar2 = yVar;
                if (event == eventUpTo) {
                    copyOnWriteArrayList.add(yVar2);
                    runnable.run();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    uVar.c(yVar2);
                } else if (event == Lifecycle.Event.downFrom(state2)) {
                    copyOnWriteArrayList.remove(yVar2);
                    runnable.run();
                }
            }
        }));
    }

    public final void c(@NonNull y yVar) {
        this.f1979b.remove(yVar);
        a aVar = (a) this.f1980c.remove(yVar);
        if (aVar != null) {
            aVar.f1981a.c(aVar.f1982b);
            aVar.f1982b = null;
        }
        this.f1978a.run();
    }
}
