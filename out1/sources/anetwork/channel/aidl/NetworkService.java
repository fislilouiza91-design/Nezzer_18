package anetwork.channel.aidl;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.degrade.DegradableNetworkDelegate;
import anetwork.channel.http.HttpNetworkDelegate;
import t3.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NetworkService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DegradableNetworkDelegate f4242b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpNetworkDelegate f4243c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f4244d = false;
    IRemoteNetworkGetter.Stub stub = new IRemoteNetworkGetter.Stub() { // from class: anetwork.channel.aidl.NetworkService.2
        @Override // anetwork.channel.aidl.IRemoteNetworkGetter
        public RemoteNetwork get(int i10) throws RemoteException {
            NetworkService.access$000(NetworkService.this);
            return i10 == 1 ? NetworkService.this.f4242b : NetworkService.this.f4243c;
        }
    };

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NetworkService.access$000(NetworkService.this);
        }
    }

    public static void access$000(NetworkService networkService) {
        synchronized (networkService) {
            if (networkService.f4244d) {
                return;
            }
            networkService.f4242b = new DegradableNetworkDelegate(networkService.f4241a);
            networkService.f4243c = new HttpNetworkDelegate(networkService.f4241a);
            networkService.f4244d = true;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.f4241a = getApplicationContext();
        ALog.f("anet.NetworkService", "onBind:" + intent.getAction(), null, new Object[0]);
        b.f(1, new a());
        if (IRemoteNetworkGetter.class.getName().equals(intent.getAction())) {
            return this.stub;
        }
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return 2;
    }
}
