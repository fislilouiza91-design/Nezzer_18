package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableFuture;
import anetwork.channel.l;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ParcelableFutureResponse extends ParcelableFuture.Stub {
    Future<l> future;
    NetworkResponse response;

    public ParcelableFutureResponse(Future<l> future) {
        this.future = future;
    }

    @Override // anetwork.channel.aidl.ParcelableFuture
    public boolean cancel(boolean z12) throws RemoteException {
        Future<l> future = this.future;
        if (future == null) {
            return true;
        }
        return future.cancel(z12);
    }

    @Override // anetwork.channel.aidl.ParcelableFuture
    public NetworkResponse get(long j12) throws RemoteException {
        Future<l> future = this.future;
        if (future == null) {
            NetworkResponse networkResponse = this.response;
            return networkResponse != null ? networkResponse : new NetworkResponse(-201);
        }
        try {
            return (NetworkResponse) future.get(j12, TimeUnit.MILLISECONDS);
        } catch (Exception e12) {
            if ("NO SUPPORT".equalsIgnoreCase(e12.getMessage())) {
                ALog.d("anet.ParcelableFutureResponse", "[get]有listener将不支持future.get()方法，如有需要请listener传入null", null, e12, new Object[0]);
            }
            return new NetworkResponse(-201);
        }
    }

    @Override // anetwork.channel.aidl.ParcelableFuture
    public boolean isCancelled() throws RemoteException {
        Future<l> future = this.future;
        if (future == null) {
            return true;
        }
        return future.isCancelled();
    }

    @Override // anetwork.channel.aidl.ParcelableFuture
    public boolean isDone() throws RemoteException {
        Future<l> future = this.future;
        if (future == null) {
            return true;
        }
        return future.isDone();
    }
}
