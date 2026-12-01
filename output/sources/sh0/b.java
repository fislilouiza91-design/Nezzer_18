package sh0;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f68227b = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f68228a;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162617767")) {
            return (String) iSurgeon.surgeon$dispatch("-1162617767", new Object[]{this});
        }
        if (ph0.c.f65726j < 0) {
            return "ae_android_image_avif";
        }
        return "ae_android_image_avif_l" + ph0.c.f65726j;
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "249784654")) {
            iSurgeon.surgeon$dispatch("249784654", new Object[]{this, str, map});
        } else {
            if (map == null || this.f68228a == null) {
                return;
            }
            this.f68228a.edit().putBoolean("avifEnable", !TextUtils.equals("false", map.get("avifEnable"))).apply();
        }
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1258430122")) {
            iSurgeon.surgeon$dispatch("-1258430122", new Object[]{this, application});
            return;
        }
        if (application != null) {
            this.f68228a = application.getSharedPreferences("Painter_Orange_init_Config", 0);
        }
        SharedPreferences sharedPreferences = this.f68228a;
        if (sharedPreferences == null) {
            return;
        }
        f68227b = sharedPreferences.getBoolean("avifEnable", true);
    }
}
