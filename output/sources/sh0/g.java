package sh0;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tbdeviceevaluator.DeviceHelper;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f68235b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f68236c = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f68237a;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1344766517") ? (String) iSurgeon.surgeon$dispatch("-1344766517", new Object[]{this}) : "ae_painter_finish_log_before";
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192376768")) {
            iSurgeon.surgeon$dispatch("192376768", new Object[]{this, str, map});
            return;
        }
        if (map == null || this.f68237a == null) {
            return;
        }
        String str2 = DeviceHelper.KEY_DEVICE_LEVEL + ph0.c.f65726j;
        String str3 = "memLevel" + ph0.c.f65726j;
        try {
            i12 = Integer.parseInt(map.get(str3));
        } catch (Exception e12) {
            e12.printStackTrace();
            i12 = 4;
        }
        this.f68237a.edit().putBoolean(str2, !TextUtils.equals("false", map.get(str2))).putInt(str3, i12).apply();
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-719431900")) {
            iSurgeon.surgeon$dispatch("-719431900", new Object[]{this, application});
            return;
        }
        if (application != null) {
            this.f68237a = application.getSharedPreferences("Painter_Orange_init_Config", 0);
        }
        SharedPreferences sharedPreferences = this.f68237a;
        if (sharedPreferences == null) {
            return;
        }
        f68235b = sharedPreferences.getBoolean(DeviceHelper.KEY_DEVICE_LEVEL + ph0.c.f65726j, true);
        f68236c = this.f68237a.getInt("memLevel" + ph0.c.f65726j, 4);
    }
}
