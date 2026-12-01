package com.uc.webview.internal.stats;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x {
    public final SimpleDateFormat a = new SimpleDateFormat("yyyyMMdd");
    public int b = -1;
    public String c = null;
    public Random d = null;

    public x() {
        com.uc.webview.base.task.l.b("inisr", new w(this));
    }

    public final int a() {
        if (this.d == null) {
            String strE = EnvInfo.e();
            if (TextUtils.isEmpty(strE) || "null".equals(strE)) {
                strE = EnvInfo.d();
            }
            this.d = TextUtils.isEmpty(strE) ? new Random() : new Random(((long) strE.hashCode()) ^ System.nanoTime());
        }
        return this.d.nextInt(100) + 1;
    }

    public final synchronized int b() {
        com.uc.webview.base.v vVarA;
        if (this.b < 0) {
            try {
                String str = this.a.format(new Date());
                boolean z = true;
                if (!str.isEmpty() && !str.equals(this.c)) {
                    int i = EnvInfo.f() ? 2 : 100;
                    if (!str.equals(com.uc.webview.base.w.a("srt", "")) && (vVarA = com.uc.webview.base.w.a()) != null) {
                        boolean z2 = a() <= i;
                        com.uc.webview.base.v vVarA2 = vVarA.a("srt", str);
                        if (!TextUtils.isEmpty("srh")) {
                            vVarA2.a.put("srh", Boolean.valueOf(z2));
                        }
                        vVarA2.a();
                    }
                    try {
                        SharedPreferences sharedPreferencesB = com.uc.webview.base.w.b();
                        if (sharedPreferencesB == null || !sharedPreferencesB.getBoolean("srh", false)) {
                            i = 0;
                        }
                    } catch (Throwable unused) {
                    }
                    this.b = i;
                    this.c = str;
                }
                StringBuilder sb = new StringBuilder("initRate date=");
                sb.append(this.c);
                sb.append(", rate=");
                sb.append(this.b);
                sb.append(", hit=");
                if (this.b <= 0) {
                    z = false;
                }
                sb.append(z);
                Log.d("z", sb.toString());
            } catch (Throwable th) {
                Log.d("z", "initRate failed", th);
            }
        }
        return this.b;
    }
}
