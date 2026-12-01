package pl1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements ServiceConnection {
    public static final Object d = new Object();
    public k a;
    public Handler b;
    public boolean c;

    public final void a() {
        synchronized (d) {
            try {
                Handler handler = this.b;
                if (handler != null) {
                    handler.removeMessages(1001);
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(int i) {
        k kVar = this.a;
        if (kVar != null) {
            kVar.a.a.set(i == HonorPushErrorEnum.ERROR_SERVICE_TIME_OUT.statusCode ? 2 : 1);
            kVar.a.a(i);
            kVar.a.b = null;
        }
    }

    public final void c() {
        try {
            y.e.a().unbindService(this);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        if (this.c) {
            this.c = false;
            return;
        }
        c();
        a();
        k kVar = this.a;
        if (kVar != null) {
            kVar.a.a.set(1);
            kVar.a.a(8002005);
            kVar.a.b = null;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a();
        k kVar = this.a;
        if (kVar != null) {
            kVar.a.b = IPushInvoke.Stub.asInterface(iBinder);
            if (kVar.a.b == null) {
                kVar.a.d.c();
                kVar.a.a.set(1);
                kVar.a.a(8002001);
                return;
            }
            kVar.a.a.set(3);
            r0.a aVar = kVar.a.c;
            if (aVar != null) {
                if (Looper.myLooper() == r0.this.a.getLooper()) {
                    aVar.d();
                } else {
                    r0.this.a.post(new o0(aVar));
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        k kVar = this.a;
        if (kVar != null) {
            kVar.a.a.set(1);
            kVar.a.a(8002002);
            kVar.a.b = null;
        }
    }
}
