package vb0;

import com.ahe.jscore.sdk.env.IEnvAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.component.ahe.jscore.uniapi.device.AHEUniAPIDevice;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements IEnvAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, Object> getCustomEnv() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1162149451")) {
            return (Map) iSurgeon.surgeon$dispatch("1162149451", new Object[]{this});
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(AHEUniAPIDevice.INSTANCE.a());
        String appLanguage = LanguageUtil.getAppLanguage();
        i.e(appLanguage, "getAppLanguage()");
        linkedHashMap.put("lang", appLanguage);
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        linkedHashMap.put("country", strG);
        String appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
        i.e(appCurrencyCode, "getAppCurrencyCode()");
        linkedHashMap.put("currency", appCurrencyCode);
        linkedHashMap.put("direction", com.aliexpress.service.utils.a.p(baseInitApplication) ? "rtl" : "ltr");
        String id = TimeZone.getDefault().getID();
        i.e(id, "getDefault().id");
        linkedHashMap.put("timeZone", id);
        linkedHashMap.put("isRTL", com.aliexpress.service.utils.a.p(baseInitApplication) ? "1" : "0");
        String strFindLocale = Env.findLocale();
        i.e(strFindLocale, "findLocale()");
        linkedHashMap.put("locale", strFindLocale);
        return linkedHashMap;
    }
}
