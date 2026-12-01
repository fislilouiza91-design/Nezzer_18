package com.uc.webview.internal.stats;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCBuildFlags;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.export.extension.ICoreVersion;
import com.uc.webview.internal.setup.component.j2;
import com.uc.webview.internal.setup.component.k2;
import com.uc.webview.internal.setup.d1;
import com.uc.webview.internal.setup.s0;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z {
    public static int g = -1;
    public a0 a = null;
    public volatile boolean b = false;
    public final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public final List d = com.aliexpress.android.aesearch.category.module.categorynav.d.b();
    public final x e = new x();
    public final y f = new y();

    public static void a(z zVar) {
        synchronized (zVar) {
            zVar.e.b();
            if (!zVar.a()) {
                int i = Log.c;
                return;
            }
            if (zVar.d.isEmpty()) {
                int i2 = Log.c;
                return;
            }
            int i3 = Log.c;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(zVar.d);
            zVar.d.clear();
            zVar.a.a(arrayList);
        }
    }

    public static void a(int i, String str, boolean z) {
        if (i >= 0 && i <= 2 && !TextUtils.isEmpty(str) && !str.startsWith("ext:") && !str.startsWith("about:")) {
            com.uc.webview.base.task.l.b("cmpv", new s(i, str, z));
            return;
        }
        Log.e("z", "onpv invalid tou, t:" + i + ", u:" + str);
    }

    public final void a(boolean z) {
        com.uc.webview.base.task.l.a("ssts", new t(this));
        if (z) {
            try {
                Thread.sleep(20L);
            } catch (Throwable unused) {
            }
        }
    }

    public final synchronized boolean a() {
        if (this.a == null) {
            Context context = EnvInfo.getContext();
            if (context == null) {
                Log.w("z", "initStorage failed: ctx is null");
                return false;
            }
            HashMap map = PathUtils.a;
            this.a = new a0(new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), ".inner")), "stsdt"));
        }
        return true;
    }

    public static void a(HashMap map) {
        map.put("u_pkg", EnvInfo.b());
        String strReplaceAll = Build.MODEL;
        if (!TextUtils.isEmpty(strReplaceAll)) {
            strReplaceAll = strReplaceAll.trim().replaceAll("[`|=]", "");
        }
        map.put("u_pm", strReplaceAll);
        String strReplaceAll2 = Build.BRAND;
        if (!TextUtils.isEmpty(strReplaceAll2)) {
            strReplaceAll2 = strReplaceAll2.trim().replaceAll("[`|=]", "");
        }
        map.put("u_bd", strReplaceAll2);
        map.put("u_osv", Build.VERSION.RELEASE);
        map.put("u_uud", EnvInfo.d());
        map.put("u_utd", EnvInfo.e());
    }

    public static void a(Map map) {
        s0 s0VarB;
        int i;
        map.put("u_sv", com.uc.webview.export.Build.Version.NAME);
        map.put("u_bt", com.uc.webview.export.Build.TIME);
        ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
        map.put("u_cv", iCoreVersion != null ? iCoreVersion.version() : com.uc.webview.export.Build.CORE_VERSION);
        map.put("u_cbt", iCoreVersion != null ? iCoreVersion.buildTimestamp() : com.uc.webview.export.Build.CORE_TIME);
        map.put("u_arch", EnvInfo.is64Bit() ? "64" : "32");
        if (g == -1 && (s0VarB = d1.a.b()) != null) {
            ICoreVersion iCoreVersion2 = s0VarB.u;
            String strVersion = iCoreVersion2 == null ? null : iCoreVersion2.version();
            if (TextUtils.isEmpty(strVersion)) {
                i = -1;
            } else {
                int iA = k2.a(strVersion, UCBuildFlags.UC_CORE_VERSION);
                if (iA == 0) {
                    i = 0;
                } else if (iA > 0) {
                    i = 1;
                } else {
                    i = strVersion.endsWith(".0") ? 2 : 3;
                }
            }
            g = i;
        }
        int i2 = g;
        if (i2 != -1) {
            map.put("u_funm", Integer.toString(i2));
        }
        map.put("u_clib", j2.a ? "1" : "0");
    }
}
