package p000if;

import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // p000if.a
    @NotNull
    public final String a(@NotNull UrlInfo urlInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478187460")) {
            return (String) iSurgeon.surgeon$dispatch("1478187460", new Object[]{this, urlInfo});
        }
        Map<String, String> mapG = urlInfo.g();
        String str = mapG == null ? null : mapG.get("ver");
        if (str == null || str.length() <= 0) {
            return CodeInputView.EMPTY_TEXT;
        }
        return "_ver_" + ((Object) str) + ((Object) urlInfo.c());
    }
}
