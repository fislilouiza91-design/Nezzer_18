package hp;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import as.m;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.x;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.traffic.service.ITrafficService;
import com.aliexpress.module.traffic.service.interf.IOnReportShortUrlCallback;
import com.aliexpress.service.nav.Nav;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements lr.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<String> a = r.g(new String[]{"www.aliexpress.com/p/account-legacy/index.html", "campaign.aliexpress.com/wow/gcp/app-redirect-terms/index"});

    @Override // lr.a
    public final boolean a(@NotNull Context context, @Nullable String str) {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderClearQuery;
        Uri uriBuild;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114422293")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("114422293", new Object[]{this, context, str})).booleanValue();
        }
        i.f(context, "context");
        try {
            Uri uriB = x.b(str);
            if (y.A(r.i(new String[]{"https://www.aliexpress.com/", "https://www.aliexpress.com"}), (uriB == null || (builderBuildUpon = uriB.buildUpon()) == null || (builderClearQuery = builderBuildUpon.clearQuery()) == null || (uriBuild = builderClearQuery.build()) == null) ? null : uriBuild.toString())) {
                Nav.d(context).D(268468224).z(str);
                return true;
            }
            Result.constructor-impl(l.a);
            return false;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f6 A[Catch: all -> 0x020d, TryCatch #5 {all -> 0x020d, blocks: (B:80:0x01f0, B:82:0x01f6, B:85:0x01fb, B:87:0x0205, B:91:0x0216, B:90:0x020f), top: B:119:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x022a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0237  */
    @Override // lr.a
    public final boolean b(@NotNull Context context, @NotNull String str, @Nullable String str2, @Nullable m mVar) {
        boolean zBooleanValue;
        boolean zF;
        char c;
        boolean zBooleanValue2;
        ISurgeon iSurgeon;
        boolean zBooleanValue3;
        ISurgeon iSurgeon2;
        Context baseContext = context;
        boolean zBooleanValue4 = true;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1561093017")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("1561093017", new Object[]{this, baseContext, str, str2, mVar})).booleanValue();
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-73057359")) {
            baseContext = (Context) iSurgeon4.surgeon$dispatch("-73057359", new Object[]{this, baseContext});
        } else if (baseContext instanceof MutableContextWrapper) {
            baseContext = ((MutableContextWrapper) baseContext).getBaseContext();
            i.e(baseContext, "context.baseContext");
        }
        Context context2 = baseContext;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-488784123")) {
            zBooleanValue4 = ((Boolean) iSurgeon5.surgeon$dispatch("-488784123", new Object[]{this, context2, str, str2})).booleanValue();
        } else if (a(context2, str)) {
            d.s("WebviewInterceptor hit home route, url=".concat(str));
        } else {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1568017612")) {
                zBooleanValue = ((Boolean) iSurgeon6.surgeon$dispatch("-1568017612", new Object[]{this, str})).booleanValue();
            } else if (str.length() == 0) {
                zBooleanValue = false;
            } else {
                try {
                    if (i.a(x.b(str).getQueryParameter("adc_disable_nav"), "true")) {
                        zBooleanValue = true;
                    } else {
                        Result.constructor-impl(l.a);
                        zBooleanValue = false;
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            if (zBooleanValue) {
                d.s("WebviewInterceptor nav disabled, url=".concat(str));
            } else {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-333765017")) {
                    zF = ((Boolean) iSurgeon7.surgeon$dispatch("-333765017", new Object[]{this, str})).booleanValue();
                } else {
                    try {
                        zF = er.a.F(str);
                    } catch (Throwable th2) {
                        Result.constructor-impl(g.a(th2));
                        zF = false;
                    }
                }
                if (zF) {
                    d.s("WebviewInterceptor hit offline url, url=".concat(str));
                } else {
                    ISurgeon iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "660273313")) {
                        zBooleanValue2 = ((Boolean) iSurgeon8.surgeon$dispatch("660273313", new Object[]{this, str2, str})).booleanValue();
                    } else {
                        if (str2 == null || str2.length() == 0) {
                            c = 2;
                        } else {
                            try {
                                List<String> listJ = AdcConfigManager.a.j("intercept_black_path_list", a);
                                if (listJ.isEmpty()) {
                                    zBooleanValue2 = false;
                                } else {
                                    Uri uriB = x.b(str2);
                                    String host = uriB.getHost();
                                    String path = uriB.getPath();
                                    if (TextUtils.isEmpty(host) || TextUtils.isEmpty(path)) {
                                        c = 2;
                                    } else {
                                        c = 2;
                                        try {
                                            if (listJ.contains(host + path)) {
                                                d.s("WebviewInterceptor hit blacklist, currentUrl=" + str2 + ", url=" + str);
                                                zBooleanValue2 = true;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            Result.constructor-impl(g.a(th));
                                        }
                                    }
                                    Result.constructor-impl(l.a);
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c = 2;
                            }
                            if (!zBooleanValue2) {
                                iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "307209929")) {
                                    Object[] objArr = new Object[3];
                                    objArr[0] = this;
                                    objArr[1] = context2;
                                    objArr[c] = str;
                                    zBooleanValue3 = ((Boolean) iSurgeon.surgeon$dispatch("307209929", objArr)).booleanValue();
                                } else if (AdcConfigManager.a.e("enable_short_link_report", true)) {
                                    try {
                                        if (eu0.g.a(str) || !(context2 instanceof AppCompatActivity)) {
                                            zBooleanValue3 = false;
                                        } else {
                                            ITrafficService serviceInstance = c.getServiceInstance(ITrafficService.class);
                                            if (serviceInstance != null) {
                                                serviceInstance.reportShortUrl((Activity) context2, str, true, (IOnReportShortUrlCallback) null);
                                            } else {
                                                d.s("WebviewInterceptor short link service unavailable, url=".concat(str));
                                            }
                                            d.s("WebviewInterceptor handled short link, url=".concat(str));
                                            zBooleanValue3 = true;
                                        }
                                    } catch (Throwable th5) {
                                        Result.constructor-impl(g.a(th5));
                                    }
                                } else {
                                    zBooleanValue3 = false;
                                }
                                if (!zBooleanValue3) {
                                    iSurgeon2 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon2, "315261233")) {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[0] = this;
                                        objArr2[1] = context2;
                                        objArr2[c] = str;
                                        zBooleanValue4 = ((Boolean) iSurgeon2.surgeon$dispatch("315261233", objArr2)).booleanValue();
                                    } else {
                                        try {
                                            String str3 = xa0.a.a;
                                            i.e(str3, "D_ALIEXPRESS_URL");
                                            String strP = t.p(str, str3, InitSecurityBridge.BLANK_STRING);
                                            String str4 = xa0.a.c;
                                            i.e(str4, "D_ALIEXPRESSS_URL");
                                            String strP2 = t.p(strP, str4, InitSecurityBridge.BLANK_STRING);
                                            Nav.d(context2).z(strP2);
                                            d.s("WebviewInterceptor default nav, url=" + str + ", jumpUrl=" + strP2);
                                        } catch (Throwable th6) {
                                            Result.constructor-impl(g.a(th6));
                                            d.s("WebviewInterceptor handleDefaultNav fallback, url=".concat(str));
                                            zBooleanValue4 = false;
                                        }
                                    }
                                }
                            }
                        }
                        zBooleanValue2 = false;
                        if (!zBooleanValue2) {
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "307209929")) {
                                Object[] objArr3 = new Object[3];
                                objArr3[0] = this;
                                objArr3[1] = context2;
                                objArr3[c] = str;
                                zBooleanValue3 = ((Boolean) iSurgeon.surgeon$dispatch("307209929", objArr3)).booleanValue();
                            } else if (AdcConfigManager.a.e("enable_short_link_report", true)) {
                                zBooleanValue3 = false;
                            } else if (eu0.g.a(str)) {
                                zBooleanValue3 = false;
                            } else {
                                zBooleanValue3 = false;
                            }
                            if (!zBooleanValue3) {
                                iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "315261233")) {
                                    Object[] objArr4 = new Object[3];
                                    objArr4[0] = this;
                                    objArr4[1] = context2;
                                    objArr4[c] = str;
                                    zBooleanValue4 = ((Boolean) iSurgeon2.surgeon$dispatch("315261233", objArr4)).booleanValue();
                                } else {
                                    String str5 = xa0.a.a;
                                    i.e(str5, "D_ALIEXPRESS_URL");
                                    String strP3 = t.p(str, str5, InitSecurityBridge.BLANK_STRING);
                                    String str6 = xa0.a.c;
                                    i.e(str6, "D_ALIEXPRESSS_URL");
                                    String strP4 = t.p(strP3, str6, InitSecurityBridge.BLANK_STRING);
                                    Nav.d(context2).z(strP4);
                                    d.s("WebviewInterceptor default nav, url=" + str + ", jumpUrl=" + strP4);
                                }
                            }
                        }
                    }
                    c = 2;
                    if (!zBooleanValue2) {
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "307209929")) {
                            Object[] objArr5 = new Object[3];
                            objArr5[0] = this;
                            objArr5[1] = context2;
                            objArr5[c] = str;
                            zBooleanValue3 = ((Boolean) iSurgeon.surgeon$dispatch("307209929", objArr5)).booleanValue();
                        } else if (AdcConfigManager.a.e("enable_short_link_report", true)) {
                            zBooleanValue3 = false;
                        } else if (eu0.g.a(str)) {
                            zBooleanValue3 = false;
                        } else {
                            zBooleanValue3 = false;
                        }
                        if (!zBooleanValue3) {
                            iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "315261233")) {
                                Object[] objArr6 = new Object[3];
                                objArr6[0] = this;
                                objArr6[1] = context2;
                                objArr6[c] = str;
                                zBooleanValue4 = ((Boolean) iSurgeon2.surgeon$dispatch("315261233", objArr6)).booleanValue();
                            } else {
                                String str7 = xa0.a.a;
                                i.e(str7, "D_ALIEXPRESS_URL");
                                String strP5 = t.p(str, str7, InitSecurityBridge.BLANK_STRING);
                                String str8 = xa0.a.c;
                                i.e(str8, "D_ALIEXPRESSS_URL");
                                String strP6 = t.p(strP5, str8, InitSecurityBridge.BLANK_STRING);
                                Nav.d(context2).z(strP6);
                                d.s("WebviewInterceptor default nav, url=" + str + ", jumpUrl=" + strP6);
                            }
                        }
                    }
                }
            }
            zBooleanValue4 = false;
        }
        if (!zBooleanValue4 && mVar != null) {
            try {
                m.c(mVar, "redirect_url", str);
                Result.constructor-impl(l.a);
            } catch (Throwable th7) {
                Result.constructor-impl(g.a(th7));
            }
        }
        return zBooleanValue4;
    }
}
