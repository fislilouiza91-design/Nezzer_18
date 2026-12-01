package ff;

import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.aliexpress.painter.url.urlOpt.processor.builder.ProcessorListBuilder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import jf.b;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0117a f13345a = new C0117a();

    /* JADX INFO: renamed from: ff.a$a, reason: collision with other inner class name */
    public static final class C0117a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final UrlInfo a(@NotNull RequestParams requestParams) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-447847295")) {
                return (UrlInfo) iSurgeon.surgeon$dispatch("-447847295", new Object[]{this, requestParams});
            }
            i.f(requestParams, "params");
            UrlInfo urlInfo = new UrlInfo(requestParams);
            gf.a[] aVarArrA = ProcessorListBuilder.f7962a.a(requestParams);
            if (aVarArrA != null && aVarArrA.length != 0) {
                for (gf.a aVar : aVarArrA) {
                    if (b.f14232a.d()) {
                        System.out.println((Object) ("newUrlProcess - " + ((Object) aVar.getClass().getName()) + ":  before: " + ((Object) urlInfo.i())));
                    }
                    try {
                        aVar.a(urlInfo);
                        Result.constructor-impl(l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(g.a(th2));
                    }
                    if (b.f14232a.d()) {
                        System.out.println((Object) ("newUrlProcess - " + ((Object) aVar.getClass().getName()) + ":  after: " + ((Object) urlInfo.i())));
                    }
                }
            }
            return urlInfo;
        }
    }

    @JvmStatic
    @NotNull
    public static final UrlInfo a(@NotNull RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-636622023") ? (UrlInfo) iSurgeon.surgeon$dispatch("-636622023", new Object[]{requestParams}) : f13345a.a(requestParams);
    }
}
