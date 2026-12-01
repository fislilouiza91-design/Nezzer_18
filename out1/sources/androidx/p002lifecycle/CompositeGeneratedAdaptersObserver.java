package androidx.p002lifecycle;

import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;", "Landroidx/lifecycle/v;", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CompositeGeneratedAdaptersObserver implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final n[] f2808a;

    public CompositeGeneratedAdaptersObserver(@NotNull n[] nVarArr) {
        this.f2808a = nVarArr;
    }

    @Override // androidx.p002lifecycle.v
    public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        new HashMap();
        n[] nVarArr = this.f2808a;
        for (n nVar : nVarArr) {
            nVar.a();
        }
        for (n nVar2 : nVarArr) {
            nVar2.a();
        }
    }
}
