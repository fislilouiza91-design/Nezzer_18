package com.huawei.hms.ads.installreferrer.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.hms.ads.installreferrer.aidl.IPPSChannelInfoService;
import com.huawei.hms.ads.installreferrer.commons.InstallReferrerCommons;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class a extends InstallReferrerClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f46824a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f46825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IPPSChannelInfoService f46826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServiceConnection f46827d;

    /* JADX INFO: renamed from: com.huawei.hms.ads.installreferrer.api.a$a, reason: collision with other inner class name */
    public final class ServiceConnectionC0387a implements ServiceConnection {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InstallReferrerStateListener f46829b;

        private ServiceConnectionC0387a(@NonNull InstallReferrerStateListener installReferrerStateListener) {
            if (installReferrerStateListener == null) {
                throw new RuntimeException(" InstallReferrerServiceConnection listener is null");
            }
            this.f46829b = installReferrerStateListener;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InstallReferrerCommons.logInfo("ReferrerClientImpl", "onServiceConnected");
            a.this.f46826c = IPPSChannelInfoService.Stub.asInterface(iBinder);
            a.this.f46824a = 2;
            this.f46829b.onInstallReferrerSetupFinished(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "onServiceDisconnected");
            a.this.f46826c = null;
            a.this.f46824a = 0;
            this.f46829b.onInstallReferrerServiceDisconnected();
        }
    }

    public a(@NonNull Context context) {
        this.f46825b = context.getApplicationContext();
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public void endConnection() {
        String str;
        this.f46824a = 3;
        if (this.f46827d != null) {
            InstallReferrerCommons.logInfo("ReferrerClientImpl", "endConnection unbinding from service");
            try {
                this.f46825b.unbindService(this.f46827d);
            } catch (IllegalArgumentException unused) {
                str = "endConnection service not binding";
                InstallReferrerCommons.logWarn("ReferrerClientImpl", str);
            } catch (Exception unused2) {
                str = "endConnection Exception";
                InstallReferrerCommons.logWarn("ReferrerClientImpl", str);
            }
            this.f46827d = null;
        }
        this.f46826c = null;
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public ReferrerDetails getInstallReferrer() throws IOException, RemoteException {
        if (!isReady()) {
            throw new IOException("getInstallReferrer service not connected");
        }
        try {
            String channelInfo = this.f46826c.getChannelInfo();
            if (TextUtils.isEmpty(channelInfo)) {
                throw new IOException("getInstallReferrer not found installreferrer");
            }
            return a(channelInfo);
        } catch (RemoteException e12) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "getInstallReferrer RemoteException");
            this.f46824a = 0;
            throw e12;
        } catch (JSONException unused) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "getInstallReferrer JSONException");
            this.f46824a = 0;
            throw new IOException("getInstallReferrer JSONException");
        }
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public boolean isReady() {
        return (this.f46824a != 2 || this.f46826c == null || this.f46827d == null) ? false : true;
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public int setInstallReferrer(String str, String str2, long j12, long j13) throws RemoteException, IOException {
        String str3;
        if (TextUtils.isEmpty(str)) {
            str3 = "setInstallReferrer pkgName is empty";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                if (!isReady()) {
                    InstallReferrerCommons.logWarn("ReferrerClientImpl", "setInstallReferrer Service not connected");
                    throw new IOException("setInstallReferrer Service not connected");
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(RemoteMessageConst.Notification.CHANNEL_ID, str2);
                    jSONObject.put("clickTimestamp", j12);
                    jSONObject.put("installTimestamp", j13);
                    this.f46826c.setChannelInfo(str, jSONObject.toString(), 0);
                    return 0;
                } catch (RemoteException e12) {
                    InstallReferrerCommons.logWarn("ReferrerClientImpl", "setInstallReferrer RemoteException");
                    this.f46824a = 0;
                    throw e12;
                } catch (JSONException unused) {
                    InstallReferrerCommons.logWarn("ReferrerClientImpl", "setInstallReferrer JSONException");
                    throw new IOException("Parse json exception");
                }
            }
            str3 = "setInstallReferrer referrer  is empty";
        }
        InstallReferrerCommons.logWarn("ReferrerClientImpl", str3);
        return -1;
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public void startConnection(@NonNull InstallReferrerStateListener installReferrerStateListener) {
        ServiceInfo serviceInfo;
        if (isReady()) {
            InstallReferrerCommons.logInfo("ReferrerClientImpl", "startConnection service connection is conneted");
            installReferrerStateListener.onInstallReferrerSetupFinished(0);
            return;
        }
        int i12 = this.f46824a;
        if (i12 == 1) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection is connecting");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        if (i12 == 3) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection is closed");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        String str = this.isTest ? "com.huawei.pps.hms.test" : "com.huawei.hwid";
        InstallReferrerCommons.logInfo("ReferrerClientImpl", "startConnection starting service setup");
        this.f46827d = new ServiceConnectionC0387a(installReferrerStateListener);
        Intent intent = new Intent("com.huawei.android.hms.CHANNEL_SERVICE");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentServices = this.f46825b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f46824a = 0;
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection service unavailable on device");
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        String str2 = serviceInfo.packageName;
        String str3 = serviceInfo.name;
        if (!str.equals(str2) || str3 == null) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection not found Huawei Mobie Service");
            this.f46824a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
        } else {
            if (this.f46825b.bindService(new Intent(intent), this.f46827d, 1)) {
                InstallReferrerCommons.logInfo("ReferrerClientImpl", "startConnection service was bonded ok");
                return;
            }
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection connection to service is blocked");
            this.f46824a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(1);
        }
    }

    private ReferrerDetails a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("channelInfo");
        long jOptLong = jSONObject.optLong("installTimestamp", 0L);
        long jOptLong2 = jSONObject.optLong("clickTimestamp", 0L);
        String strOptString2 = jSONObject.optString("grsCountryCode");
        ReferrerDetails referrerDetails = new ReferrerDetails(strOptString, jOptLong2, jOptLong);
        referrerDetails.setGrsCountryCode(strOptString2);
        return referrerDetails;
    }
}
