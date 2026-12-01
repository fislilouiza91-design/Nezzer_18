package p000if;

import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import ph0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // p000if.a
    @NotNull
    public final String a(@NotNull UrlInfo urlInfo) {
        ph0.b bVarD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850502734")) {
            return (String) iSurgeon.surgeon$dispatch("-1850502734", new Object[]{this, urlInfo});
        }
        c cVarC = c.c();
        String strA = (cVarC == null || (bVarD = cVarC.d()) == null) ? null : bVarD.a();
        Map<String, String> mapG = urlInfo.g();
        if (!i.a(mapG != null ? mapG.get("has_lang") : null, "1") || strA == null || strA.length() <= 0) {
            return CodeInputView.EMPTY_TEXT;
        }
        return "_" + ((Object) strA) + ((Object) urlInfo.c());
    }
}
