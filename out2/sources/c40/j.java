package c40;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    public static Object a(String str, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747194718")) {
            return iSurgeon.surgeon$dispatch("747194718", new Object[]{str, eVar});
        }
        ((IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class)).startPreRender(str, "pop", null);
        return null;
    }

    public static Object b(String str, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1840514790")) {
            return iSurgeon.surgeon$dispatch("-1840514790", new Object[]{str, eVar});
        }
        kotlin.jvm.internal.i.f(str, "$url");
        ((IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class)).startPreRender(str, "pop", null);
        return null;
    }

    public final boolean c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418930372")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1418930372", new Object[]{this, str})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "target_url_regex", ".*gcp\\/300000544\\/.*");
        if (config != null && !w.E(config)) {
            String strB = PopLayer.m().b(PopLayer.m().r());
            if (strB == null || w.E(strB)) {
                return d(str, config);
            }
            if (d(str, config) && !d(strB, str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718331292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1718331292", new Object[]{this, str, str2})).booleanValue();
        }
        if (str != null) {
            try {
                if (!w.E(str) && str2 != null && !w.E(str2)) {
                    Pattern patternCompile = Pattern.compile(str2);
                    kotlin.jvm.internal.i.e(patternCompile, "compile(regex)");
                    Matcher matcher = patternCompile.matcher(str);
                    kotlin.jvm.internal.i.e(matcher, "pattern.matcher(input)");
                    return matcher.matches();
                }
            } catch (Exception e) {
                l.a("PrerenderTargetPage_isUrlMatched", e);
            }
        }
        return false;
    }

    public final void e(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359962564")) {
            iSurgeon.surgeon$dispatch("359962564", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        try {
            if ("true".equals(OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "preRenderDirectly", "true"))) {
                kotlin.jvm.internal.i.l(str, "preload target: ");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                HashMap map = new HashMap();
                map.put("uuid", str2);
                map.put("linkUrl", str);
                map.put("popTrackTag", "true");
                aj1.j.e("AEPLPreRenderWebPopLandingPage", map);
                d61.e.b().b(new i(str, 0));
            }
        } catch (Exception e) {
            HashMap mapB = androidx.appcompat.widget.k.b("uuid", str2);
            mapB.put("error", e.getMessage());
            mapB.put("popTrackTag", "true");
            aj1.j.e("preloadDirectlyFailed", mapB);
            l.a("PrerenderTargetPage_preloadDirectlyFailed", e);
        }
    }

    public final void f(@NotNull com.aliexpress.android.globalhouyi.trigger.k kVar, @Nullable String str) {
        BaseConfigItem baseConfigItemW;
        JSONObject object;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792546035")) {
            iSurgeon.surgeon$dispatch("-1792546035", new Object[]{this, kVar, str});
            return;
        }
        kotlin.jvm.internal.i.f(kVar, "popRequest");
        try {
            if ("true".equals(OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "preRender", "true")) && (baseConfigItemW = kVar.w()) != null && (object = JSON.parseObject(baseConfigItemW.params)) != null && (jSONObject = object.getJSONObject(AHEWrapperView.DATA)) != null) {
                String string = jSONObject.getString("linkUrl");
                kotlin.jvm.internal.i.l(string, "preload target: ");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                kotlin.jvm.internal.i.e(string, "targetUrl");
                if (c(string)) {
                    HashMap map = new HashMap();
                    map.put("uuid", str);
                    map.put("linkUrl", string);
                    map.put("popTrackTag", "true");
                    aj1.j.e("AEPLPreRenderPopLayerLandingPage", map);
                    d61.e.b().b(new az0.b(string, 1));
                }
            }
        } catch (Exception e) {
            HashMap mapB = androidx.appcompat.widget.k.b("uuid", str);
            mapB.put("error", e.getMessage());
            mapB.put("popTrackTag", "true");
            aj1.j.e("preloadFailed", mapB);
            l.a("PrerenderTargetPage_preloadFailed", e);
        }
    }
}
