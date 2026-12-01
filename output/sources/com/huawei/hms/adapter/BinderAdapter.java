package com.huawei.hms.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.api.BindingFailedResolution;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BinderAdapter implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f46783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f46784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f46785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BinderCallBack f46786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IBinder f46787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f46788f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f46789g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f46790h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f46791i = null;

    public interface BinderCallBack {
        void onBinderFailed(int i12);

        void onBinderFailed(int i12, Intent intent);

        void onNullBinding(ComponentName componentName);

        void onServiceConnected(ComponentName componentName, IBinder iBinder);

        void onServiceDisconnected(ComponentName componentName);

        void onTimedDisconnected();
    }

    public BinderAdapter(Context context, String str, String str2) {
        this.f46783a = context;
        this.f46784b = str;
        this.f46785c = str2;
    }

    private void c() {
        if (TextUtils.isEmpty(this.f46784b) || TextUtils.isEmpty(this.f46785c)) {
            g();
        }
        Intent intent = new Intent(this.f46784b);
        intent.setPackage(this.f46785c);
        synchronized (this.f46788f) {
            try {
                if (this.f46783a.bindService(intent, this, 1)) {
                    i();
                } else {
                    this.f46789g = true;
                    g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        BinderCallBack binderCallBackH = h();
        if (binderCallBackH != null) {
            binderCallBackH.onBinderFailed(-1);
        }
    }

    private void e() {
        synchronized (this.f46788f) {
            try {
                Handler handler = this.f46790h;
                if (handler != null) {
                    handler.removeMessages(a());
                    this.f46790h = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void f() {
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.adapter.BinderAdapter.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message == null || message.what != BinderAdapter.this.b()) {
                    return false;
                }
                HMSLog.i("BinderAdapter", "The serviceConnection has been bind for 60s, need to unbind.");
                BinderAdapter.this.unBind();
                BinderCallBack binderCallBackH = BinderAdapter.this.h();
                if (binderCallBackH == null) {
                    return true;
                }
                binderCallBackH.onTimedDisconnected();
                return true;
            }
        });
        this.f46791i = handler;
        handler.sendEmptyMessageDelayed(b(), 1800000L);
    }

    private void g() {
        HMSLog.e("BinderAdapter", "In connect, bind core service fail");
        ComponentName componentName = new ComponentName(this.f46783a.getApplicationInfo().packageName, "com.huawei.hms.activity.BridgeActivity");
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra(BridgeActivity.EXTRA_DELEGATE_CLASS_NAME, BindingFailedResolution.class.getName());
        BinderCallBack binderCallBackH = h();
        if (binderCallBackH != null) {
            binderCallBackH.onBinderFailed(-1, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BinderCallBack h() {
        return this.f46786d;
    }

    private void i() {
        Handler handler = this.f46790h;
        if (handler != null) {
            handler.removeMessages(a());
        } else {
            this.f46790h = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.adapter.BinderAdapter.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (message == null || message.what != BinderAdapter.this.a()) {
                        return false;
                    }
                    HMSLog.e("BinderAdapter", "In connect, bind core service time out");
                    BinderAdapter.this.d();
                    return true;
                }
            });
        }
        this.f46790h.sendEmptyMessageDelayed(a(), 10000L);
    }

    private void j() {
        HMSLog.d("BinderAdapter", "removeDelayDisconnectTask.");
        synchronized (BinderAdapter.class) {
            try {
                Handler handler = this.f46791i;
                if (handler != null) {
                    handler.removeMessages(b());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int a() {
        return 0;
    }

    public int b() {
        return 0;
    }

    public void binder(BinderCallBack binderCallBack) {
        if (binderCallBack == null) {
            return;
        }
        this.f46786d = binderCallBack;
        c();
    }

    public String getServiceAction() {
        return this.f46784b;
    }

    public IBinder getServiceBinder() {
        return this.f46787e;
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        HMSLog.e("BinderAdapter", "Enter onNullBinding, than unBind.");
        if (this.f46789g) {
            this.f46789g = false;
            return;
        }
        unBind();
        e();
        BinderCallBack binderCallBackH = h();
        if (binderCallBackH != null) {
            binderCallBackH.onNullBinding(componentName);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.i("BinderAdapter", "BinderAdapter Enter onServiceConnected.");
        this.f46787e = iBinder;
        e();
        BinderCallBack binderCallBackH = h();
        if (binderCallBackH != null) {
            binderCallBackH.onServiceConnected(componentName, iBinder);
        }
        f();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.i("BinderAdapter", "Enter onServiceDisconnected.");
        BinderCallBack binderCallBackH = h();
        if (binderCallBackH != null) {
            binderCallBackH.onServiceDisconnected(componentName);
        }
        j();
    }

    public void unBind() {
        Util.unBindServiceCatchException(this.f46783a, this);
    }

    public void updateDelayTask() {
        HMSLog.d("BinderAdapter", "updateDelayTask.");
        synchronized (BinderAdapter.class) {
            try {
                Handler handler = this.f46791i;
                if (handler != null) {
                    handler.removeMessages(b());
                    this.f46791i.sendEmptyMessageDelayed(b(), 1800000L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
