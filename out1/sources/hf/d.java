package hf;

import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.text.w;
import org.aomedia.avif.android.AvifDecoder;
import org.jetbrains.annotations.NotNull;
import sh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements gf.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String[] f13766a = {"ae01.alicdn.com/kf/", "ae-pic-a1.aliexpress-media.com/kf/"};

    @Override // gf.a
    public final void a(@NotNull UrlInfo urlInfo) {
        boolean zBooleanValue;
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527117818")) {
            iSurgeon.surgeon$dispatch("-1527117818", new Object[]{this, urlInfo});
            return;
        }
        StringBuilder sbI = urlInfo.i();
        if (h.g) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "603308838")) {
                String[] strArr = f13766a;
                int i10 = 0;
                while (true) {
                    if (i10 >= 2) {
                        zBooleanValue = false;
                        break;
                    }
                    String str = strArr[i10];
                    i10++;
                    if (sbI.indexOf(str) >= 0) {
                        zBooleanValue = true;
                        break;
                    }
                }
            } else {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("603308838", new Object[]{this, sbI})).booleanValue();
            }
            if (!zBooleanValue) {
                return;
            }
        }
        if (sh0.b.b) {
            RequestParams requestParamsD = urlInfo.d();
            if (requestParamsD != null && requestParamsD.U()) {
                z10 = true;
            }
            if (z10 && AvifDecoder.avifLoaded) {
                if (w.w(sbI, "_.webp")) {
                    sbI.setLength(sbI.length() - 6);
                    sbI.append("_.avif");
                    return;
                } else {
                    if (w.w(sbI, ".jpg") || w.w(sbI, ".jpeg") || w.w(sbI, ".png") || w.w(sbI, ".webp") || w.w(sbI, ".avif")) {
                        sbI.append("_.avif");
                        return;
                    }
                    return;
                }
            }
        }
        if (w.w(sbI, "_.avif")) {
            sbI.setLength(sbI.length() - 6);
            sbI.append("_.webp");
        }
        if (w.w(sbI, ".png") || w.w(sbI, ".jpeg") || w.w(sbI, ".jpg") || (w.w(sbI, ".webp") && !w.w(sbI, "_.webp"))) {
            sbI.append("_.webp");
        }
    }
}
