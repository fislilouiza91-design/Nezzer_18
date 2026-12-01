package com.google.android.gms.cloudmessaging;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.ali.alihadeviceevaluator.network.RemoteDeviceManager;
import com.alibaba.sdk.android.media.upload.Upload;
import com.ut.mini.UTAnalytics;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void a() {
        m mVar = (m) this.b;
        while (true) {
            synchronized (mVar) {
                try {
                    if (mVar.a != 2) {
                        return;
                    }
                    if (mVar.d.isEmpty()) {
                        mVar.c();
                        return;
                    }
                    p<?> pVar = (p) mVar.d.poll();
                    mVar.e.put(pVar.a, pVar);
                    mVar.f.b.schedule(new l(mVar, pVar), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        new StringBuilder(String.valueOf(pVar).length() + 8);
                    }
                    Context context = mVar.f.a;
                    Messenger messenger = mVar.b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = pVar.c;
                    messageObtain.arg1 = pVar.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", pVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", pVar.d);
                    messageObtain.setData(bundle);
                    try {
                        n nVar = mVar.c;
                        Messenger messenger2 = nVar.a;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            zzd zzdVar = nVar.b;
                            if (zzdVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            zzdVar.zzb(messageObtain);
                        }
                    } catch (RemoteException e) {
                        mVar.a(2, e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                g7.b bVar = (g7.b) this.b;
                if (g7.b.c() || bVar.c) {
                    return;
                }
                new RemoteDeviceManager(bVar).fetchData(bVar.b());
                bVar.c = true;
                return;
            default:
                Application application = (Application) this.b;
                if (application != null) {
                    Upload.UploadImpl.a();
                    synchronized (Upload.UploadImpl.class) {
                        try {
                            if (Upload.UploadImpl.b.a == null) {
                                Upload.UploadImpl uploadImpl = Upload.UploadImpl.b;
                                com.alibaba.sdk.android.media.upload.d.a aVar = new com.alibaba.sdk.android.media.upload.d.a();
                                aVar.a = application.getApplicationContext();
                                if (aVar.b == null) {
                                    aVar.b = ol.d.a(3);
                                }
                                uploadImpl.a = new com.alibaba.sdk.android.media.upload.d(aVar);
                            }
                            Upload.UploadImpl.b.a.getClass();
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                kl.a.a((Application) this.b);
                Application application2 = (Application) this.b;
                if (nl.b.d.compareAndSet(false, true)) {
                    nl.b bVar2 = new nl.b();
                    try {
                        Object[] objArr = new Object[0];
                        Object objInvoke = null;
                        try {
                            int i = UTAnalytics.a;
                            try {
                                objInvoke = UTAnalytics.class.getMethod("getInstance", ol.m.a(objArr)).invoke(null, objArr);
                            } catch (Throwable th2) {
                                th2.toString();
                            }
                        } catch (Throwable th3) {
                            th3.toString();
                        }
                        Object objB = ol.m.b(objInvoke, "getTracker", new Object[]{"3"});
                        bVar2.a = objB;
                        if (objB != null) {
                            nl.b.b = true;
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                    nl.b.c = bVar2;
                }
                Context applicationContext = application2.getApplicationContext();
                if (nl.d.e.compareAndSet(false, true)) {
                    new Thread((Runnable) new nl.c(applicationContext)).start();
                    return;
                }
                return;
        }
    }
}
