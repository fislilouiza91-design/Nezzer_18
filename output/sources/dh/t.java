package dh;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.widget.service.track.WidgetTrackConstant;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f51310a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f51311b = "";

    public static void a(String str) {
        String config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975270639")) {
            iSurgeon.surgeon$dispatch("1975270639", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-631309982")) {
            config = (String) iSurgeon2.surgeon$dispatch("-631309982", new Object[0]);
        } else if (f51310a) {
            config = f51311b;
        } else {
            config = OrangeConfig.getInstance().getConfig("push_config", "unused_code_report_event_blacklist", "");
            f51311b = config;
            f51310a = true;
        }
        androidx.appcompat.widget.k.b("event", str).put(WidgetTrackConstant.SINGLE_OS_EVENT_PARAMS, "Android_".concat(str));
        if (TextUtils.isEmpty(config)) {
            aj1.j.d("UserGrowth_Skd_Track_Unused", str, null);
        } else {
            if (config.contains(str)) {
                return;
            }
            aj1.j.d("UserGrowth_Skd_Track_Unused", str, null);
        }
    }
}
