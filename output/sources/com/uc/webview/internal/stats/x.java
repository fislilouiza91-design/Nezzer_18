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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f49863a = new SimpleDateFormat("yyyyMMdd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49864b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f49865c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Random f49866d = null;

    public x() {
        com.uc.webview.base.task.l.b("inisr", new w(this));
    }

    public final int a() {
        if (this.f49866d == null) {
            String strE = EnvInfo.e();
            if (TextUtils.isEmpty(strE) || "null".equals(strE)) {
                strE = EnvInfo.d();
            }
            this.f49866d = TextUtils.isEmpty(strE) ? new Random() : new Random(((long) strE.hashCode()) ^ System.nanoTime());
        }
        return this.f49866d.nextInt(100) + 1;
    }

    public final synchronized int b() {
        com.uc.webview.base.v vVarA;
        if (this.f49864b < 0) {
            try {
                String str = this.f49863a.format(new Date());
                boolean z12 = true;
                if (!str.isEmpty() && !str.equals(this.f49865c)) {
                    int i12 = EnvInfo.f() ? 2 : 100;
                    if (!str.equals(com.uc.webview.base.w.a("srt", "")) && (vVarA = com.uc.webview.base.w.a()) != null) {
                        boolean z13 = a() <= i12;
                        com.uc.webview.base.v vVarA2 = vVarA.a("srt", str);
                        if (!TextUtils.isEmpty("srh")) {
                            vVarA2.f49274a.put("srh", Boolean.valueOf(z13));
                        }
                        vVarA2.a();
                    }
                    try {
                        SharedPreferences sharedPreferencesB = com.uc.webview.base.w.b();
                        if (sharedPreferencesB == null || !sharedPreferencesB.getBoolean("srh", false)) {
                            i12 = 0;
                        }
                    } catch (Throwable unused) {
                    }
                    this.f49864b = i12;
                    this.f49865c = str;
                }
                StringBuilder sb2 = new StringBuilder("initRate date=");
                sb2.append(this.f49865c);
                sb2.append(", rate=");
                sb2.append(this.f49864b);
                sb2.append(", hit=");
                if (this.f49864b <= 0) {
                    z12 = false;
                }
                sb2.append(z12);
                Log.d("z", sb2.toString());
            } catch (Throwable th2) {
                Log.d("z", "initRate failed", th2);
            }
        }
        return this.f49864b;
    }
}
