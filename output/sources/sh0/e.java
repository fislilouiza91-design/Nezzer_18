package sh0;

import android.app.Application;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f68233b = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f68234a;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1116403527") ? (String) iSurgeon.surgeon$dispatch("1116403527", new Object[]{this}) : "image_sample_config";
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733062852")) {
            iSurgeon.surgeon$dispatch("-1733062852", new Object[]{this, str, map});
            return;
        }
        if (map == null || this.f68234a == null) {
            return;
        }
        try {
            this.f68234a.edit().putInt("loadRate", Integer.parseInt(map.get("loadRate"))).apply();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1873308456")) {
            iSurgeon.surgeon$dispatch("1873308456", new Object[]{this, application});
            return;
        }
        if (application != null) {
            this.f68234a = application.getSharedPreferences("Painter_Orange_init_Config", 0);
        }
        SharedPreferences sharedPreferences = this.f68234a;
        if (sharedPreferences == null) {
            return;
        }
        f68233b = sharedPreferences.getInt("loadRate", 10);
    }
}
