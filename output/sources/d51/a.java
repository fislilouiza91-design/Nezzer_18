package d51;

import aj1.j;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.widget.service.track.WidgetTrackConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741365393")) {
            iSurgeon.surgeon$dispatch("-741365393", new Object[]{context});
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        intent.addFlags(268435456);
        try {
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                j.f(WidgetTrackConstant.PAGE_NAME, "OppoUtil_jumpToAppDetailSettingIntent", null);
                context.startActivity(intent);
            } else {
                Toast.makeText(context, "Open App Details Setting Failed", 0).show();
                j.f(WidgetTrackConstant.PAGE_NAME, "OppoUtil_jumpToAppDetailSettingIntent_Error1", null);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            Toast.makeText(context, "Open App Setting Failed：" + th2.getMessage(), 0).show();
            HashMap map = new HashMap();
            map.put("errorMsg", th2.getMessage());
            j.f(WidgetTrackConstant.PAGE_NAME, "OppoUtil_jumpToAppDetailSettingIntent_Error2", map);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1186930907")) {
                iSurgeon2.surgeon$dispatch("1186930907", new Object[]{context});
                return;
            }
            Intent intent2 = new Intent("android.settings.SETTINGS");
            intent2.addFlags(268435456);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1810701792")) {
                iSurgeon3.surgeon$dispatch("1810701792", new Object[]{context, intent2, "Open General Settings failed"});
                return;
            }
            try {
                if (intent2.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent2);
                } else {
                    Toast.makeText(context, "Open General Settings failed", 0).show();
                }
            } catch (Exception e12) {
                StringBuilder sbA = jc.a.a("Open General Settings failed：", e12);
                sbA.append(e12.getMessage());
                Toast.makeText(context, sbA.toString(), 0).show();
                j.f(WidgetTrackConstant.PAGE_NAME, "OppoUtil_openGeneralSettings_Error3", null);
            }
        }
    }
}
