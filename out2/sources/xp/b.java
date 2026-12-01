package xp;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.config.e;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.x;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.k;
import java.util.Arrays;
import java.util.Locale;
import jq.c;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    public /* synthetic */ b() {
        this(InitSecurityBridge.BLANK_STRING);
    }

    @NotNull
    public final String a(@NotNull c cVar) {
        JSONObject jSONObjectB;
        lq.a aVarE;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112400078")) {
            return (String) iSurgeon.surgeon$dispatch("1112400078", new Object[]{this, cVar});
        }
        i.f(cVar, "appController");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-245639515")) {
            jSONObjectB = (JSONObject) iSurgeon2.surgeon$dispatch("-245639515", new Object[]{this, cVar});
        } else {
            jSONObjectB = a.b(cVar);
            AdcAppInfoBean adcAppInfoBeanE = cVar.e();
            jSONObjectB.put("manifestUrl", adcAppInfoBeanE != null ? adcAppInfoBeanE.getManifestUrl() : null);
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("window.__pha_environment__=", jSONObjectB.toJSONString(), ";");
        sbA.append(vp.a.a.b());
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        try {
            if (k.a()) {
                sbA.append("Object.defineProperties(screen,{width:{value:" + com.aliexpress.service.utils.a.v(com.aliexpress.service.utils.a.i(baseInitApplication), baseInitApplication) + ",writable:!0}});");
            }
            AdcAppInfoBean adcAppInfoBeanE2 = cVar.e();
            sbA.append("document.documentElement.style.setProperty('--safe-area-inset-top', '");
            float navigationBarHeight = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            sbA.append(adcAppInfoBeanE2 != null ? Integer.valueOf(adcAppInfoBeanE2.getSafeAreaInsetTop()) : Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
            sbA.append("px');");
            sbA.append("document.documentElement.style.setProperty('--safe-area-inset-left', '0px');");
            sbA.append("document.documentElement.style.setProperty('--safe-area-inset-right', '0px');");
            sbA.append("document.documentElement.style.setProperty('--safe-area-inset-bottom', '");
            sbA.append(jSONObjectB.get("safeAreaInsetBottom"));
            sbA.append("px');");
            Locale locale = Locale.getDefault();
            if (adcAppInfoBeanE2 != null) {
                navigationBarHeight = adcAppInfoBeanE2.getNavigationBarHeight();
            }
            sbA.append(String.format(locale, "document.documentElement.style.setProperty('--navigation-bar-height', '%.5fvw');", Arrays.copyOf(new Object[]{Float.valueOf(com.aliexpress.adc.utils.i.r(navigationBarHeight))}, 1)));
            sbA.append(com.aliexpress.adc.utils.a.a());
            Result.constructor-impl(sbA);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        sbA.append(ir.c.a().b().b());
        sbA.append(";");
        AdcAppInfoBean adcAppInfoBeanE3 = cVar.e();
        Uri originUri = adcAppInfoBeanE3 != null ? adcAppInfoBeanE3.getOriginUri() : null;
        if (originUri != null && e.d.y(originUri)) {
            z = true;
        }
        d.e("AdcInjectJsProvider inject enableSnapshotV2 = " + z);
        sbA.append("adc.config.enableSnapshotV2=" + z + ';');
        if (AdcConfigManager.a.e("enable_dev_tools", true) && (aVarE = ir.c.a().e()) != null && aVarE.f()) {
            String strC = aVarE.c();
            i.e(strC, "devTools.backEndJs");
            sbA.append(strC);
        }
        String string = sbA.toString();
        i.e(string, "injectJS.toString()");
        return string;
    }

    @NotNull
    public final String b(@NotNull String str) {
        lq.a aVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096097378")) {
            return (String) iSurgeon.surgeon$dispatch("-1096097378", new Object[]{this, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1965031594")) {
            return (String) iSurgeon2.surgeon$dispatch("-1965031594", new Object[]{this, str});
        }
        JSONObject jSONObjectC = a.c(str);
        StringBuilder sbA = androidx.appcompat.view.a.a("window.__pha_environment__=", jSONObjectC.toJSONString(), ";");
        sbA.append(vp.a.a.b());
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        String str2 = this.a;
        if (str2.length() > 0) {
            sbA.append(str2);
            sbA.append(";");
        }
        try {
            if (k.a()) {
                sbA.append("Object.defineProperties(screen,{width:{value:" + com.aliexpress.service.utils.a.v(com.aliexpress.service.utils.a.i(baseInitApplication), baseInitApplication) + ",writable:!0}});");
            }
            Uri uriB = x.b(str);
            sbA.append("document.documentElement.style.setProperty('--safe-area-inset-top', '");
            sbA.append(er.a.n(uriB));
            sbA.append("px');");
            sbA.append("document.documentElement.style.setProperty('--safe-area-inset-left', '0px');");
            sbA.append("document.documentElement.style.setProperty('--safe-area-inset-right', '0px');");
            sbA.append("document.documentElement.style.setProperty('--safe-area-inset-bottom', '");
            sbA.append(jSONObjectC.get("safeAreaInsetBottom"));
            sbA.append("px');");
            sbA.append(String.format(Locale.getDefault(), "document.documentElement.style.setProperty('--navigation-bar-height', '%.5fvw');", Arrays.copyOf(new Object[]{Float.valueOf(com.aliexpress.adc.utils.i.r(er.a.l(str)))}, 1)));
            sbA.append(ir.c.a().b().b());
            sbA.append(";");
            boolean zY = e.d.y(uriB);
            d.e("AdcInjectJsProvider inject enableSnapshotV2 = " + zY);
            sbA.append("adc.config.enableSnapshotV2=" + zY + ';');
            sbA.append(com.aliexpress.adc.utils.a.a());
            Result.constructor-impl(sbA);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        if (AdcConfigManager.a.e("enable_dev_tools", true) && (aVarE = ir.c.a().e()) != null && aVarE.f()) {
            String strC = aVarE.c();
            i.e(strC, "devTools.backEndJs");
            sbA.append(strC);
        }
        String string = sbA.toString();
        i.e(string, "injectJS.toString()");
        return string;
    }

    public b(@NotNull String str) {
        this.a = str;
    }
}
