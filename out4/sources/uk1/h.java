package uk1;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class h {
    public final mk1.e a;
    public final k b;
    public final com.google.android.gms.cloudmessaging.a c;
    public final wk1.a<dl1.g> d;
    public final wk1.a<HeartBeatInfo> e;
    public final xk1.d f;

    public h(mk1.e eVar, k kVar, wk1.a<dl1.g> aVar, wk1.a<HeartBeatInfo> aVar2, xk1.d dVar) {
        eVar.a();
        com.google.android.gms.cloudmessaging.a aVar3 = new com.google.android.gms.cloudmessaging.a(eVar.a);
        this.a = eVar;
        this.b = kVar;
        this.c = aVar3;
        this.d = aVar;
        this.e = aVar2;
        this.f = dVar;
    }

    public final xi1.g<Bundle> a(String str, String str2, String str3, Bundle bundle) {
        int i;
        String strEncodeToString;
        HeartBeatInfo.HeartBeat heartBeatB;
        PackageInfo packageInfoD;
        bundle.putString(CommonConstant.ReqAccessTokenParam.SCOPE_LABEL, str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString(HiAnalyticsConstant.HaKey.BI_KEY_APPID, str);
        mk1.e eVar = this.a;
        eVar.a();
        bundle.putString("gmp_app_id", eVar.c.b);
        k kVar = this.b;
        synchronized (kVar) {
            try {
                if (kVar.d == 0 && (packageInfoD = kVar.d("com.google.android.gms")) != null) {
                    kVar.d = packageInfoD.versionCode;
                }
                i = kVar.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("gmsv", Integer.toString(i));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.b.a());
        bundle.putString("app_ver_name", this.b.b());
        mk1.e eVar2 = this.a;
        eVar2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(eVar2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String strA = ((xk1.g) xi1.j.a(this.f.a())).a();
            if (!TextUtils.isEmpty(strA)) {
                bundle.putString("Goog-Firebase-Installations-Auth", strA);
            }
        } catch (InterruptedException | ExecutionException unused2) {
        }
        bundle.putString("cliv", "fiid-21.1.0");
        HeartBeatInfo heartBeatInfo = this.e.get();
        dl1.g gVar = this.d.get();
        if (heartBeatInfo != null && gVar != null && (heartBeatB = heartBeatInfo.b()) != HeartBeatInfo.HeartBeat.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatB.getCode()));
            bundle.putString("Firebase-Client", gVar.a());
        }
        return this.c.a(bundle);
    }
}
