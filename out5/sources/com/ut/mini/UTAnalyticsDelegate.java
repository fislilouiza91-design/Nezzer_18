package com.ut.mini;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.analytics.core.logbuilder.e;
import com.ut.mini.core.UTLogTransferMain;
import com.ut.mini.internal.UTTeamWork;
import fh.c;
import java.util.HashMap;
import java.util.Map;
import nh.b;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class UTAnalyticsDelegate {
    private static UTAnalyticsDelegate s_instance;
    private Application mApplication;
    private UTTracker mDefaultTracker;
    private Map<String, UTTracker> mTrackerMap = new HashMap();

    private UTAnalyticsDelegate() {
    }

    public static synchronized UTAnalyticsDelegate getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new UTAnalyticsDelegate();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s_instance;
    }

    public void initUT(Application application) {
        this.mApplication = application;
        UTTeamWork.getInstance().initialized();
    }

    public void saveCacheDataToLocal() throws RemoteException {
        b.f.d();
    }

    public void sessionTimeout() {
        e eVar = e.j;
        synchronized (eVar) {
            ph.e.f("SessionTimeAndIndexMgr", new Object[]{"changeSession"});
            eVar.b();
        }
    }

    public void setAppVersion(String str) {
        c.E.f = str;
    }

    public void setChannel(String str) {
        ph.e.f((String) null, new Object[]{"channel", str});
        c cVar = c.E;
        ph.e.f((String) null, new Object[]{str, str});
        cVar.e = str;
    }

    public void setSessionProperties(Map map) {
        c cVar = c.E;
        synchronized (cVar) {
            cVar.o = map;
        }
    }

    public void transferLog(Map<String, String> map) {
        UTLogTransferMain.getInstance().transferLog(map);
    }

    public void turnOffRealTimeDebug() throws RemoteException {
        c.E.r();
    }

    public void turnOnDebug() {
        c cVar = c.E;
        ph.e.a = true;
    }

    public void turnOnRealTimeDebug(Map map) throws RemoteException {
        c cVar = c.E;
        cVar.a(map);
        cVar.p(map);
    }

    public void updateSessionProperties(Map map) {
        c cVar = c.E;
        Map mapF = cVar.f();
        HashMap map2 = new HashMap();
        if (mapF != null) {
            map2.putAll(mapF);
        }
        if (map != null) {
            map2.putAll(map);
        }
        synchronized (cVar) {
            cVar.o = map2;
        }
    }

    @Deprecated
    public void updateUserAccount(String str, String str2, String str3) {
        c cVar = c.E;
        cVar.g = str;
        if (!m.e(str)) {
            cVar.h = str;
        }
        cVar.s(str2, str3);
        cVar.q(str);
    }

    public void updateUserAccount(String str, String str2, String str3, String str4) {
        c cVar = c.E;
        cVar.g = str;
        if (!m.e(str)) {
            cVar.h = str;
        }
        cVar.k = str4;
        if (!m.e(str4)) {
            cVar.l = str4;
        }
        cVar.s(str2, str3);
        cVar.q(str);
        Context context = cVar.b;
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                if (TextUtils.isEmpty(str4)) {
                    editorEdit.putString("_usersite", null);
                } else {
                    editorEdit.putString("_usersite", new String(ph.b.b(str4.getBytes("UTF-8"))));
                }
                editorEdit.commit();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
