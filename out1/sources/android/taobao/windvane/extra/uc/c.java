package android.taobao.windvane.extra.uc;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.internal.interfaces.INetworkDecider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements INetworkDecider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int chooseNetwork(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1128070681")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1128070681", new Object[]{this, str})).intValue();
        }
        return (str.startsWith("ws://") || str.startsWith("wss://") || !WVUCWebView.getUseTaobaoNetwork()) ? 0 : 2;
    }
}
