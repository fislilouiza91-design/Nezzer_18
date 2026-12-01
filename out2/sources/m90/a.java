package m90;

import androidx.lifecycle.Lifecycle;
import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import g90.b;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q90.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ANCContainerView a;

    @NotNull
    public final Lifecycle b;

    @NotNull
    public final TrackingFragment c;

    @NotNull
    public final CommonRecommendService d;
    public boolean e;
    public boolean f;

    @Nullable
    public d g;

    public a(@NotNull ANCContainerView aNCContainerView, @NotNull Lifecycle lifecycle, @NotNull TrackingFragment trackingFragment) {
        i.f(aNCContainerView, "ancContainerView");
        this.a = aNCContainerView;
        this.b = lifecycle;
        this.c = trackingFragment;
        this.d = new CommonRecommendService();
    }

    public final void a(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "166313432")) {
            iSurgeon.surgeon$dispatch("166313432", new Object[]{this, dVar});
        } else {
            this.g = dVar;
        }
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63373323")) {
            iSurgeon.surgeon$dispatch("63373323", new Object[]{this, str});
            return;
        }
        i.f(str, "bizType");
        if (this.e) {
            return;
        }
        this.d.r(str, this.a, this.b, this.g, this.c);
        this.e = true;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795263230")) {
            iSurgeon.surgeon$dispatch("795263230", new Object[]{this});
        } else if (this.e) {
            this.d.a();
        }
    }

    public final void d() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589617131")) {
            iSurgeon.surgeon$dispatch("589617131", new Object[]{this});
            return;
        }
        try {
            if (this.f) {
                return;
            }
            String strA = b.a.a();
            CommonRecommendService commonRecommendService = this.d;
            if (strA != null) {
                commonRecommendService.e(strA);
            }
            commonRecommendService.b(true);
            this.f = true;
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }
}
