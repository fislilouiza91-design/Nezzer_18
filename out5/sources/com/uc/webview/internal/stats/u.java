package com.uc.webview.internal.stats;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.export.extension.IStatsHandler;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u implements Runnable {
    public final /* synthetic */ z a;

    public u(z zVar) {
        this.a = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        com.uc.webview.base.v vVarA;
        z.a(this.a);
        z zVar = this.a;
        synchronized (zVar) {
            y yVar = zVar.f;
            yVar.getClass();
            yVar.a = System.currentTimeMillis();
            long j = -1;
            try {
                SharedPreferences sharedPreferencesB = com.uc.webview.base.w.b();
                if (sharedPreferencesB != null) {
                    j = sharedPreferencesB.getLong("upl", -1L);
                }
            } catch (Throwable unused) {
            }
            if (j > 0) {
                if (yVar.a - j >= GlobalSettings.getIntValue(186)) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(yVar.a);
                    calendar.get(11);
                } else {
                    int i = Log.c;
                }
            }
            if (zVar.a()) {
                int i2 = Log.c;
                ArrayList arrayListA = zVar.a.a();
                if (arrayListA != null && !arrayListA.isEmpty()) {
                    IStatsHandler iStatsHandler = IStatsHandler.Instance.get();
                    boolean z2 = true;
                    if (iStatsHandler == null) {
                        z = false;
                    } else {
                        String strB = EnvInfo.b();
                        boolean z3 = !(!TextUtils.isEmpty(strB) && 1855462465 == strB.hashCode());
                        try {
                            String strA = a.a(arrayListA);
                            if (!TextUtils.isEmpty(strA)) {
                                z3 |= !iStatsHandler.stat(strA);
                            }
                        } catch (Throwable th) {
                            Log.w("a", "IStatsHandler failed", th);
                        }
                        z = !z3;
                    }
                    if (!z) {
                        Log.d("e0", "upload start");
                        try {
                            String strA2 = (GlobalSettings.getBoolValue(110) ? new c0() : new d0()).a(EnvInfo.d());
                            if (TextUtils.isEmpty(strA2)) {
                                Log.e("e0", "generateServerUrl falied");
                            } else {
                                byte[] bArrA = e0.a(e0.b(e0.a(arrayListA)));
                                int i3 = 3;
                                while (!e0.a(strA2, bArrA)) {
                                    i3--;
                                    if (i3 <= 0) {
                                    }
                                }
                                int i4 = Log.c;
                                z = z2;
                            }
                        } catch (Throwable th2) {
                            Log.e("e0", "upload failed", th2);
                        }
                        z2 = false;
                        int i5 = Log.c;
                        z = z2;
                    }
                    y yVar2 = zVar.f;
                    yVar2.getClass();
                    if (z && (vVarA = com.uc.webview.base.w.a()) != null) {
                        long j2 = yVar2.a;
                        if (!TextUtils.isEmpty("upl")) {
                            vVarA.a.put("upl", Long.valueOf(j2));
                        }
                        vVarA.a();
                    }
                    if (!z) {
                        Log.w("z", "upload failed: Uploaders failed");
                        zVar.d.addAll(arrayListA);
                    }
                }
            } else {
                int i6 = Log.c;
            }
        }
        this.a.b = false;
    }
}
