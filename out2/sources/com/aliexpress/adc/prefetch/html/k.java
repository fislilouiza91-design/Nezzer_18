package com.aliexpress.adc.prefetch.html;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.systemwebview.net.prefetch.HtmlResourcePrefetchManager;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import java.net.URLEncoder;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k a = new k();

    @JvmStatic
    @NotNull
    public static final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356634720")) {
            return (String) iSurgeon.surgeon$dispatch("-356634720", new Object[0]);
        }
        try {
            String str = j0.d.a;
            StringBuilder sb = new StringBuilder(InitSecurityBridge.BLANK_STRING);
            sb.append(str + " AliApp(AE");
            if (wa0.c.f()) {
                sb.append("-PD");
            }
            sb.append("/");
            sb.append(wa0.b.c());
            sb.append(") AE_LANG(");
            String appLanguage = LanguageUtil.getAppLanguage();
            kotlin.jvm.internal.i.e(appLanguage, "getAppLanguage()");
            sb.append(t.p(appLanguage, "_", "-"));
            sb.append(")");
            String string = sb.toString();
            kotlin.jvm.internal.i.e(string, "sb.toString()");
            return string;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            String str2 = j0.d.a;
            kotlin.jvm.internal.i.e(str2, "VALUE");
            return str2;
        }
    }

    public final void a(String str, j0.c.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595468972")) {
            iSurgeon.surgeon$dispatch("-1595468972", new Object[]{this, str, aVar});
            return;
        }
        if (AdcConfigManager.a.e("enable_add_ext_param", true)) {
            try {
                ur.c.a aVar2 = ur.c.a;
                aVar.b("x-bext", aVar2.a());
                String strD = aVar2.d(str);
                if (!TextUtils.isEmpty(strD)) {
                    aVar.b("x-reqbiz-ext", URLEncoder.encode(strD, "utf-8"));
                    aVar.b("x-reqbiz-ext-ssr", "true");
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    public final void c(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222100674")) {
            iSurgeon.surgeon$dispatch("-222100674", new Object[]{this, uri, Boolean.TRUE});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-460868681")) {
            iSurgeon2.surgeon$dispatch("-460868681", new Object[]{this, uri});
        } else {
            cr.c cVar = cr.c.a;
            cVar.c();
            String string = uri.toString();
            kotlin.jvm.internal.i.e(string, "uri.toString()");
            j0.c.a aVarD = new j0.c.a().d(string);
            try {
                if (!er.a.O(string)) {
                    k kVar = a;
                    String string2 = uri.toString();
                    kotlin.jvm.internal.i.e(string2, "uri.toString()");
                    kotlin.jvm.internal.i.e(aVarD, "builder");
                    kVar.a(string2, aVarD);
                    aVarD.b("User-Agent", b());
                    aVarD.b("Cookie", CookieManager.getInstance().getCookie(uri.toString()));
                }
                aVarD.b("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                aVarD.b("Accept-Encoding", "gzip, deflate");
                y.a.a().k = true;
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            if (er.a.R(uri)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1975966368") ? ((Boolean) iSurgeon3.surgeon$dispatch("1975966368", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_use_system_webview", true)) {
                    com.aliexpress.adc.utils.d.A("prefetch for uc not ready");
                    cVar.a("step1:addHeader-system");
                    HtmlResourcePrefetchManager.a.c(string, er.a.R(uri));
                    cVar.a("step1:prefetch-end");
                } else {
                    cVar.a("prefetch for uc ready");
                    cVar.a("step1:addHeader-uc");
                    j0.b.b().d(aVarD.a());
                    cVar.a("step1:prefetch-end");
                }
            } else {
                cVar.a("prefetch for uc ready");
                cVar.a("step1:addHeader-uc");
                j0.b.b().d(aVarD.a());
                cVar.a("step1:prefetch-end");
            }
        }
        ir.f fVarS = ir.c.a().s();
        if (fVarS != null) {
            fVarS.c(new MutableContextWrapper(com.aidc.immortal.a.a), uri);
        }
    }
}
