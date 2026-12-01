package hw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$fetchShadingOnVisible$1;
import com.aliexpress.module.search.service.ISearchService;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // hw.g
    public final void a(@NotNull SearchBarModule$fetchShadingOnVisible$1 searchBarModule$fetchShadingOnVisible$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515778561")) {
            iSurgeon.surgeon$dispatch("-515778561", new Object[]{this, "index", Boolean.TRUE, searchBarModule$fetchShadingOnVisible$1});
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("osf", "index");
            linkedHashMap.put("isNewHome", "true");
            ISearchService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ISearchService.class);
            if (serviceInstance != null) {
                serviceInstance.getSearchShadding(linkedHashMap, new a(searchBarModule$fetchShadingOnVisible$1));
                return;
            }
            if (vw.e.a.f()) {
                System.out.println((Object) "ShadingRequest: ISearchService unavailable, fetchShading aborted");
            }
            searchBarModule$fetchShadingOnVisible$1.invoke((Object) null, new IllegalStateException("ISearchService not available via RipperService"));
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("fetchShading threw: "), new StringBuilder("ShadingRequest: ")));
            }
            searchBarModule$fetchShadingOnVisible$1.invoke((Object) null, th);
        }
    }
}
