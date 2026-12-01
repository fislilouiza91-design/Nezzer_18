package ma;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends va0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final String getCustomUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1623302792") ? (String) iSurgeon.surgeon$dispatch("-1623302792", new Object[]{this}) : super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.getCustomUrl();
    }

    public final g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1794129292") ? (g) iSurgeon.surgeon$dispatch("1794129292", new Object[]{this}) : g.f("ali_did", Uri.encode(ne.a.c(com.aidc.immortal.a.f6247a)));
    }

    public final void setCustomUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747983874")) {
            iSurgeon.surgeon$dispatch("-747983874", new Object[]{this, str});
            return;
        }
        if (str.startsWith(WVUtils.URL_SEPARATOR)) {
            str = "https:".concat(str);
        }
        super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.setCustomUrl(str);
    }
}
