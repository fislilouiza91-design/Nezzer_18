package com.uc.webview.export.multiprocess;

import aa0.z0;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.core.app.a0;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements ServiceConnection {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Handler f49333l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f49335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f49336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f49337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49338e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f49339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public IBinder f49340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ServiceConnection f49341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f49342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f49343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f49344k;

    public h(Context context, l lVar) {
        int i12 = lVar.f49359a;
        this.f49344k = "PreStartup.".concat(i12 == 0 ? "NormalRenderProc" : i12 == 1 ? "IsolateRenderProc" : i12 == 2 ? "GPUProc" : "UnknownProc");
        this.f49334a = context;
        this.f49335b = lVar;
        this.f49336c = PreStartup.getLauncherHandlerImpl(lVar.f49359a);
        new b(this);
    }

    public static String a(int i12) {
        if (i12 == 0) {
            return "IDLE";
        }
        if (i12 == 1) {
            return "BIND";
        }
        if (i12 == 2) {
            return "BINDING";
        }
        if (i12 == 3) {
            return "BIND_FAILED";
        }
        if (i12 != 4) {
            return i12 != 5 ? androidx.appcompat.view.menu.c.a(i12, "UnknownState_") : "DIS_CONNECTED";
        }
        return "CONNECTED";
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.uc.webview.export.multiprocess.helper.d.a(4, this.f49344k, "onServiceConnected", null);
        this.f49343j = System.currentTimeMillis();
        this.f49336c.post(new f(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.uc.webview.export.multiprocess.helper.d.a(4, this.f49344k, "onServiceDisconnected", null);
        this.f49336c.post(new g(this));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(this.f49335b);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(a(this.f49338e));
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        int i12 = this.f49338e;
        return z0.c(sb2, "]", (i12 == 3 || i12 == 5) ? false : true);
    }

    public static void a(h hVar) {
        boolean zBindService;
        if (hVar.f49338e != 0) {
            com.uc.webview.export.multiprocess.helper.d.a(5, hVar.f49344k, "startOnLauncherThread: call ChildServiceConnection.start() again!", null);
            return;
        }
        hVar.f49339f = new ComponentName(hVar.f49334a.getPackageName(), hVar.f49335b.f49360b);
        Intent intent = new Intent();
        intent.setComponent(hVar.f49339f);
        com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "state changed: %s -> %s", a(hVar.f49338e), a(1));
        hVar.f49338e = 1;
        com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "startOnLauncherThread: %s...", hVar.f49339f);
        hVar.f49342i = System.currentTimeMillis();
        Context context = hVar.f49334a;
        Handler handler = hVar.f49336c;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 24) {
            if (f49333l == null) {
                f49333l = new Handler(a0.b("U4SvcBindHandler").getLooper());
            }
            handler = f49333l;
        }
        Method method = com.uc.webview.export.multiprocess.helper.a.f49345a;
        if (i12 < 24) {
            com.uc.webview.export.multiprocess.helper.d.a(5, "BindService", "doBindService - bindService A", null);
            zBindService = context.bindService(intent, hVar, 65);
        } else {
            try {
                com.uc.webview.export.multiprocess.helper.d.a(5, "BindService", "doBindService - bindServiceByReflection", null);
                zBindService = com.uc.webview.export.multiprocess.helper.a.a(context, intent, hVar, handler);
            } catch (Throwable unused) {
                com.uc.webview.export.multiprocess.helper.d.a(5, "BindService", "doBindService - bindService B", null);
                zBindService = context.bindService(intent, hVar, 65);
            }
        }
        hVar.f49337d = zBindService;
        if (zBindService) {
            com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "state changed: %s -> %s", a(hVar.f49338e), a(2));
            hVar.f49338e = 2;
        } else {
            com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "state changed: %s -> %s", a(hVar.f49338e), a(3));
            hVar.f49338e = 3;
        }
    }

    public final int a(ServiceConnection serviceConnection) {
        if (Looper.myLooper() == this.f49336c.getLooper()) {
            com.uc.webview.export.multiprocess.helper.d.b(this.f49344k, "bindService %s...", this.f49339f);
            this.f49341h = serviceConnection;
            int i12 = this.f49338e;
            if (i12 == 3) {
                return 0;
            }
            if (i12 == 4) {
                this.f49336c.post(new e(this));
            }
            return 1;
        }
        throw new RuntimeException("bindService must be called in the launcher thread");
    }
}
