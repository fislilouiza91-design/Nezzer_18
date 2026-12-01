package g8;

import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import ke.i;
import kotlin.Result;
import kotlin.g;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ActivateSearchBarLayoutV2.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AESearchView f13588a;

    public c(AESearchView aESearchView) {
        this.f13588a = aESearchView;
    }

    @Override // com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659572929")) {
            iSurgeon.surgeon$dispatch("-659572929", new Object[]{this});
            return;
        }
        try {
            AESearchView.access$submitQuery(this.f13588a);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("spm-cnt", "a1z65.search.searchbar");
            i.F("Search", "Search_Click", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }
}
