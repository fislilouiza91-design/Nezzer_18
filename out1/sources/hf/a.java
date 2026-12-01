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
public final class a implements gf.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ArrayList<p000if.a> f13759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String[] f13760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String[] f13761c;

    static {
        p000if.b bVar = new p000if.b();
        p000if.e eVar = new p000if.e();
        ArrayList<p000if.a> arrayList = new ArrayList<>();
        arrayList.add(bVar);
        arrayList.add(eVar);
        f13759a = arrayList;
        f13760b = new String[]{"ae01.alicdn.com/kf/", "ae-pic-a1.aliexpress-media.com/kf/"};
        f13761c = new String[]{"filebroker-src-staging.aliexpress.com"};
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:89:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[LOOP:2: B:31:0x0071->B:91:?, LOOP_END, SYNTHETIC] */
    @Override // gf.a
    public final void a(@NotNull UrlInfo urlInfo) {
        ph0.b bVarD;
        String[] strArr;
        boolean zBooleanValue;
        int length;
        int i10;
        String str;
        f fVarW;
        f fVarW2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1714563174")) {
            iSurgeon.surgeon$dispatch("-1714563174", new Object[]{this, urlInfo});
            return;
        }
        rh0.a aVar = rh0.a.a;
        ph0.c cVarC = ph0.c.c();
        if (!aVar.c((cVarC == null || (bVarD = cVarC.d()) == null) ? null : bVarD.a())) {
            return;
        }
        StringBuilder sbI = urlInfo.i();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1827735826")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1827735826", new Object[]{this, sbI})).booleanValue();
        } else {
            String[] strArr2 = f13760b;
            if (strArr2.length == 0) {
                strArr = f13761c;
                if (strArr.length != 0) {
                    length = strArr.length;
                    i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            str = strArr[i10];
                            i10++;
                            if (sbI.indexOf(str) >= 0) {
                                zBooleanValue = true;
                            }
                        }
                    }
                }
                zBooleanValue = false;
            } else {
                int length2 = strArr2.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length2) {
                        String str2 = strArr2[i11];
                        i11++;
                        if (sbI.indexOf(str2) >= 0) {
                        }
                    } else {
                        strArr = f13761c;
                        if (strArr.length != 0) {
                            length = strArr.length;
                            i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    str = strArr[i10];
                                    i10++;
                                    if (sbI.indexOf(str) >= 0) {
                                    }
                                }
                            }
                        }
                        zBooleanValue = false;
                    }
                    zBooleanValue = true;
                }
            }
        }
        if (zBooleanValue) {
            StringBuilder sb2 = new StringBuilder();
            for (p000if.a aVar2 : f13759a) {
                if (jf.b.f14232a.d()) {
                    String strL = i.l(aVar2.getClass().getName(), "IUrlProcessTask - ");
                    StringBuilder sb3 = new StringBuilder("info: ");
                    sb3.append((Object) sbI);
                    sb3.append(" ,w");
                    RequestParams requestParamsD = urlInfo.d();
                    sb3.append(requestParamsD == null ? null : Integer.valueOf(requestParamsD.R0()));
                    sb3.append(" h");
                    RequestParams requestParamsD2 = urlInfo.d();
                    sb3.append(requestParamsD2 == null ? null : Integer.valueOf(requestParamsD2.O()));
                    sb3.append(" biz");
                    RequestParams requestParamsD3 = urlInfo.d();
                    sb3.append((Object) ((requestParamsD3 == null || (fVarW = requestParamsD3.w()) == null) ? null : fVarW.b()));
                    sb3.append(" ui");
                    RequestParams requestParamsD4 = urlInfo.d();
                    sb3.append((requestParamsD4 == null || (fVarW2 = requestParamsD4.w()) == null) ? null : Integer.valueOf(fVarW2.c()));
                    ph0.d.a(strL, sb3.toString(), new Object[0]);
                    ph0.d.a(i.l(aVar2.getClass().getName(), "IUrlProcessTask - "), i.l(sb2, "before: "), new Object[0]);
                }
                try {
                    sb2.append(aVar2.a(urlInfo));
                    Result.constructor-impl(sb2);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
                if (jf.b.f14232a.d()) {
                    ph0.d.a(i.l(aVar2.getClass().getName(), "IUrlProcessTask - "), i.l(sb2, "after: "), new Object[0]);
                }
            }
            if (sb2.length() > 0) {
                sbI.append((CharSequence) sb2);
            }
        }
    }
}
