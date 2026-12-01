package y9;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.page.search.repo.SearchPreFetchManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1875159600")) {
            iSurgeon.surgeon$dispatch("-1875159600", new Object[]{bundle});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "372253408")) {
            iSurgeon2.surgeon$dispatch("372253408", new Object[]{bundle, null});
        } else {
            SearchPreFetchManager.d(bundle);
        }
    }
}
