package aa0;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements com.alibaba.aliexpress.featuremanager.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ com.alibaba.aliexpress.featuremanager.p a;

    public i(com.alibaba.aliexpress.featuremanager.p pVar) {
        this.a = pVar;
    }

    public final void onInstalled(@NonNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516639377")) {
            iSurgeon.surgeon$dispatch("-1516639377", new Object[]{this, list});
            return;
        }
        if (((ArrayList) list).contains("oidcOnly")) {
            this.a.n(this);
            com.alibaba.snsauth.user.klarna.a aVarA = com.alibaba.snsauth.user.klarna.b.a.a();
            System.out.println("FeatureManagerPrefetchInit, onInstalled, aeKlarnaWrapperService: " + aVarA);
        }
    }
}
