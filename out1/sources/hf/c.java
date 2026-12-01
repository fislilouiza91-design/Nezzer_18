package hf;

import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements gf.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gf.a
    public final void a(@NotNull UrlInfo urlInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1354806306")) {
            iSurgeon.surgeon$dispatch("-1354806306", new Object[]{this, urlInfo});
            return;
        }
        jf.a aVarE = jf.a.e();
        if (aVarE == null) {
            return;
        }
        aVarE.a(urlInfo);
    }
}
