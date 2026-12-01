package la;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.facebook.m;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements du.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f14595a;

    public d(e eVar) {
        this.f14595a = eVar;
    }

    public final void error(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290320234")) {
            iSurgeon.surgeon$dispatch("-290320234", new Object[]{this, str, str2});
            return;
        }
        HashMap map = new HashMap(1);
        map.put("errorMessage", str2);
        i.g("PV_Feature_Error_Exposure", map);
        l.e("SrpTppDatasource", "addPvFeature error", new Object[0]);
        synchronized (y9.e.class) {
            y9.e.class.notify();
        }
    }

    public final void success(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942625531")) {
            iSurgeon.surgeon$dispatch("1942625531", new Object[]{this, str, str2});
            return;
        }
        l.e("SrpTppDatasource", m.c("addPvFeature success  query = ", str, " result = ", str2), new Object[0]);
        this.f14595a.f14600q = str2;
        if (TextUtils.isEmpty(str2)) {
            i.g("PV_Feature_Empty_Exposure", new HashMap());
        }
        synchronized (y9.e.class) {
            y9.e.class.notify();
        }
    }
}
