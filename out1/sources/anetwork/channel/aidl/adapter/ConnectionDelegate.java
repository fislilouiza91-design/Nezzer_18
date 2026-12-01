package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.ParcelableFuture;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.entity.i;
import anetwork.channel.f;
import anetwork.channel.statist.StatisticData;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import u3.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ConnectionDelegate extends Connection.Stub implements anetwork.channel.d, anetwork.channel.c, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ParcelableInputStreamImpl f4251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<String, List<String>> f4255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public StatisticData f4256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CountDownLatch f4257g = new CountDownLatch(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CountDownLatch f4258h = new CountDownLatch(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ParcelableFuture f4259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f4260j;

    public ConnectionDelegate(int i10) {
        this.f4252b = i10;
        this.f4253c = i10;
        this.f4254d = g.a(i10);
    }

    public final void a(CountDownLatch countDownLatch) throws RemoteException {
        try {
            i iVar = this.f4260j;
            if (iVar == null || countDownLatch.await(((iVar.f4333d + 1) * iVar.f4340k) + 1000, TimeUnit.MILLISECONDS)) {
                return;
            }
            ParcelableFuture parcelableFuture = this.f4259i;
            if (parcelableFuture != null) {
                parcelableFuture.cancel(true);
            }
            throw new RemoteException("wait time out");
        } catch (InterruptedException unused) {
            throw new RemoteException("thread interrupt");
        }
    }

    @Override // anetwork.channel.aidl.Connection
    public void cancel() throws RemoteException {
        ParcelableFuture parcelableFuture = this.f4259i;
        if (parcelableFuture != null) {
            parcelableFuture.cancel(true);
        }
    }

    @Override // anetwork.channel.aidl.Connection
    public Map<String, List<String>> getConnHeadFields() throws RemoteException {
        a(this.f4257g);
        return this.f4255e;
    }

    @Override // anetwork.channel.aidl.Connection
    public String getDesc() throws RemoteException {
        a(this.f4257g);
        return this.f4254d;
    }

    @Override // anetwork.channel.aidl.Connection
    public ParcelableInputStream getInputStream() throws RemoteException {
        a(this.f4258h);
        return this.f4251a;
    }

    @Override // anetwork.channel.aidl.Connection
    public int getNetErrorCode() throws RemoteException {
        a(this.f4257g);
        return this.f4253c;
    }

    @Override // anetwork.channel.aidl.Connection
    public StatisticData getStatisticData() {
        return this.f4256f;
    }

    @Override // anetwork.channel.aidl.Connection
    public int getStatusCode() throws RemoteException {
        a(this.f4257g);
        return this.f4252b;
    }

    @Override // anetwork.channel.c
    public void onFinished(anetwork.channel.g gVar, Object obj) {
        this.f4252b = gVar.getHttpCode();
        this.f4253c = gVar.getNetErrorCode();
        this.f4254d = gVar.getDesc() != null ? gVar.getDesc() : g.a(this.f4252b);
        this.f4256f = gVar.getStatisticData();
        ParcelableInputStreamImpl parcelableInputStreamImpl = this.f4251a;
        if (parcelableInputStreamImpl != null) {
            parcelableInputStreamImpl.writeEnd();
        }
        this.f4258h.countDown();
        this.f4257g.countDown();
    }

    @Override // anetwork.channel.d
    public void onInputStreamGet(ParcelableInputStream parcelableInputStream, Object obj) {
        this.f4251a = (ParcelableInputStreamImpl) parcelableInputStream;
        this.f4258h.countDown();
    }

    @Override // anetwork.channel.f
    public boolean onResponseCode(int i10, Map<String, List<String>> map, Object obj) {
        this.f4252b = i10;
        this.f4253c = i10;
        this.f4254d = g.a(i10);
        this.f4255e = map;
        this.f4257g.countDown();
        return false;
    }

    public void setFuture(ParcelableFuture parcelableFuture) {
        this.f4259i = parcelableFuture;
    }

    public ConnectionDelegate(i iVar) {
        this.f4260j = iVar;
    }
}
