package mb;

import androidx.p002lifecycle.C0250e0;
import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.l;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final CommonRecommendService f14702o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final pt.b<IAncItemModel> f14703p;

    /* JADX INFO: renamed from: mb.a$a, reason: collision with other inner class name */
    public static final class C0161a extends pt.b<IAncItemModel> {
    }

    public a(CommonRecommendService commonRecommendService) {
        C0161a c0161a = new C0161a();
        c0161a.y(false);
        c0161a.A(false);
        super(new C0250e0(c0161a));
        this.f14702o = commonRecommendService;
        this.f14703p = c0161a;
    }

    public final void A(@Nullable l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991741714")) {
            iSurgeon.surgeon$dispatch("-1991741714", new Object[]{this, aVar});
            return;
        }
        super.A(aVar);
        CommonRecommendService commonRecommendService = this.f14702o;
        if (commonRecommendService != null) {
            commonRecommendService.a();
        }
    }

    @NotNull
    public final pt.b<IAncItemModel> p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1501964664") ? (pt.b) iSurgeon.surgeon$dispatch("-1501964664", new Object[]{this}) : this.f14703p;
    }
}
