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
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements ServiceConnection {
    public static Handler l;
    public final Context a;
    public final l b;
    public final Handler c;
    public boolean d;
    public int e = 0;
    public ComponentName f;
    public IBinder g;
    public ServiceConnection h;
    public long i;
    public long j;
    public final String k;

    public h(Context context, l lVar) {
        int i = lVar.a;
        this.k = "PreStartup.".concat(i == 0 ? "NormalRenderProc" : i == 1 ? "IsolateRenderProc" : i == 2 ? "GPUProc" : "UnknownProc");
        this.a = context;
        this.b = lVar;
        this.c = PreStartup.getLauncherHandlerImpl(lVar.a);
        new b(this);
    }

    public static String a(int i) {
        if (i == 0) {
            return "IDLE";
        }
        if (i == 1) {
            return "BIND";
        }
        if (i == 2) {
            return "BINDING";
        }
        if (i == 3) {
            return "BIND_FAILED";
        }
        if (i != 4) {
            return i != 5 ? androidx.appcompat.view.menu.c.a(i, "UnknownState_") : "DIS_CONNECTED";
        }
        return "CONNECTED";
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.uc.webview.export.multiprocess.helper.d.a(4, this.k, "onServiceConnected", null);
        this.j = System.currentTimeMillis();
        this.c.post(new f(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.uc.webview.export.multiprocess.helper.d.a(4, this.k, "onServiceDisconnected", null);
        this.c.post(new g(this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.b);
        sb.append(", ");
        sb.append(a(this.e));
        sb.append(", ");
        int i = this.e;
        return z0.c(sb, "]", (i == 3 || i == 5) ? false : true);
    }

    public static void a(h hVar) {
        boolean zBindService;
        if (hVar.e != 0) {
            com.uc.webview.export.multiprocess.helper.d.a(5, hVar.k, "startOnLauncherThread: call ChildServiceConnection.start() again!", null);
            return;
        }
        hVar.f = new ComponentName(hVar.a.getPackageName(), hVar.b.b);
        Intent intent = new Intent();
        intent.setComponent(hVar.f);
        com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "state changed: %s -> %s", a(hVar.e), a(1));
        hVar.e = 1;
        com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "startOnLauncherThread: %s...", hVar.f);
        hVar.i = System.currentTimeMillis();
        Context context = hVar.a;
        Handler handler = hVar.c;
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            if (l == null) {
                l = new Handler(a0.b("U4SvcBindHandler").getLooper());
            }
            handler = l;
        }
        Method method = com.uc.webview.export.multiprocess.helper.a.a;
        if (i < 24) {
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
        hVar.d = zBindService;
        if (zBindService) {
            com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "state changed: %s -> %s", a(hVar.e), a(2));
            hVar.e = 2;
        } else {
            com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "state changed: %s -> %s", a(hVar.e), a(3));
            hVar.e = 3;
        }
    }

    public final int a(ServiceConnection serviceConnection) {
        if (Looper.myLooper() == this.c.getLooper()) {
            com.uc.webview.export.multiprocess.helper.d.b(this.k, "bindService %s...", this.f);
            this.h = serviceConnection;
            int i = this.e;
            if (i == 3) {
                return 0;
            }
            if (i == 4) {
                this.c.post(new e(this));
            }
            return 1;
        }
        throw new RuntimeException("bindService must be called in the launcher thread");
    }
}
