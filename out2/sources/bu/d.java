package bu;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static d b;
    public final String a;

    public d() {
        String str;
        try {
            Context contextF = com.aliexpress.android.abtest.v2.e.a.f();
            if (contextF == null) {
                b.g("SystemInformation", "System information constructed with a context that apparently doesn't exist.");
            } else {
                str = contextF.getPackageManager().getPackageInfo(contextF.getPackageName(), 0).versionName;
                this.a = str;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            b.g("SystemInformation", "System information constructed with a context that apparently doesn't exist.");
            str = null;
        }
    }

    public static d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1788948")) {
            return (d) iSurgeon.surgeon$dispatch("-1788948", new Object[0]);
        }
        if (b == null) {
            synchronized (d.class) {
                try {
                    if (b == null) {
                        b = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "164470813") ? (String) iSurgeon.surgeon$dispatch("164470813", new Object[]{this}) : this.a;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1624915810")) {
            return (String) iSurgeon.surgeon$dispatch("-1624915810", new Object[]{this});
        }
        Context contextF = com.aliexpress.android.abtest.v2.e.a.f();
        if (contextF == null) {
            b.g("SystemInformation", "System information constructed with a context that apparently doesn't exist.");
            return InitSecurityBridge.BLANK_STRING;
        }
        SharedPreferences sharedPreferences = contextF.getSharedPreferences("ut_setting", 4);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("channel", null);
        }
        return null;
    }
}
