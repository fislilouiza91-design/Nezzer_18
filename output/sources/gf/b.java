package gf;

import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gf.a
    public final void a(@NotNull UrlInfo urlInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980697405")) {
            iSurgeon.surgeon$dispatch("-980697405", new Object[]{this, urlInfo});
        } else {
            urlInfo.j();
        }
    }
}
