package anetwork.channel.aidl.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.p004work.WorkRequest;
import anet.channel.util.ALog;
import anetwork.channel.aidl.IRemoteNetworkGetter;
import anetwork.channel.aidl.NetworkService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile IRemoteNetworkGetter f4281a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f4282b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f4283c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile CountDownLatch f4284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f4285e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f4286f = new a();

    public static class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ALog.f("anet.RemoteGetter", "[onServiceConnected]ANet_Service start success. ANet run with service mode", null, new Object[0]);
            synchronized (c.class) {
                try {
                    c.f4281a = IRemoteNetworkGetter.Stub.asInterface(iBinder);
                    if (c.f4284d != null) {
                        c.f4284d.countDown();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c.f4282b = false;
            c.f4283c = false;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            ALog.f("anet.RemoteGetter", "ANet_Service Disconnected", null, new Object[0]);
            c.f4281a = null;
            c.f4283c = false;
            if (c.f4284d != null) {
                c.f4284d.countDown();
            }
        }
    }

    public static void a(Context context, boolean z10) {
        if (f4281a == null && !f4282b) {
            ALog.f("anet.RemoteGetter", "[asyncBindService] mContext:" + context + " bBindFailed:" + f4282b + " bBinding:" + f4283c, null, new Object[0]);
            if (context != null && !f4282b && !f4283c) {
                f4283c = true;
                Intent intent = new Intent(context, (Class<?>) NetworkService.class);
                intent.setAction(IRemoteNetworkGetter.class.getName());
                intent.addCategory("android.intent.category.DEFAULT");
                f4282b = !context.bindService(intent, f4286f, 1);
                if (f4282b) {
                    f4283c = false;
                    ALog.e("anet.RemoteGetter", "[asyncBindService]ANet_Service start not success. ANet run with local mode!", null, new Object[0]);
                }
                f4285e.postDelayed(new d(), WorkRequest.MIN_BACKOFF_MILLIS);
            }
            if (f4282b || !z10) {
                return;
            }
            try {
                synchronized (c.class) {
                    try {
                        if (f4281a != null) {
                            return;
                        }
                        if (f4284d == null) {
                            f4284d = new CountDownLatch(1);
                        }
                        ALog.f("anet.RemoteGetter", "[initRemoteGetterAndWait]begin to wait", null, new Object[0]);
                        CountDownLatch countDownLatch = f4284d;
                        boolean z11 = w3.b.f16707a;
                        if (countDownLatch.await(5, TimeUnit.SECONDS)) {
                            ALog.f("anet.RemoteGetter", "mServiceBindLock count down to 0", null, new Object[0]);
                        } else {
                            ALog.f("anet.RemoteGetter", "mServiceBindLock wait timeout", null, new Object[0]);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (InterruptedException unused) {
                ALog.e("anet.RemoteGetter", "mServiceBindLock wait interrupt", null, new Object[0]);
            }
        }
    }
}
