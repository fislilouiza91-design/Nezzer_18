package hf;

import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.aliexpress.painter.util.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements gf.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f13762a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final p000if.c f13763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ArrayList<p000if.a> f13764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String[] f13765d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final p000if.c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-937284416") ? (p000if.c) iSurgeon.surgeon$dispatch("-937284416", new Object[]{this}) : b.f13763b;
        }
    }

    static {
        p000if.c cVar = new p000if.c();
        f13763b = cVar;
        p000if.d dVar = new p000if.d();
        ArrayList<p000if.a> arrayList = new ArrayList<>();
        arrayList.add(cVar);
        arrayList.add(dVar);
        f13764c = arrayList;
        f13765d = new String[]{"ae01.alicdn.com/kf/", "ae-pic-a1.aliexpress-media.com/kf/"};
    }

    @Override // gf.a
    public final void a(@NotNull UrlInfo urlInfo) {
        boolean zBooleanValue;
        f fVarW;
        f fVarW2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501048773")) {
            iSurgeon.surgeon$dispatch("-1501048773", new Object[]{this, urlInfo});
            return;
        }
        StringBuilder sbI = urlInfo.i();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "1193367121")) {
            String[] strArr = f13765d;
            if (strArr.length == 0) {
                zBooleanValue = false;
                break;
            }
            int length = strArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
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
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1193367121", new Object[]{this, sbI})).booleanValue();
        }
        if (zBooleanValue) {
            StringBuilder sb2 = new StringBuilder();
            for (p000if.a aVar : f13764c) {
                if (jf.b.f14232a.d()) {
                    String strL = i.l(aVar.getClass().getName(), "IUrlProcessTask - ");
                    StringBuilder sb3 = new StringBuilder("info: ");
                    sb3.append((Object) sbI);
                    sb3.append(" ,w");
                    RequestParams requestParamsD = urlInfo.d();
                    Integer numValueOf = null;
                    sb3.append(requestParamsD == null ? null : Integer.valueOf(requestParamsD.R0()));
                    sb3.append(" h");
                    RequestParams requestParamsD2 = urlInfo.d();
                    sb3.append(requestParamsD2 == null ? null : Integer.valueOf(requestParamsD2.O()));
                    sb3.append(" biz");
                    RequestParams requestParamsD3 = urlInfo.d();
                    sb3.append((Object) ((requestParamsD3 == null || (fVarW = requestParamsD3.w()) == null) ? null : fVarW.b()));
                    sb3.append(" ui");
                    RequestParams requestParamsD4 = urlInfo.d();
                    if (requestParamsD4 != null && (fVarW2 = requestParamsD4.w()) != null) {
                        numValueOf = Integer.valueOf(fVarW2.c());
                    }
                    sb3.append(numValueOf);
                    ph0.d.a(strL, sb3.toString(), new Object[0]);
                    ph0.d.a(i.l(aVar.getClass().getName(), "IUrlProcessTask - "), i.l(sb2, "before: "), new Object[0]);
                }
                try {
                    sb2.append(aVar.a(urlInfo));
                    Result.constructor-impl(sb2);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
                if (jf.b.f14232a.d()) {
                    ph0.d.a(i.l(aVar.getClass().getName(), "IUrlProcessTask - "), i.l(sb2, "after: "), new Object[0]);
                }
            }
            if (sb2.length() > 0) {
                sbI.append("_" + ((Object) sb2) + ((Object) urlInfo.c()));
            }
        }
    }
}
