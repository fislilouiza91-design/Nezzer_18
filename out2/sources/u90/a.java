package u90;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import kotlin.text.t;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Nav.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@Nullable Context context, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560791309")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-560791309", new Object[]{this, context, intent})).booleanValue();
        }
        if (intent != null) {
            try {
                Uri data = intent.getData();
                if (data != null && kotlin.jvm.internal.i.a(data.toString(), "https://m.aliexpress.com/app/web_view.htm")) {
                    String stringExtra = intent.getStringExtra(DialogData.ActionBtn.ACTION_URL);
                    HashMap map = new HashMap();
                    String simpleName = InitSecurityBridge.BLANK_STRING;
                    map.put("realUrl", stringExtra == null ? InitSecurityBridge.BLANK_STRING : stringExtra);
                    if (context != null) {
                        simpleName = context.getClass().getSimpleName();
                    }
                    map.put("from", simpleName);
                    ke.i.u("EVENT_ADC_CONVERT_NAV", map);
                    if (AdcConfigManager.a.e("adc_convert_nav_enable", true)) {
                        if (stringExtra != null && stringExtra.length() != 0) {
                            if (t.t(stringExtra, "//", false)) {
                                stringExtra = "https:".concat(stringExtra);
                            }
                            StringBuilder sb = new StringBuilder("AdcConvertPreProcessor navigate to: ");
                            sb.append(stringExtra);
                            sb.append(", from: ");
                            sb.append(context != null ? context.getClass().getSimpleName() : null);
                            com.aliexpress.adc.utils.d.s(sb.toString());
                            intent.setData(null);
                            Nav.d(context).z(stringExtra);
                            return false;
                        }
                        com.aliexpress.adc.utils.d.s("AdcConvertPreProcessor url is null or empty, skip navigation");
                        intent.setData(null);
                        return false;
                    }
                }
            } catch (Throwable th) {
                Throwable thA = s6.a.a(th);
                if (thA != null) {
                    com.aliexpress.adc.utils.d.s("AdcConvertPreProcessor error: " + thA.getMessage());
                }
            }
        }
        return true;
    }
}
