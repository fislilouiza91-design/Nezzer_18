package p000if;

import android.text.TextUtils;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // p000if.a
    @NotNull
    public final String a(@NotNull UrlInfo urlInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815834115")) {
            return (String) iSurgeon.surgeon$dispatch("-815834115", new Object[]{this, urlInfo});
        }
        String str = (".jpg".equals(urlInfo.c()) || ".jpeg".equals(urlInfo.c())) ? "q75" : CodeInputView.EMPTY_TEXT;
        try {
            if (ImageRateUtil.b(ImageRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("source_url", urlInfo.o());
                map.put("quality", str);
                RequestParams requestParamsD = urlInfo.d();
                String strJ0 = null;
                if (TextUtils.isEmpty(requestParamsD == null ? null : requestParamsD.j0())) {
                    strJ0 = "null";
                } else {
                    RequestParams requestParamsD2 = urlInfo.d();
                    if (requestParamsD2 != null) {
                        strJ0 = requestParamsD2.j0();
                    }
                }
                map.put("page", strJ0);
                g.n().r("IMAGE_QUALITY_PARAM", map);
            }
            Result.constructor-impl(l.a);
            return str;
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
            return str;
        }
    }
}
