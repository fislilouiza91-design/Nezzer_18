package com.alibaba.aliexpress.android.search.core.jarvis;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.alibaba.aliexpress.android.search.recommend.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class JarvisManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JarvisInitBroadcastReceiver f9149a = new JarvisInitBroadcastReceiver();

    public static class JarvisInitBroadcastReceiver extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public WeakReference<c> jarvisInitCallBackWeakReference;

        private JarvisInitBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1631957176")) {
                iSurgeon.surgeon$dispatch("-1631957176", new Object[]{this, context, intent});
                return;
            }
            WeakReference<c> weakReference = this.jarvisInitCallBackWeakReference;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.jarvisInitCallBackWeakReference.get().a();
        }
    }

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashMap f9150a;

        static {
            HashMap map = new HashMap();
            f9150a = map;
            map.put("appJustForYouNew", "appJustForYouNew");
            map.put("appDetailStoreRecommend", "Page_Detail");
            map.put("appDetailPlatformRecommend", "Page_Detail");
        }

        public static String a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "534633666")) {
                return (String) iSurgeon.surgeon$dispatch("534633666", new Object[]{str});
            }
            String str2 = (String) f9150a.get(str);
            return str2 == null ? str : str2;
        }
    }

    public interface c {
        void a();
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final JarvisManager f9151a = new JarvisManager();
    }

    public static JarvisManager a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "640794381") ? (JarvisManager) iSurgeon.surgeon$dispatch("640794381", new Object[0]) : d.f9151a;
    }

    public final void b(Context context, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-327864117")) {
            iSurgeon.surgeon$dispatch("-327864117", new Object[]{this, context, eVar});
            return;
        }
        if (context == null) {
            ph.e.i("JarvisManager", "context is null");
            return;
        }
        WeakReference<c> weakReference = new WeakReference<>(eVar);
        JarvisInitBroadcastReceiver jarvisInitBroadcastReceiver = this.f9149a;
        jarvisInitBroadcastReceiver.jarvisInitCallBackWeakReference = weakReference;
        l2.a.b(context).c(jarvisInitBroadcastReceiver, new IntentFilter("AIModuleInit"));
    }

    public final void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602782370")) {
            iSurgeon.surgeon$dispatch("-602782370", new Object[]{this, context});
        } else if (context != null) {
            try {
                l2.a.b(context).e(this.f9149a);
            } catch (Exception unused) {
                ph.e.i("JarvisManager", "unregisterReceiver failed");
            }
        }
    }
}
