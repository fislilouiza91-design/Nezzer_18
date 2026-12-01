package mtopsdk.common.util;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import mtopsdk.mtop.util.e;
import mtopsdk.xstate.XStateService;
import mtopsdk.xstate.aidl.IXState;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<T extends IInterface> {
    public String b;
    public volatile T a = null;
    public final byte[] c = new byte[0];
    public volatile boolean d = false;
    public volatile boolean e = false;
    public final ServiceConnectionC0125a f = new ServiceConnectionC0125a();

    /* JADX INFO: renamed from: mtopsdk.common.util.a$a, reason: collision with other inner class name */
    public class ServiceConnectionC0125a implements ServiceConnection {
        public ServiceConnectionC0125a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (a.this.c) {
                try {
                    try {
                        if (TextUtils.isEmpty(a.this.b)) {
                            a aVar = a.this;
                            aVar.getClass();
                            aVar.b = "IXState";
                        }
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.AsyncServiceBinder", null, "[onServiceConnected] Service connected called. interfaceName =" + a.this.b);
                        }
                        a.this.getClass();
                        for (Class<?> cls : IXState.class.getDeclaredClasses()) {
                            if (cls.getSimpleName().equals("Stub")) {
                                a.this.a = (T) cls.getDeclaredMethod("asInterface", IBinder.class).invoke(cls, iBinder);
                            }
                        }
                    } catch (Exception unused) {
                        a.this.d = true;
                        if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                            TBSdkLog.i("mtopsdk.AsyncServiceBinder", null, "[onServiceConnected] Service bind failed. mBindFailed=" + a.this.d + ",interfaceName=" + a.this.b);
                        }
                    }
                    if (a.this.a != null) {
                        a.this.d = false;
                        ((mtopsdk.xstate.b.a) a.this).getClass();
                        mtopsdk.xstate.b.d.compareAndSet(true, false);
                        e.h(new mtopsdk.xstate.a());
                    }
                    a.this.e = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (a.this.c) {
                try {
                    try {
                        if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                            if (TextUtils.isEmpty(a.this.b)) {
                                a aVar = a.this;
                                aVar.getClass();
                                aVar.b = "IXState";
                            }
                            TBSdkLog.i("mtopsdk.AsyncServiceBinder", null, "[onServiceDisconnected] Service disconnected called,interfaceName=" + a.this.b);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Exception unused) {
                }
                a.this.a = null;
                a.this.e = false;
            }
        }
    }

    @TargetApi(4)
    public final void a(Context context) {
        if (this.a != null || context == null || this.d || this.e) {
            return;
        }
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g("mtopsdk.AsyncServiceBinder", null, "[asyncBind] mContext=" + context + ",mBindFailed= " + this.d + ",mBinding=" + this.e);
        }
        this.e = true;
        try {
            if (TextUtils.isEmpty(this.b)) {
                this.b = "IXState";
            }
            if (TBSdkLog.h(logEnable)) {
                TBSdkLog.g("mtopsdk.AsyncServiceBinder", null, "[asyncBind]try to bind service for " + this.b);
            }
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) XStateService.class);
            intent.setAction(IXState.class.getName());
            intent.setPackage(context.getPackageName());
            intent.addCategory("android.intent.category.DEFAULT");
            boolean zBindService = context.bindService(intent, this.f, 1);
            if (TBSdkLog.h(logEnable)) {
                TBSdkLog.g("mtopsdk.AsyncServiceBinder", null, "[asyncBind]use intent bind service ret=" + zBindService + " for interfaceName=" + this.b);
            }
            this.d = !zBindService;
        } catch (Throwable th) {
            this.d = true;
            TBSdkLog.e("mtopsdk.AsyncServiceBinder", null, "[asyncBind] use intent bind service failed. mBindFailed=" + this.d + ",interfaceName = " + this.b, th);
        }
        if (this.d) {
            this.e = false;
        }
    }
}
