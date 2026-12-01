package sh0;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f68231b = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f68232a;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1877007088") ? (String) iSurgeon.surgeon$dispatch("1877007088", new Object[]{this}) : "ae_android_image_domain_config";
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298597733")) {
            iSurgeon.surgeon$dispatch("298597733", new Object[]{this, str, map});
        } else {
            if (map == null || this.f68232a == null) {
                return;
            }
            this.f68232a.edit().putBoolean("newDomainSwitch", !TextUtils.equals("false", map.get("newDomainSwitch"))).apply();
        }
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873764577")) {
            iSurgeon.surgeon$dispatch("-873764577", new Object[]{this, application});
            return;
        }
        if (application != null) {
            this.f68232a = application.getSharedPreferences("Painter_Orange_init_Config", 0);
        }
        SharedPreferences sharedPreferences = this.f68232a;
        if (sharedPreferences == null) {
            return;
        }
        f68231b = sharedPreferences.getBoolean("newDomainSwitch", true);
    }
}
