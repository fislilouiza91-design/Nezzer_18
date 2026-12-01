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

    @NotNull
    public final FragmentManager a;

    @NotNull
    public final Lambda b;

    @NotNull
    public final kv1.a<String> c;

    @NotNull
    public final kv1.a<String> d;

    @Nullable
    public final t70.d e;

    @NotNull
    public final kv1.a<Boolean> f;

    @NotNull
    public final t70.a g;

    public a(FragmentManager fragmentManager, kv1.a aVar, kv1.a aVar2, kv1.a aVar3, t70.d dVar, kv1.a aVar4) {
        t70.a aVar5 = new t70.a(null);
        this.a = fragmentManager;
        this.b = (Lambda) aVar;
        this.c = aVar2;
        this.d = aVar3;
        this.e = dVar;
        this.f = aVar4;
        this.g = aVar5;
    }

    public final void a() {
        FindSimilarRouteParams findSimilarRouteParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761128532")) {
            iSurgeon.surgeon$dispatch("761128532", new Object[]{this});
            return;
        }
        if (((Boolean) this.f.invoke()).booleanValue()) {
            t70.a aVar = this.g;
            if (aVar.a() && (findSimilarRouteParams = (FindSimilarRouteParams) this.b.invoke()) != null && e.h.b(this.a, findSimilarRouteParams, (String) this.c.invoke(), (String) this.d.invoke(), this.e)) {
                aVar.c();
            }
        }
    }
}
