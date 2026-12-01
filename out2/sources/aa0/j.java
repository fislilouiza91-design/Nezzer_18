package aa0;

import android.app.Application;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.ugc.adapter.service.IUgcAdapterService;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements com.alibaba.aliexpress.featuremanager.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ com.alibaba.aliexpress.featuremanager.p a;

    public j(com.alibaba.aliexpress.featuremanager.p pVar) {
        this.a = pVar;
    }

    public final void onInstalled(@NonNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594650992")) {
            iSurgeon.surgeon$dispatch("594650992", new Object[]{this, list});
            return;
        }
        if (((ArrayList) list).contains("ugc")) {
            this.a.n(this);
            Application applicationA = za0.k.c().a();
            IUgcAdapterService iUgcAdapterServiceFindInFeature = UgcAdapterServiceFinder.INSTANCE.findInFeature(true);
            System.out.println("FeatureManagerPrefetchInit, onInstalled, ugcAdapterService: " + iUgcAdapterServiceFindInFeature);
            if (iUgcAdapterServiceFindInFeature != null) {
                iUgcAdapterServiceFindInFeature.initializeApplication(applicationA);
                iUgcAdapterServiceFindInFeature.getLivePreloadData();
            }
        }
    }
}
