package sh0;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f68251b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f68252a;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685827024")) {
            return (String) iSurgeon.surgeon$dispatch("-1685827024", new Object[]{this});
        }
        if (ph0.c.f65726j < 0) {
            return "ae_android_image_rgb_565";
        }
        return "ae_android_image_rgb_565_l" + ph0.c.f65726j;
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773589669")) {
            iSurgeon.surgeon$dispatch("1773589669", new Object[]{this, str, map});
        } else {
            if (map == null || this.f68252a == null) {
                return;
            }
            this.f68252a.edit().putBoolean("565Enable", TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, map.get("565Enable"))).apply();
        }
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334464545")) {
            iSurgeon.surgeon$dispatch("-334464545", new Object[]{this, application});
            return;
        }
        if (application != null) {
            this.f68252a = application.getSharedPreferences("Painter_Orange_init_Config", 0);
        }
        SharedPreferences sharedPreferences = this.f68252a;
        if (sharedPreferences == null) {
            return;
        }
        f68251b = sharedPreferences.getBoolean("565Enable", false);
    }
}
