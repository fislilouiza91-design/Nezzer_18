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

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f49868g = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0 f49869a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f49870b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SimpleDateFormat f49871c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f49872d = com.aliexpress.android.aesearch.category.module.categorynav.d.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f49873e = new x();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f49874f = new y();

    public static void a(z zVar) {
        synchronized (zVar) {
            zVar.f49873e.b();
            if (!zVar.a()) {
                int i12 = Log.f49150c;
                return;
            }
            if (zVar.f49872d.isEmpty()) {
                int i13 = Log.f49150c;
                return;
            }
            int i14 = Log.f49150c;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(zVar.f49872d);
            zVar.f49872d.clear();
            zVar.f49869a.a(arrayList);
        }
    }

    public static void a(int i12, String str, boolean z12) {
        if (i12 >= 0 && i12 <= 2 && !TextUtils.isEmpty(str) && !str.startsWith("ext:") && !str.startsWith("about:")) {
            com.uc.webview.base.task.l.b("cmpv", new s(i12, str, z12));
            return;
        }
        Log.e("z", "onpv invalid tou, t:" + i12 + ", u:" + str);
    }

    public final void a(boolean z12) {
        com.uc.webview.base.task.l.a("ssts", new t(this));
        if (z12) {
            try {
                Thread.sleep(20L);
            } catch (Throwable unused) {
            }
        }
    }

    public final synchronized boolean a() {
        if (this.f49869a == null) {
            Context context = EnvInfo.getContext();
            if (context == null) {
                Log.w("z", "initStorage failed: ctx is null");
                return false;
            }
            HashMap map = PathUtils.f49174a;
            this.f49869a = new a0(new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), ".inner")), "stsdt"));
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
        int i12;
        map.put("u_sv", com.uc.webview.export.Build.Version.NAME);
        map.put("u_bt", com.uc.webview.export.Build.TIME);
        ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
        map.put("u_cv", iCoreVersion != null ? iCoreVersion.version() : com.uc.webview.export.Build.CORE_VERSION);
        map.put("u_cbt", iCoreVersion != null ? iCoreVersion.buildTimestamp() : com.uc.webview.export.Build.CORE_TIME);
        map.put("u_arch", EnvInfo.is64Bit() ? "64" : "32");
        if (f49868g == -1 && (s0VarB = d1.f49647a.b()) != null) {
            ICoreVersion iCoreVersion2 = s0VarB.f49761u;
            String strVersion = iCoreVersion2 == null ? null : iCoreVersion2.version();
            if (TextUtils.isEmpty(strVersion)) {
                i12 = -1;
            } else {
                int iA = k2.a(strVersion, UCBuildFlags.UC_CORE_VERSION);
                if (iA == 0) {
                    i12 = 0;
                } else if (iA > 0) {
                    i12 = 1;
                } else {
                    i12 = strVersion.endsWith(".0") ? 2 : 3;
                }
            }
            f49868g = i12;
        }
        int i13 = f49868g;
        if (i13 != -1) {
            map.put("u_funm", Integer.toString(i13));
        }
        map.put("u_clib", j2.f49543a ? "1" : "0");
    }
}
