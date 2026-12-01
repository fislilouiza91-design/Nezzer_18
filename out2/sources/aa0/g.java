package aa0;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements com.alibaba.aliexpress.featuremanager.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ com.alibaba.aliexpress.featuremanager.p a;

    public g(com.alibaba.aliexpress.featuremanager.p pVar) {
        this.a = pVar;
    }

    public final void onInstalled(@NonNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444252819")) {
            iSurgeon.surgeon$dispatch("-1444252819", new Object[]{this, list});
            return;
        }
        if (((ArrayList) list).contains("koreaOnly")) {
            this.a.n(this);
            pm.a aVarA = pm.b.a.a();
            rm.a aVarA2 = rm.b.a.a();
            System.out.println("FeatureManagerPrefetchInit, onInstalled, aeKakaoWrapperService: " + aVarA);
            System.out.println("FeatureManagerPrefetchInit, onInstalled, aeNaverWrapperService: " + aVarA2);
        }
    }
}
