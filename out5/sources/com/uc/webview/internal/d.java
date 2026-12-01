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
    public static Method c;
    public final Context a;
    public l b;

    public d(Context context) {
        this.a = context.getApplicationContext();
        try {
            c = PowerManager.class.getMethod("isScreenOn", null);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            l lVar = this.b;
            lVar.getClass();
            Log.d("WebViewStatusMonitor", "onScreenOn");
            Handler handler = m.d;
            if (((KeyguardManager) lVar.a.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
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
            this.b.getClass();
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
            this.b.getClass();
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
