package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import androidx.core.app.q;
import com.alibaba.aliexpresshd.home.ui.r0;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.adapter.InnerBinderAdapter;
import com.huawei.hms.adapter.OuterBinderAdapter;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.FailedBinderCallBack;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.api.IPCTransport;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.Util;
import java.sql.Timestamp;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseHmsClient implements AidlApiClient {
    protected static final int TIMEOUT_DISCONNECTED = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f46958i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicInteger f46959j = new AtomicInteger(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicInteger f46960k = new AtomicInteger(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static BinderAdapter f46961l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static BinderAdapter f46962m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f46963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f46964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClientSettings f46965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile IAIDLInvoke f46966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConnectionCallbacks f46967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final OnConnectionFailedListener f46968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f46969g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HuaweiApi.RequestHandler f46970h;
    protected String sessionId;

    public interface ConnectionCallbacks {
        public static final int CAUSE_API_CLIENT_EXPIRED = 3;
        public static final int CAUSE_NETWORK_LOST = 2;
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;

        void onConnected();

        void onConnectionSuspended(int i12);
    }

    public static final class ConnectionResultWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HuaweiApi.RequestHandler f46975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConnectionResult f46976b;

        public ConnectionResultWrapper(HuaweiApi.RequestHandler requestHandler, ConnectionResult connectionResult) {
            this.f46975a = requestHandler;
            this.f46976b = connectionResult;
        }

        public ConnectionResult getConnectionResult() {
            return this.f46976b;
        }

        public HuaweiApi.RequestHandler getRequest() {
            return this.f46975a;
        }
    }

    public interface OnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    public BaseHmsClient(Context context, ClientSettings clientSettings, OnConnectionFailedListener onConnectionFailedListener, ConnectionCallbacks connectionCallbacks) {
        this.f46963a = context;
        this.f46965c = clientSettings;
        this.f46964b = clientSettings.getAppID();
        this.f46968f = onConnectionFailedListener;
        this.f46967e = connectionCallbacks;
    }

    private BinderAdapter.BinderCallBack c() {
        return new BinderAdapter.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1
            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onBinderFailed(int i12) {
                onBinderFailed(i12, null);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onNullBinding(ComponentName componentName) {
                BaseHmsClient.this.a(1);
                BaseHmsClient.this.b(10);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                HMSLog.i("BaseHmsClient", "Enter onServiceConnected.");
                BaseHmsClient.this.connectedInternal(iBinder);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onServiceDisconnected(ComponentName componentName) {
                HMSLog.i("BaseHmsClient", "Enter onServiceDisconnected.");
                BaseHmsClient.this.a(1);
                RequestManager.getHandler().sendEmptyMessage(10013);
                if (BaseHmsClient.this.f46967e == null || (BaseHmsClient.this.f46967e instanceof HuaweiApi.RequestHandler)) {
                    return;
                }
                BaseHmsClient.this.f46967e.onConnectionSuspended(1);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onTimedDisconnected() {
                BaseHmsClient.this.a(6);
                if (BaseHmsClient.this.f46967e == null || (BaseHmsClient.this.f46967e instanceof HuaweiApi.RequestHandler)) {
                    return;
                }
                BaseHmsClient.this.f46967e.onConnectionSuspended(1);
            }

            @Override // com.huawei.hms.adapter.BinderAdapter.BinderCallBack
            public void onBinderFailed(int i12, Intent intent) {
                if (intent == null) {
                    HMSLog.i("BaseHmsClient", "onBinderFailed: intent is null!");
                    BaseHmsClient.this.a(new ConnectionResult(10, (PendingIntent) null));
                    BaseHmsClient.this.f46966d = null;
                    return;
                }
                Activity activeActivity = Util.getActiveActivity(BaseHmsClient.this.getClientSettings().getCpActivity(), BaseHmsClient.this.getContext());
                if (activeActivity == null) {
                    HMSLog.i("BaseHmsClient", "onBinderFailed: return pendingIntent to kit and cp");
                    BaseHmsClient.this.a(new ConnectionResult(10, PendingIntent.getActivity(BaseHmsClient.this.f46963a, 11, intent, 67108864)));
                    BaseHmsClient.this.f46966d = null;
                    return;
                }
                HMSLog.i("BaseHmsClient", "onBinderFailed: SDK try to resolve and reConnect!");
                long time = new Timestamp(System.currentTimeMillis()).getTime();
                FailedBinderCallBack.getInstance().setCallBack(Long.valueOf(time), new FailedBinderCallBack.BinderCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.1.1
                    @Override // com.huawei.hms.api.FailedBinderCallBack.BinderCallBack
                    public void binderCallBack(int i13) {
                        if (i13 != 0) {
                            BaseHmsClient.this.a(new ConnectionResult(10, (PendingIntent) null));
                            BaseHmsClient.this.f46966d = null;
                        }
                    }
                });
                intent.putExtra(FailedBinderCallBack.CALLER_ID, time);
                activeActivity.startActivity(intent);
            }
        };
    }

    private void d() {
        HMSLog.w("BaseHmsClient", "Failed to get service as interface, trying to unbind.");
        if (this.f46965c.isUseInnerHms()) {
            BinderAdapter binderAdapter = f46962m;
            if (binderAdapter == null) {
                HMSLog.w("BaseHmsClient", "mInnerBinderAdapter is null.");
                return;
            }
            binderAdapter.unBind();
        } else {
            BinderAdapter binderAdapter2 = f46961l;
            if (binderAdapter2 == null) {
                HMSLog.w("BaseHmsClient", "mOuterBinderAdapter is null.");
                return;
            }
            binderAdapter2.unBind();
        }
        a(1);
        b(10);
    }

    private void e() {
        if (this.f46965c.isUseInnerHms()) {
            BinderAdapter binderAdapter = f46962m;
            if (binderAdapter != null) {
                binderAdapter.unBind();
                return;
            }
            return;
        }
        BinderAdapter binderAdapter2 = f46961l;
        if (binderAdapter2 != null) {
            binderAdapter2.unBind();
        }
    }

    public final void checkConnected() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void connect(int i12) {
        a(i12, false);
    }

    public void connectedInternal(IBinder iBinder) {
        this.f46966d = IAIDLInvoke.Stub.asInterface(iBinder);
        if (this.f46966d != null) {
            onConnecting();
        } else {
            HMSLog.e("BaseHmsClient", "mService is null, try to unBind.");
            d();
        }
    }

    public final void connectionConnected() {
        a(3);
        RequestManager.getHandler().sendEmptyMessage(10011);
        ConnectionCallbacks connectionCallbacks = this.f46967e;
        if (connectionCallbacks == null || (connectionCallbacks instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        connectionCallbacks.onConnected();
    }

    public void disconnect() {
        int i12 = (this.f46965c.isUseInnerHms() ? f46960k : f46959j).get();
        r0.a(i12, "Enter disconnect, Connection Status: ", "BaseHmsClient");
        if (i12 != 1) {
            if (i12 == 3) {
                e();
                a(1);
            } else {
                if (i12 != 5) {
                    return;
                }
                b();
                a(1);
            }
        }
    }

    public BinderAdapter getAdapter() {
        HMSLog.i("BaseHmsClient", "getAdapter:isInner:" + this.f46965c.isUseInnerHms() + ", mInnerBinderAdapter:" + f46962m + ", mOuterBinderAdapter:" + f46961l);
        return this.f46965c.isUseInnerHms() ? f46962m : f46961l;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        return this.f46965c.getApiName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.f46964b;
    }

    public ClientSettings getClientSettings() {
        return this.f46965c;
    }

    public int getConnectionStatus() {
        return (this.f46965c.isUseInnerHms() ? f46960k : f46959j).get();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.f46963a;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.f46965c.getCpID();
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.f46965c.getClientPackageName();
    }

    public int getRequestHmsVersionCode() {
        return getMinApkVersion();
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public IAIDLInvoke getService() {
        return this.f46966d;
    }

    public String getServiceAction() {
        HMSPackageManager hMSPackageManager = HMSPackageManager.getInstance(this.f46963a);
        return this.f46965c.isUseInnerHms() ? hMSPackageManager.getInnerServiceAction() : hMSPackageManager.getServiceAction();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.sessionId;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public SubAppInfo getSubAppInfo() {
        return this.f46965c.getSubAppID();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        if (this.f46965c.isUseInnerHms()) {
            return f46960k.get() == 3;
        }
        return f46959j.get() == 3;
    }

    public boolean isConnecting() {
        return (this.f46965c.isUseInnerHms() ? f46960k : f46959j).get() == 5;
    }

    public void onConnecting() {
        connectionConnected();
    }

    public final void setInternalRequest(HuaweiApi.RequestHandler requestHandler) {
        this.f46970h = requestHandler;
    }

    public void setService(IAIDLInvoke iAIDLInvoke) {
        this.f46966d = iAIDLInvoke;
    }

    private void b() {
        synchronized (f46958i) {
            try {
                Handler handler = this.f46969g;
                if (handler != null) {
                    handler.removeMessages(2);
                    this.f46969g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void connect(int i12, boolean z12) {
        a(i12, z12);
    }

    public void a() {
        String innerHmsPkg = this.f46965c.getInnerHmsPkg();
        String serviceAction = getServiceAction();
        HMSLog.i("BaseHmsClient", "enter bindCoreService, packageName is " + innerHmsPkg + ", serviceAction is " + serviceAction);
        a(innerHmsPkg, serviceAction);
    }

    private void b(AvailableAdapter availableAdapter, int i12) {
        HMSLog.i("BaseHmsClient", "enter HmsCore resolution");
        if (!getClientSettings().isHasActivity()) {
            a(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(this.f46963a, i12, 0)));
            return;
        }
        Activity activeActivity = Util.getActiveActivity(getClientSettings().getCpActivity(), getContext());
        if (activeActivity != null) {
            availableAdapter.startResolution(activeActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.3
                @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                public void onComplete(int i13) {
                    if (i13 == 0) {
                        BaseHmsClient.this.a();
                    } else {
                        BaseHmsClient.this.b(i13);
                    }
                }
            });
        } else {
            b(26);
        }
    }

    private void a(String str, String str2) {
        if (this.f46965c.isUseInnerHms()) {
            f46962m = InnerBinderAdapter.getInstance(this.f46963a, str2, str);
            if (isConnected()) {
                HMSLog.i("BaseHmsClient", "The binder is already connected.");
                getAdapter().updateDelayTask();
                connectedInternal(getAdapter().getServiceBinder());
                return;
            } else {
                a(5);
                f46962m.binder(c());
                return;
            }
        }
        f46961l = OuterBinderAdapter.getInstance(this.f46963a, str2, str);
        if (isConnected()) {
            HMSLog.i("BaseHmsClient", "The binder is already connected.");
            getAdapter().updateDelayTask();
            connectedInternal(getAdapter().getServiceBinder());
        } else {
            a(5);
            f46961l.binder(c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i12) {
        HMSLog.i("BaseHmsClient", "notifyFailed result: " + i12);
        Message message = new Message();
        message.what = 10012;
        message.obj = new ConnectionResultWrapper(this.f46970h, new ConnectionResult(i12));
        RequestManager.getHandler().sendMessage(message);
        OnConnectionFailedListener onConnectionFailedListener = this.f46968f;
        if (onConnectionFailedListener == null || (onConnectionFailedListener instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        onConnectionFailedListener.onConnectionFailed(new ConnectionResult(i12));
    }

    public void a(int i12) {
        if (this.f46965c.isUseInnerHms()) {
            f46960k.set(i12);
        } else {
            f46959j.set(i12);
        }
    }

    private void a(int i12, boolean z12) {
        HMSLog.i("BaseHmsClient", "====== HMSSDK version: 60600300 ======");
        int i13 = (this.f46965c.isUseInnerHms() ? f46960k : f46959j).get();
        r0.a(i13, "Enter connect, Connection Status: ", "BaseHmsClient");
        if (z12 || !(i13 == 3 || i13 == 5)) {
            if (getMinApkVersion() > i12) {
                i12 = getMinApkVersion();
            }
            StringBuilder sbA = q.a(i12, "connect minVersion:", " packageName:");
            sbA.append(this.f46965c.getInnerHmsPkg());
            HMSLog.i("BaseHmsClient", sbA.toString());
            if (this.f46963a.getPackageName().equals(this.f46965c.getInnerHmsPkg())) {
                HMSLog.i("BaseHmsClient", "service packageName is same, bind core service return");
                a();
                return;
            }
            if (Util.isAvailableLibExist(this.f46963a)) {
                AvailableAdapter availableAdapter = new AvailableAdapter(i12);
                int iIsHuaweiMobileServicesAvailable = availableAdapter.isHuaweiMobileServicesAvailable(this.f46963a);
                r0.a(iIsHuaweiMobileServicesAvailable, "check available result: ", "BaseHmsClient");
                if (iIsHuaweiMobileServicesAvailable == 0) {
                    a();
                    return;
                }
                if (availableAdapter.isUserResolvableError(iIsHuaweiMobileServicesAvailable)) {
                    HMSLog.i("BaseHmsClient", "bindCoreService3.0 fail, start resolution now.");
                    b(availableAdapter, iIsHuaweiMobileServicesAvailable);
                    return;
                } else {
                    if (availableAdapter.isUserNoticeError(iIsHuaweiMobileServicesAvailable)) {
                        HMSLog.i("BaseHmsClient", "bindCoreService3.0 fail, start notice now.");
                        a(availableAdapter, iIsHuaweiMobileServicesAvailable);
                        return;
                    }
                    HMSLog.i("BaseHmsClient", "bindCoreService3.0 fail: " + iIsHuaweiMobileServicesAvailable + " is not resolvable.");
                    b(iIsHuaweiMobileServicesAvailable);
                    return;
                }
            }
            int iIsHuaweiMobileServicesAvailable2 = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(this.f46963a, i12);
            r0.a(iIsHuaweiMobileServicesAvailable2, "HuaweiApiAvailability check available result: ", "BaseHmsClient");
            if (iIsHuaweiMobileServicesAvailable2 == 0) {
                a();
            } else {
                b(iIsHuaweiMobileServicesAvailable2);
            }
        }
    }

    private void a(AvailableAdapter availableAdapter, int i12) {
        HMSLog.i("BaseHmsClient", "enter notice");
        if (!getClientSettings().isHasActivity()) {
            if (i12 == 29) {
                i12 = 9;
            }
            a(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(this.f46963a, i12, 0)));
        } else {
            Activity activeActivity = Util.getActiveActivity(getClientSettings().getCpActivity(), getContext());
            if (activeActivity != null) {
                availableAdapter.startNotice(activeActivity, new AvailableAdapter.AvailableCallBack() { // from class: com.huawei.hms.common.internal.BaseHmsClient.2
                    @Override // com.huawei.hms.adapter.AvailableAdapter.AvailableCallBack
                    public void onComplete(int i13) {
                        BaseHmsClient.this.b(i13);
                    }
                });
            } else {
                b(26);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ConnectionResult connectionResult) {
        HMSLog.i("BaseHmsClient", "notifyFailed result: " + connectionResult.getErrorCode());
        Message message = new Message();
        message.what = 10012;
        HuaweiApi.RequestHandler requestHandler = this.f46970h;
        this.f46970h = null;
        message.obj = new ConnectionResultWrapper(requestHandler, connectionResult);
        RequestManager.getHandler().sendMessage(message);
        OnConnectionFailedListener onConnectionFailedListener = this.f46968f;
        if (onConnectionFailedListener == null || (onConnectionFailedListener instanceof HuaweiApi.RequestHandler)) {
            return;
        }
        onConnectionFailedListener.onConnectionFailed(connectionResult);
    }
}
