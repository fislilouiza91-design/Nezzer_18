package sh0;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f68229b = 250;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f68230a;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92563569")) {
            return (String) iSurgeon.surgeon$dispatch("92563569", new Object[]{this});
        }
        if (ph0.c.f65726j < 0) {
            return "ae_android_image_device_level";
        }
        return "ae_android_image_device_level_l" + ph0.c.f65726j;
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517645466")) {
            iSurgeon.surgeon$dispatch("-1517645466", new Object[]{this, str, map});
            return;
        }
        if (map == null || this.f68230a == null) {
            return;
        }
        Long lValueOf = null;
        try {
            String str2 = map.get("disCacheSize");
            if (!TextUtils.isEmpty(str2)) {
                lValueOf = Long.valueOf(Long.parseLong(str2));
            }
        } catch (Exception unused) {
        }
        SharedPreferences.Editor editorEdit = this.f68230a.edit();
        if (lValueOf != null) {
            editorEdit.putLong("disCacheSize", lValueOf.longValue());
        }
        editorEdit.apply();
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147591618")) {
            iSurgeon.surgeon$dispatch("-1147591618", new Object[]{this, application});
            return;
        }
        if (application != null) {
            this.f68230a = application.getSharedPreferences("Painter_Orange_init_Config", 0);
        }
        SharedPreferences sharedPreferences = this.f68230a;
        if (sharedPreferences == null) {
            return;
        }
        f68229b = sharedPreferences.getLong("disCacheSize", 250L);
    }
}
