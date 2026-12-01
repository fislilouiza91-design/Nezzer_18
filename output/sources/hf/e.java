package hf;

import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements gf.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gf.a
    public final void a(@NotNull UrlInfo urlInfo) {
        StringBuilder sbI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514493453")) {
            iSurgeon.surgeon$dispatch("1514493453", new Object[]{this, urlInfo});
            return;
        }
        String strE = urlInfo.e();
        if (strE == null || (sbI = urlInfo.i()) == null) {
            return;
        }
        sbI.append(strE);
    }
}
