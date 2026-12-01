package com.alibaba.analytics.core.logbuilder;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class GoogleAdvertisingIdClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f8953a;

    public static final class AdvertisingInterface implements IInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IBinder f8954a;

        public AdvertisingInterface(IBinder iBinder) {
            this.f8954a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f8954a;
        }

        public String getId() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f8954a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public boolean isLimitAdTrackingEnabled(boolean z10) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z10 ? 1 : 0);
                this.f8954a.transact(2, parcelObtain, parcelObtain2, 0);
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
        public final String f8955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f8956b;

        public a(String str, boolean z10) {
            this.f8955a = str;
            this.f8956b = z10;
        }
    }

    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8957a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LinkedBlockingQueue<IBinder> f8958b = new LinkedBlockingQueue<>();

        public final IBinder a() throws InterruptedException {
            if (this.f8957a) {
                throw new IllegalStateException();
            }
            this.f8957a = true;
            return this.f8958b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f8958b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static synchronized void a(Context context) {
        if (f8953a != null) {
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
                            f8953a = new a(advertisingInterface.getId(), advertisingInterface.isLimitAdTrackingEnabled(true));
                        }
                    } catch (Exception e10) {
                        ph.e.l("GoogleAdvertisingIdClient", e10, new Object[0]);
                    }
                    context.unbindService(bVar);
                } catch (Throwable th2) {
                    context.unbindService(bVar);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
        if (f8953a == null) {
            f8953a = new a(CodeInputView.EMPTY_TEXT, true);
        }
    }
}
