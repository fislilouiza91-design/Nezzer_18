package dh;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f12948a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f12949b = "";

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
        } else if (f12948a) {
            config = f12949b;
        } else {
            config = OrangeConfig.getInstance().getConfig("push_config", "unused_code_report_event_blacklist", CodeInputView.EMPTY_TEXT);
            f12949b = config;
            f12948a = true;
        }
        androidx.appcompat.widget.k.b("event", str).put("userGrowthSingleOS", "Android_".concat(str));
        if (TextUtils.isEmpty(config)) {
            aj1.j.d("UserGrowth_Skd_Track_Unused", str, (Map) null);
        } else {
            if (config.contains(str)) {
                return;
            }
            aj1.j.d("UserGrowth_Skd_Track_Unused", str, (Map) null);
        }
    }
}
