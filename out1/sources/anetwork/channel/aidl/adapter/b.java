package anetwork.channel.aidl.adapter;

import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.g;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.IRemoteNetworkGetter;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableFuture;
import anetwork.channel.aidl.ParcelableRequest;
import anetwork.channel.aidl.RemoteNetwork;
import anetwork.channel.degrade.DegradableNetworkDelegate;
import anetwork.channel.entity.j;
import anetwork.channel.http.HttpNetworkDelegate;
import anetwork.channel.i;
import anetwork.channel.k;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile RemoteNetwork f4278a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4280c;

    public b(Context context, int i10) {
        this.f4280c = context;
        this.f4279b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public static void d(k kVar) {
        x2.a aVar;
        if (kVar == null) {
            return;
        }
        kVar.c("f-netReqStart", String.valueOf(System.currentTimeMillis()));
        String strK = kVar.k();
        if (TextUtils.isEmpty(strK)) {
            g3.a.C0121a c0121a = g3.a.f13433a;
            c0121a.getClass();
            if (g3.a.f13435c && (aVar = c0121a.f13437a) != null) {
                try {
                    if (aVar.f16854a) {
                        strK = FullTraceAnalysis.getInstance().createRequest("network");
                    } else {
                        strK = null;
                    }
                } catch (Throwable th2) {
                    g3.a.f13435c = false;
                    ALog.d("anet.AnalysisFactory", "createRequest fail.", null, th2, new Object[0]);
                }
            } else {
                strK = null;
            }
        }
        kVar.c("f-traceId", strK);
        kVar.c("f-reqProcess", g.f());
    }

    public static void e(String str, Throwable th2) {
        ALog.d("anet.NetworkProxy", str, null, th2, new Object[0]);
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-103, null, "rt");
        exceptionStatistic.exceptionStack = th2.toString();
        y2.a.f17057a.commitStat(exceptionStatistic);
    }

    public Future a(k kVar, Object obj, i iVar) {
        ALog.f("anet.NetworkProxy", "networkProxy asyncSend", kVar.o(), new Object[0]);
        d(kVar);
        c(Looper.myLooper() != Looper.getMainLooper());
        ParcelableRequest parcelableRequest = new ParcelableRequest(kVar);
        ParcelableNetworkListenerWrapper parcelableNetworkListenerWrapper = new ParcelableNetworkListenerWrapper(iVar, null, obj);
        if (parcelableRequest.url == null) {
            try {
                parcelableNetworkListenerWrapper.onFinished(new DefaultFinishEvent(-102));
            } catch (RemoteException unused) {
            }
            return new a(new NetworkResponse(-102));
        }
        try {
            ParcelableFuture parcelableFutureAsyncSend = this.f4278a.asyncSend(parcelableRequest, parcelableNetworkListenerWrapper);
            a aVar = new a();
            aVar.f4276a = parcelableFutureAsyncSend;
            return aVar;
        } catch (Throwable th2) {
            try {
                parcelableNetworkListenerWrapper.onFinished(new DefaultFinishEvent(-102));
            } catch (RemoteException unused2) {
            }
            e("[asyncSend]call asyncSend exception", th2);
            return new a(new NetworkResponse(-103));
        }
    }

    public final Connection b(k kVar) {
        ALog.f("anet.NetworkProxy", "networkProxy getConnection", kVar.o(), new Object[0]);
        d(kVar);
        c(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(kVar);
        if (parcelableRequest.url == null) {
            return new ConnectionDelegate(-102);
        }
        try {
            return this.f4278a.getConnection(parcelableRequest);
        } catch (Throwable th2) {
            e("[getConnection]call getConnection method failed.", th2);
            return new ConnectionDelegate(-103);
        }
    }

    public final void c(boolean z10) {
        if (this.f4278a != null) {
            return;
        }
        boolean z11 = w3.b.f16707a;
        boolean zO = g.o();
        if (anet.channel.b.Q() && !zO) {
            this.f4278a = new HttpNetworkDelegate(this.f4280c);
            ALog.f("anet.NetworkProxy", "[initDelegateInstance] new Delegate instance in other process", null, "process", g.f());
            return;
        }
        if (w3.b.f16723q && zO) {
            c.a(this.f4280c, false);
            if (c.f4283c && this.f4278a == null) {
                this.f4278a = this.f4279b == 1 ? new DegradableNetworkDelegate(this.f4280c) : new HttpNetworkDelegate(this.f4280c);
                ALog.f("anet.NetworkProxy", "[initDelegateInstance] getNetworkInstance when binding service", null, new Object[0]);
                return;
            } else {
                g(this.f4279b);
                if (this.f4278a != null) {
                    return;
                }
            }
        } else {
            c.a(this.f4280c, z10);
            g(this.f4279b);
            if (this.f4278a != null) {
                return;
            }
        }
        if (w3.b.f16726t && zO && c.f4282b) {
            synchronized (this) {
                try {
                    if (this.f4278a == null) {
                        this.f4278a = this.f4279b == 1 ? new DegradableNetworkDelegate(this.f4280c) : new HttpNetworkDelegate(this.f4280c);
                        ALog.e("anet.NetworkProxy", "[initDelegateInstance] getNetworkInstance when bindService failed.", null, new Object[0]);
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (this) {
            try {
                if (this.f4278a == null) {
                    ALog.f("anet.NetworkProxy", "[getLocalNetworkInstance]", null, new Object[0]);
                    this.f4278a = new HttpNetworkDelegate(this.f4280c);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final NetworkResponse f(j jVar) {
        ALog.f("anet.NetworkProxy", "networkProxy syncSend", jVar.f4357l, new Object[0]);
        d(jVar);
        c(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(jVar);
        if (parcelableRequest.url == null) {
            return new NetworkResponse(-102);
        }
        try {
            return this.f4278a.syncSend(parcelableRequest);
        } catch (Throwable th2) {
            e("[syncSend]call syncSend method failed.", th2);
            return new NetworkResponse(-103);
        }
    }

    public final synchronized void g(int i10) {
        if (this.f4278a != null) {
            return;
        }
        ALog.f("anet.NetworkProxy", "[tryGetRemoteNetworkInstance] type=" + i10, null, new Object[0]);
        IRemoteNetworkGetter iRemoteNetworkGetter = c.f4281a;
        if (iRemoteNetworkGetter != null) {
            try {
                this.f4278a = iRemoteNetworkGetter.get(i10);
            } catch (Throwable th2) {
                e("[tryGetRemoteNetworkInstance]get RemoteNetwork Delegate failed.", th2);
            }
        }
    }
}
