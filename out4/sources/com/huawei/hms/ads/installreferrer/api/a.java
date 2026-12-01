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
    private int a = 0;
    private final Context b;
    private IPPSChannelInfoService c;
    private ServiceConnection d;

    /* JADX INFO: renamed from: com.huawei.hms.ads.installreferrer.api.a$a, reason: collision with other inner class name */
    public final class ServiceConnectionC0042a implements ServiceConnection {
        private final InstallReferrerStateListener b;

        private ServiceConnectionC0042a(@NonNull InstallReferrerStateListener installReferrerStateListener) {
            if (installReferrerStateListener == null) {
                throw new RuntimeException(" InstallReferrerServiceConnection listener is null");
            }
            this.b = installReferrerStateListener;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InstallReferrerCommons.logInfo("ReferrerClientImpl", "onServiceConnected");
            a.this.c = IPPSChannelInfoService.Stub.asInterface(iBinder);
            a.this.a = 2;
            this.b.onInstallReferrerSetupFinished(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "onServiceDisconnected");
            a.this.c = null;
            a.this.a = 0;
            this.b.onInstallReferrerServiceDisconnected();
        }
    }

    public a(@NonNull Context context) {
        this.b = context.getApplicationContext();
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public void endConnection() {
        String str;
        this.a = 3;
        if (this.d != null) {
            InstallReferrerCommons.logInfo("ReferrerClientImpl", "endConnection unbinding from service");
            try {
                this.b.unbindService(this.d);
            } catch (IllegalArgumentException unused) {
                str = "endConnection service not binding";
                InstallReferrerCommons.logWarn("ReferrerClientImpl", str);
            } catch (Exception unused2) {
                str = "endConnection Exception";
                InstallReferrerCommons.logWarn("ReferrerClientImpl", str);
            }
            this.d = null;
        }
        this.c = null;
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public ReferrerDetails getInstallReferrer() throws IOException, RemoteException {
        if (!isReady()) {
            throw new IOException("getInstallReferrer service not connected");
        }
        try {
            String channelInfo = this.c.getChannelInfo();
            if (TextUtils.isEmpty(channelInfo)) {
                throw new IOException("getInstallReferrer not found installreferrer");
            }
            return a(channelInfo);
        } catch (RemoteException e) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "getInstallReferrer RemoteException");
            this.a = 0;
            throw e;
        } catch (JSONException unused) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "getInstallReferrer JSONException");
            this.a = 0;
            throw new IOException("getInstallReferrer JSONException");
        }
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public boolean isReady() {
        return (this.a != 2 || this.c == null || this.d == null) ? false : true;
    }

    @Override // com.huawei.hms.ads.installreferrer.api.InstallReferrerClient
    public int setInstallReferrer(String str, String str2, long j, long j2) throws RemoteException, IOException {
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
                    jSONObject.put("clickTimestamp", j);
                    jSONObject.put("installTimestamp", j2);
                    this.c.setChannelInfo(str, jSONObject.toString(), 0);
                    return 0;
                } catch (RemoteException e) {
                    InstallReferrerCommons.logWarn("ReferrerClientImpl", "setInstallReferrer RemoteException");
                    this.a = 0;
                    throw e;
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
        int i = this.a;
        if (i == 1) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection is connecting");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        if (i == 3) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection is closed");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        String str = this.isTest ? "com.huawei.pps.hms.test" : "com.huawei.hwid";
        InstallReferrerCommons.logInfo("ReferrerClientImpl", "startConnection starting service setup");
        this.d = new ServiceConnectionC0042a(installReferrerStateListener);
        Intent intent = new Intent("com.huawei.android.hms.CHANNEL_SERVICE");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentServices = this.b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.a = 0;
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection service unavailable on device");
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        String str2 = serviceInfo.packageName;
        String str3 = serviceInfo.name;
        if (!str.equals(str2) || str3 == null) {
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection not found Huawei Mobie Service");
            this.a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
        } else {
            if (this.b.bindService(new Intent(intent), this.d, 1)) {
                InstallReferrerCommons.logInfo("ReferrerClientImpl", "startConnection service was bonded ok");
                return;
            }
            InstallReferrerCommons.logWarn("ReferrerClientImpl", "startConnection connection to service is blocked");
            this.a = 0;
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
