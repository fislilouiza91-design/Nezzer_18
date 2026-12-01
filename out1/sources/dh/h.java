package dh;

import android.content.Context;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.module.webview.SimpleWebViewActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Intent a(Context context, String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865402033")) {
            return (Intent) iSurgeon.surgeon$dispatch("865402033", new Object[]{context, str});
        }
        try {
            IAdcService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
            if (serviceInstance != null) {
                Intent adcActivityIntent = serviceInstance.getAdcActivityIntent(context, str);
                if (adcActivityIntent != null) {
                    return adcActivityIntent;
                }
                str2 = "adcIntent_null";
            } else {
                str2 = "adcService_null";
            }
        } catch (Throwable th2) {
            String strA = i.a.a(th2, new StringBuilder("exception:"));
            com.aliexpress.service.utils.l.c("IntentFactory", i.a.a(th2, new StringBuilder("createWebViewIntent error: ")), new Object[0]);
            str2 = strA;
        }
        Intent intent = new Intent(context, (Class<?>) SimpleWebViewActivity.class);
        intent.putExtra("url", str);
        try {
            HashMap map = new HashMap();
            map.put("url", str);
            map.put("reason", str2);
            ke.i.u("fallback_adc_webview_intent", map);
        } catch (Throwable th3) {
            com.aliexpress.service.utils.l.c("IntentFactory", i.a.a(th3, new StringBuilder("fallback_adc_webview_intent track error: ")), new Object[0]);
        }
        return intent;
    }
}
