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

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f65842d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f65843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f65844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65845c;

    public final void a() {
        synchronized (f65842d) {
            try {
                Handler handler = this.f65844b;
                if (handler != null) {
                    handler.removeMessages(1001);
                    this.f65844b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(int i12) {
        k kVar = this.f65843a;
        if (kVar != null) {
            kVar.f65823a.f65829a.set(i12 == HonorPushErrorEnum.ERROR_SERVICE_TIME_OUT.statusCode ? 2 : 1);
            kVar.f65823a.a(i12);
            kVar.f65823a.f65830b = null;
        }
    }

    public final void c() {
        try {
            y.f65872e.a().unbindService(this);
        } catch (Exception e12) {
            e12.getMessage();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        if (this.f65845c) {
            this.f65845c = false;
            return;
        }
        c();
        a();
        k kVar = this.f65843a;
        if (kVar != null) {
            kVar.f65823a.f65829a.set(1);
            kVar.f65823a.a(8002005);
            kVar.f65823a.f65830b = null;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a();
        k kVar = this.f65843a;
        if (kVar != null) {
            kVar.f65823a.f65830b = IPushInvoke.Stub.asInterface(iBinder);
            if (kVar.f65823a.f65830b == null) {
                kVar.f65823a.f65832d.c();
                kVar.f65823a.f65829a.set(1);
                kVar.f65823a.a(8002001);
                return;
            }
            kVar.f65823a.f65829a.set(3);
            r0.a aVar = kVar.f65823a.f65831c;
            if (aVar != null) {
                if (Looper.myLooper() == r0.this.f65852a.getLooper()) {
                    aVar.d();
                } else {
                    r0.this.f65852a.post(new o0(aVar));
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        k kVar = this.f65843a;
        if (kVar != null) {
            kVar.f65823a.f65829a.set(1);
            kVar.f65823a.a(8002002);
            kVar.f65823a.f65830b = null;
        }
    }
}
