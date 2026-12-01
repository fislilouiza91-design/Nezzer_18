package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableFuture;
import anetwork.channel.l;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Future<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ParcelableFuture f4276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NetworkResponse f4277b;

    public a(NetworkResponse networkResponse) {
        this.f4277b = networkResponse;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        ParcelableFuture parcelableFuture = this.f4276a;
        if (parcelableFuture == null) {
            return false;
        }
        try {
            return parcelableFuture.cancel(z10);
        } catch (RemoteException e10) {
            ALog.g("anet.FutureResponse", "[cancel]", null, e10, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public final l get() throws ExecutionException, InterruptedException {
        NetworkResponse networkResponse = this.f4277b;
        if (networkResponse != null) {
            return networkResponse;
        }
        ParcelableFuture parcelableFuture = this.f4276a;
        if (parcelableFuture != null) {
            try {
                return parcelableFuture.get(20000L);
            } catch (RemoteException e10) {
                ALog.g("anet.FutureResponse", "[get]", null, e10, new Object[0]);
            }
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        try {
            return this.f4276a.isCancelled();
        } catch (RemoteException e10) {
            ALog.g("anet.FutureResponse", "[isCancelled]", null, e10, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        try {
            return this.f4276a.isDone();
        } catch (RemoteException e10) {
            ALog.g("anet.FutureResponse", "[isDone]", null, e10, new Object[0]);
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public final l get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        NetworkResponse networkResponse = this.f4277b;
        if (networkResponse != null) {
            return networkResponse;
        }
        ParcelableFuture parcelableFuture = this.f4276a;
        if (parcelableFuture != null) {
            try {
                return parcelableFuture.get(j10);
            } catch (RemoteException e10) {
                ALog.g("anet.FutureResponse", "[get(long timeout, TimeUnit unit)]", null, e10, new Object[0]);
            }
        }
        return null;
    }
}
