package com.alibaba.analytics.core.logbuilder;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class GoogleAdvertisingIdClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f11060a;

    public static final class AdvertisingInterface implements IInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IBinder f11061a;

        public AdvertisingInterface(IBinder iBinder) {
            this.f11061a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f11061a;
        }

        public String getId() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f11061a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public boolean isLimitAdTrackingEnabled(boolean z12) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z12 ? 1 : 0);
                this.f11061a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f11063b;

        public a(String str, boolean z12) {
            this.f11062a = str;
            this.f11063b = z12;
        }
    }

    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11064a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LinkedBlockingQueue<IBinder> f11065b = new LinkedBlockingQueue<>();

        public final IBinder a() throws InterruptedException {
            if (this.f11064a) {
                throw new IllegalStateException();
            }
            this.f11064a = true;
            return this.f11065b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f11065b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static synchronized void a(Context context) {
        if (f11060a != null) {
            return;
        }
        try {
            b bVar = new b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, bVar, 1)) {
                try {
                    try {
                        IBinder iBinderA = bVar.a();
                        if (iBinderA != null) {
                            AdvertisingInterface advertisingInterface = new AdvertisingInterface(iBinderA);
                            f11060a = new a(advertisingInterface.getId(), advertisingInterface.isLimitAdTrackingEnabled(true));
                        }
                    } catch (Exception e12) {
                        ph.e.l("GoogleAdvertisingIdClient", e12, new Object[0]);
                    }
                    context.unbindService(bVar);
                } catch (Throwable th2) {
                    context.unbindService(bVar);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
        if (f11060a == null) {
            f11060a = new a("", true);
        }
    }
}
