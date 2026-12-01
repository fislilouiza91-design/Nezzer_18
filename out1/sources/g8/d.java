package g8;

import android.view.View;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.Nullable;
import xa.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements ActivateSearchBarLayoutV2.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AESearchView f13589a;

    public d(AESearchView aESearchView) {
        this.f13589a = aESearchView;
    }

    @Override // com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2.a
    public final void a(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342524645")) {
            iSurgeon.surgeon$dispatch("342524645", new Object[]{this, view});
            return;
        }
        AESearchView aESearchView = this.f13589a;
        try {
            g.h(aESearchView.getContext());
            AESearchView.access$trackImageSearchBtnClick(aESearchView);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
