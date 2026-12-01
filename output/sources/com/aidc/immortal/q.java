package com.aidc.immortal;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BaseInitApplication f8386a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f8387a = new q();
    }

    public static void a(q qVar, String str, Object obj) {
        qVar.getClass();
        try {
            BaseInitApplication baseInitApplication = qVar.f8386a;
            if (baseInitApplication == null) {
                Object[] objArr = new Object[0];
                boolean z12 = KLog.f8350a;
                if (KLog.f(KLog.Level.W)) {
                    if (KLog.f8350a) {
                        AdapterForTLog.logw(KLog.b("RemoteConfig"), KLog.a("saveConfigToSP context null", objArr));
                        return;
                    } else {
                        KLog.b("RemoteConfig");
                        KLog.a("saveConfigToSP context null", objArr);
                        return;
                    }
                }
                return;
            }
            SharedPreferences.Editor editorEdit = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).edit();
            if (obj instanceof Boolean) {
                editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Long) {
                editorEdit.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                editorEdit.putString(str, (String) obj);
            }
            editorEdit.apply();
            Object[] objArr2 = {"key", str, "value", obj};
            boolean z13 = KLog.f8350a;
            if (KLog.f(KLog.Level.I)) {
                if (KLog.f8350a) {
                    AdapterForTLog.logi(KLog.b("RemoteConfig"), KLog.a("saveConfigToSP", objArr2));
                } else {
                    KLog.b("RemoteConfig");
                    KLog.a("saveConfigToSP", objArr2);
                }
            }
        } catch (Exception e12) {
            KLog.d("RemoteConfig", "saveConfigToSP fail:", e12, "key", str, "value", obj);
        }
    }

    public static boolean b(Context context, String str, boolean z12) {
        try {
            return context.getSharedPreferences(BaseMonitor.MODULE, 4).getBoolean(str, z12);
        } catch (Exception e12) {
            KLog.d("RemoteConfig", "getConfigFromSP fail:", e12, "key", str);
            return z12;
        }
    }
}
