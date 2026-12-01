package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b0 extends GdmOceanNetScene<PhoneRegisterResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void b(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484993553")) {
            iSurgeon.surgeon$dispatch("484993553", new Object[]{this, map});
            return;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            putRequest((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504109879")) {
            iSurgeon.surgeon$dispatch("504109879", new Object[]{this, str});
        } else {
            putRequest("wua", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1070867343")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1070867343", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151652707")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-151652707", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956324844")) {
            iSurgeon.surgeon$dispatch("-956324844", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
