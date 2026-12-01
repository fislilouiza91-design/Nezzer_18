package com.aidc.immortal;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Process;
import androidx.annotation.RequiresApi;
import com.aidc.immortal.reflect.Restriction;
import java.io.BufferedReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f6258c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Parcel f6259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IBinder f6260b;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DaemonParams f6261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f6262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e f6263c;

        public a(DaemonParams daemonParams, int i10, e eVar) {
            this.f6261a = daemonParams;
            this.f6262b = i10;
            this.f6263c = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(-1);
            Thread.currentThread().setPriority(10);
            DaemonParams daemonParams = this.f6261a;
            h.b(daemonParams.tmpDirPath, daemonParams.fileList[this.f6262b]);
            this.f6263c.c(daemonParams.apiLevel);
        }
    }

    @RequiresApi(api = 23)
    public static void a(DaemonParams daemonParams) {
        String str;
        int i10;
        e eVar = new e();
        try {
            try {
                Class<?> cls = Class.forName(com.aidc.immortal.a.a("YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2VyTmF0aXZl"));
                IInterface iInterface = (IInterface) Restriction.getDeclaredMethod(cls, com.aidc.immortal.a.a("Z2V0RGVmYXVsdA=="), new Class[0]).invoke(cls, new Object[0]);
                eVar.f6260b = iInterface != null ? iInterface.asBinder() : null;
                while (true) {
                    String[] strArr = daemonParams.fileList;
                    if (i10 >= strArr.length) {
                        h.b(daemonParams.tmpDirPath, strArr[0]);
                        eVar.c(daemonParams.apiLevel);
                        Process.killProcess(Process.myPid());
                        return;
                    }
                    i.c(new a(daemonParams, i10, eVar));
                    i10++;
                }
            } catch (Throwable th2) {
                KLog.d("e", "initAmsBinder error", th2, new Object[0]);
            }
            Method declaredMethod = Restriction.getDeclaredMethod(Process.class, com.aidc.immortal.a.a("c2V0QXJnVjA="), String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, str);
        } catch (Throwable th3) {
            KLog.d("e", "setArgV0 error", th3, new Object[0]);
        }
        str = daemonParams.processName;
        Uri uri = daemonParams.contentUri;
        int i11 = daemonParams.apiLevel;
        Parcel parcelObtain = Parcel.obtain();
        eVar.f6259a = parcelObtain;
        parcelObtain.writeInterfaceToken(com.aidc.immortal.a.a("YW5kcm9pZC5hcHAuSUFjdGl2aXR5TWFuYWdlcg=="));
        eVar.f6259a.writeTypedObject(uri, 0);
        eVar.f6259a.writeInt(Process.myPid() / 100000);
        if (i11 > 29) {
            eVar.f6259a.writeTypedObject(null, 0);
        }
        DaemonNative.nativeSetSid();
        i10 = 1;
    }

    public static String b(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb2.append(line);
            sb2.append("\n");
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    public final void c(int i10) {
        int i11;
        Field declaredField;
        if (this.f6260b == null) {
            KLog.e("e", "mRemote == null", new Object[0]);
            return;
        }
        KLog.c("e", "transact", new Object[0]);
        if (f6258c == -1) {
            try {
                Class<?> cls = Class.forName(com.aidc.immortal.a.a("YW5kcm9pZC5hcHAuSUFjdGl2aXR5TWFuYWdlciRTdHVi"));
                if (i10 <= 29) {
                    declaredField = Restriction.getDeclaredField(cls, com.aidc.immortal.a.a("VFJBTlNBQ1RJT05fZ2V0UHJvdmlkZXJNaW1lVHlwZQ=="));
                } else {
                    declaredField = i10 < 34 ? Restriction.getDeclaredField(cls, com.aidc.immortal.a.a("VFJBTlNBQ1RJT05fZ2V0UHJvdmlkZXJNaW1lVHlwZUFzeW5j")) : Restriction.getDeclaredField(cls, com.aidc.immortal.a.a("VFJBTlNBQ1RJT05fZ2V0TWltZVR5cGVGaWx0ZXJBc3luYw=="));
                }
                declaredField.setAccessible(true);
                i11 = declaredField.getInt(cls);
            } catch (Throwable unused) {
                i11 = 36;
            }
            f6258c = i11;
        }
        try {
            if (i10 >= 29) {
                this.f6260b.transact(f6258c, this.f6259a, null, 1);
            } else {
                Parcel parcelObtain = Parcel.obtain();
                this.f6260b.transact(f6258c, this.f6259a, Parcel.obtain(), 0);
                parcelObtain.readException();
                parcelObtain.recycle();
            }
        } catch (Throwable th2) {
            KLog.d("e", "startProvider error", th2, new Object[0]);
        }
    }
}
