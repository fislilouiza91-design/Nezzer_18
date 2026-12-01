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
    public Context f4783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DegradableNetworkDelegate f4784b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpNetworkDelegate f4785c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f4786d = false;
    IRemoteNetworkGetter.Stub stub = new IRemoteNetworkGetter.Stub() { // from class: anetwork.channel.aidl.NetworkService.2
        @Override // anetwork.channel.aidl.IRemoteNetworkGetter
        public RemoteNetwork get(int i12) throws RemoteException {
            NetworkService.access$000(NetworkService.this);
            return i12 == 1 ? NetworkService.this.f4784b : NetworkService.this.f4785c;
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
            if (networkService.f4786d) {
                return;
            }
            networkService.f4784b = new DegradableNetworkDelegate(networkService.f4783a);
            networkService.f4785c = new HttpNetworkDelegate(networkService.f4783a);
            networkService.f4786d = true;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.f4783a = getApplicationContext();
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
    public int onStartCommand(Intent intent, int i12, int i13) {
        return 2;
    }
}
