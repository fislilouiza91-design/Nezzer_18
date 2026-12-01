package com.uc.webview.internal;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import com.uc.webview.base.Log;
import com.uc.webview.internal.interfaces.IPlatformPort;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f49394c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f49396b;

    public d(Context context) {
        this.f49395a = context.getApplicationContext();
        try {
            f49394c = PowerManager.class.getMethod("isScreenOn", null);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            l lVar = this.f49396b;
            lVar.getClass();
            Log.d("WebViewStatusMonitor", "onScreenOn");
            Handler handler = m.f49412d;
            if (((KeyguardManager) lVar.f49411a.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
                return;
            }
            Log.d("WebViewStatusMonitor", "onScreenUnLock");
            IPlatformPort iPlatformPort = IPlatformPort.Instance.get();
            if (iPlatformPort != null) {
                iPlatformPort.onScreenUnLock();
                iPlatformPort.onResume();
                return;
            }
            return;
        }
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.f49396b.getClass();
            Log.d("WebViewStatusMonitor", "onScreenOff");
            Log.d("WebViewStatusMonitor", "onScreenLock");
            IPlatformPort iPlatformPort2 = IPlatformPort.Instance.get();
            if (iPlatformPort2 != null) {
                iPlatformPort2.onScreenLock();
                iPlatformPort2.onPause();
                return;
            }
            return;
        }
        if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            this.f49396b.getClass();
            Log.d("WebViewStatusMonitor", "onUserPresent");
            Log.d("WebViewStatusMonitor", "onScreenUnLock");
            IPlatformPort iPlatformPort3 = IPlatformPort.Instance.get();
            if (iPlatformPort3 != null) {
                iPlatformPort3.onScreenUnLock();
                iPlatformPort3.onResume();
            }
        }
    }
}
