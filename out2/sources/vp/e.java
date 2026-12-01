package vp;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.AEPopApi;
import com.aliexpress.adc.bridge.api.StatusBarApi;
import com.aliexpress.adc.bridge.api.WindVaneApi;
import com.aliexpress.adc.bridge.windvane.AEMediaPlayerJSBridge;
import com.aliexpress.adc.bridge.windvane.AEStatusBarBridge;
import com.aliexpress.adc.bridge.windvane.AEWVAdcPerformance;
import com.aliexpress.adc.bridge.windvane.AEWVAdcPop;
import com.aliexpress.adc.bridge.windvane.AdcJSBridge;
import com.aliexpress.adc.bridge.windvane.WebAppInterfaceV2;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.app.init.tasks.InitWindVane;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1977836936")) {
            iSurgeon.surgeon$dispatch("1977836936", new Object[]{this});
            return;
        }
        try {
            e eVar = a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1041264746")) {
                iSurgeon2.surgeon$dispatch("1041264746", new Object[]{eVar});
            } else {
                a aVar = a.a;
                aVar.d(WindVaneApi.class, InitWindVane.TAG);
                aVar.d(WindVaneApi.class, "bridge");
                aVar.d(AEPopApi.class, "popup");
            }
            eVar.b();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582249742")) {
            iSurgeon.surgeon$dispatch("-582249742", new Object[]{this});
            return;
        }
        WVPluginManager.registerPlugin("AEMediaPlayerPlugin", AEMediaPlayerJSBridge.class);
        WVPluginManager.registerPlugin("AEWVAdcPerformance", AEWVAdcPerformance.class);
        WVPluginManager.registerPlugin("AEWVAdcPopup", AEWVAdcPop.class);
        WVPluginManager.registerPlugin("WebAppInterface", WebAppInterfaceV2.class);
        if (AdcConfigManager.a.e("enable_temp_fix_js_error", true)) {
            WVPluginManager.registerPlugin("AdcBridge", AdcJSBridge.class);
        }
        WVPluginManager.registerPlugin(StatusBarApi.NAME, AEStatusBarBridge.class);
    }
}
