package n70;

import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.types.findsimilar.FindSimilarRouteParams;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final FragmentManager f62769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Lambda f62770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final kv1.a<String> f62771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kv1.a<String> f62772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final t70.d f62773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final kv1.a<Boolean> f62774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final t70.a f62775g;

    /* JADX WARN: Multi-variable type inference failed */
    public a(FragmentManager fragmentManager, kv1.a aVar, kv1.a aVar2, kv1.a aVar3, t70.d dVar, kv1.a aVar4) {
        t70.a aVar5 = new t70.a(null);
        this.f62769a = fragmentManager;
        this.f62770b = (Lambda) aVar;
        this.f62771c = aVar2;
        this.f62772d = aVar3;
        this.f62773e = dVar;
        this.f62774f = aVar4;
        this.f62775g = aVar5;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    public final void a() {
        FindSimilarRouteParams findSimilarRouteParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761128532")) {
            iSurgeon.surgeon$dispatch("761128532", new Object[]{this});
            return;
        }
        if (this.f62774f.invoke().booleanValue()) {
            t70.a aVar = this.f62775g;
            if (aVar.a() && (findSimilarRouteParams = (FindSimilarRouteParams) this.f62770b.invoke()) != null && e.f62787h.b(this.f62769a, findSimilarRouteParams, this.f62771c.invoke(), this.f62772d.invoke(), this.f62773e)) {
                aVar.c();
            }
        }
    }
}
