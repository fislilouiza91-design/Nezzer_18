package d8;

import androidx.p002lifecycle.C0250e0;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateBaseViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ld8/l;", "Lcom/aliexpress/anc/core/container/vm/j;", "a", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class l extends com.aliexpress.anc.core.container.vm.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final pt.e<List<IAncItemModel>> f12891o;

    public static final class a extends pt.e<List<? extends IAncItemModel>> {
    }

    public l() {
        this(null);
    }

    public final void p1(@NotNull List<? extends ActivateBaseViewModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2087430338")) {
            iSurgeon.surgeon$dispatch("-2087430338", new Object[]{this, list});
        } else {
            kotlin.jvm.internal.i.f(list, "queryList");
            this.f12891o.z(list, (Object) null, (Object) null);
        }
    }

    public l(Object obj) {
        a aVar = new a();
        aVar.y(false);
        aVar.A(false);
        super(new C0250e0(aVar));
        this.f12891o = aVar;
        new C0250e0();
    }
}
