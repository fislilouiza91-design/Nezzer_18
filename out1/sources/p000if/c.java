package p000if;

import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import sh0.h;
import we.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // p000if.a
    @NotNull
    public final String a(@NotNull UrlInfo urlInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1564152709")) {
            return (String) iSurgeon.surgeon$dispatch("-1564152709", new Object[]{this, urlInfo});
        }
        int iB = b(urlInfo);
        if (iB <= 0) {
            return iB == Integer.MIN_VALUE ? "220x10000" : CodeInputView.EMPTY_TEXT;
        }
        urlInfo.n(iB);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iB);
        sb2.append('x');
        sb2.append(iB);
        return sb2.toString();
    }

    public final int b(@NotNull UrlInfo urlInfo) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367036935")) {
            return ((Integer) iSurgeon.surgeon$dispatch("367036935", new Object[]{this, urlInfo})).intValue();
        }
        i.f(urlInfo, "urlInfo");
        RequestParams requestParamsD = urlInfo.d();
        if (requestParamsD != null) {
            if (requestParamsD.R0() > 0 && requestParamsD.O() > 0) {
                float fR0 = requestParamsD.R0() / requestParamsD.O();
                float f10 = h.m;
                if (fR0 < 1.0f / f10 || fR0 > f10) {
                    requestParamsD.d0(true);
                }
            }
            if (requestParamsD.X()) {
                return Integer.MIN_VALUE;
            }
            int iMax = (requestParamsD.w() == null || requestParamsD.w().c() <= 0) ? Math.max(requestParamsD.R0(), requestParamsD.O()) : requestParamsD.w().c();
            if (iMax < 1 && (requestParamsD.R0() < 1 || requestParamsD.O() < 1)) {
                iMax = b.f16768p;
            }
            if (iMax != 0) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "521203354")) {
                    return ((Integer) iSurgeon2.surgeon$dispatch("521203354", new Object[]{this, Integer.valueOf(iMax)})).intValue();
                }
                int[] iArrB = UrlInfo.f7950i.b();
                int length = iArrB.length;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = iArrB[i10];
                    i10++;
                    if (iMax <= i12) {
                        break;
                    }
                    i11++;
                }
                return UrlInfo.f7950i.a()[i11];
            }
        }
        return 0;
    }
}
