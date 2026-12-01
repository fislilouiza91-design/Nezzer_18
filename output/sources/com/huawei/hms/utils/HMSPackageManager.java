package com.huawei.hms.utils;

import ag0.i;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.log.HMSLog;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HMSPackageManager {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static HMSPackageManager f47711m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f47712n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f47713o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f47714p = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f47715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PackageManagerHelper f47716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f47718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f47721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f47722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f47723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f47724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f47725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f47726l;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HMSLog.i("HMSPackageManager", "enter asyncOnceCheckMDMState");
            Iterator<ResolveInfo> it = HMSPackageManager.this.f47715a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128).iterator();
            while (it.hasNext()) {
                if ("com.huawei.hwid".equals(it.next().serviceInfo.applicationInfo.packageName)) {
                    HMSPackageManager.this.c();
                }
            }
            HMSLog.i("HMSPackageManager", "quit asyncOnceCheckMDMState");
        }
    }

    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f47728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f47729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f47730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f47731d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f47732e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f47733f;

        public b(String str, String str2, String str3, String str4, String str5, long j12) {
            this.f47728a = str;
            this.f47729b = str2;
            this.f47730c = str3;
            this.f47731d = str4;
            this.f47732e = str5;
            this.f47733f = Long.valueOf(j12);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return TextUtils.equals(this.f47732e, bVar.f47732e) ? this.f47733f.compareTo(bVar.f47733f) : this.f47732e.compareTo(bVar.f47732e);
        }
    }

    public HMSPackageManager(Context context) {
        this.f47715a = context;
        this.f47716b = new PackageManagerHelper(context);
    }

    public static HMSPackageManager getInstance(Context context) {
        synchronized (f47712n) {
            try {
                if (f47711m == null) {
                    if (context.getApplicationContext() != null) {
                        f47711m = new HMSPackageManager(context.getApplicationContext());
                    } else {
                        f47711m = new HMSPackageManager(context);
                    }
                    f47711m.j();
                    f47711m.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f47711m;
    }

    public final int c() {
        synchronized (f47714p) {
            try {
                HMSLog.i("HMSPackageManager", "enter checkHmsIsSpoof");
                long packageFirstInstallTime = this.f47716b.getPackageFirstInstallTime("com.huawei.hwid");
                if (this.f47724j != 3 && this.f47725k == packageFirstInstallTime) {
                    HMSLog.i("HMSPackageManager", "quit checkHmsIsSpoof cached state: " + a(this.f47724j));
                    return this.f47724j;
                }
                this.f47724j = b() ? 2 : 1;
                this.f47725k = this.f47716b.getPackageFirstInstallTime("com.huawei.hwid");
                HMSLog.i("HMSPackageManager", "quit checkHmsIsSpoof state: " + a(this.f47724j));
                return this.f47724j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        synchronized (f47713o) {
            this.f47720f = null;
            this.f47721g = null;
            this.f47722h = null;
            this.f47723i = 0;
        }
    }

    public final void e() {
        synchronized (f47713o) {
            this.f47717c = null;
            this.f47718d = null;
            this.f47719e = 0;
        }
    }

    public final Pair<String, String> f() {
        List<ResolveInfo> listQueryIntentServices = this.f47715a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
        if (listQueryIntentServices.size() == 0) {
            return null;
        }
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            String str = resolveInfo.serviceInfo.applicationInfo.packageName;
            String packageSignature = this.f47716b.getPackageSignature(str);
            if (this.f47716b.getPackageVersionCode(str) < 30000000) {
                return new Pair<>(str, packageSignature);
            }
            Bundle bundle = resolveInfo.serviceInfo.metaData;
            if (bundle == null) {
                HMSLog.e("HMSPackageManager", "skip package " + str + " for metadata is null");
            } else if (!bundle.containsKey("hms_app_signer")) {
                HMSLog.e("HMSPackageManager", "skip package " + str + " for no signer");
            } else if (!bundle.containsKey("hms_app_cert_chain")) {
                HMSLog.e("HMSPackageManager", "skip package " + str + " for no cert chain");
            } else {
                if (a(com.aliexpress.framework.base.a.a(str, ContainerUtils.FIELD_DELIMITER, packageSignature), bundle.getString("hms_app_signer"), bundle.getString("hms_app_cert_chain"))) {
                    return new Pair<>(str, packageSignature);
                }
                HMSLog.e("HMSPackageManager", "checkSigner failed");
            }
        }
        return null;
    }

    public final Pair<String, String> g() {
        Pair<String, String> pairF = f();
        if (pairF != null) {
            HMSLog.i("HMSPackageManager", "aidlService pkgName: " + ((String) pairF.first));
            this.f47722h = "com.huawei.hms.core.aidlservice";
            return pairF;
        }
        ArrayList<b> arrayListH = h();
        if (arrayListH == null) {
            HMSLog.e("HMSPackageManager", "PackagePriorityInfo list is null");
            return null;
        }
        for (b bVar : arrayListH) {
            String str = bVar.f47728a;
            String str2 = bVar.f47729b;
            String str3 = bVar.f47730c;
            String str4 = bVar.f47731d;
            String packageSignature = this.f47716b.getPackageSignature(str);
            if (a(str + ContainerUtils.FIELD_DELIMITER + packageSignature + ContainerUtils.FIELD_DELIMITER + str2, str3, str4)) {
                StringBuilder sbC = i.c("result: ", str, AVFSCacheConstants.COMMA_SEP, str2, AVFSCacheConstants.COMMA_SEP);
                sbC.append(bVar.f47733f);
                HMSLog.i("HMSPackageManager", sbC.toString());
                this.f47722h = PackageConstants.GENERAL_SERVICES_ACTION;
                b(str2);
                return new Pair<>(str, packageSignature);
            }
        }
        return null;
    }

    public String getHMSFingerprint() {
        String str = this.f47718d;
        return str == null ? "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05" : str;
    }

    public String getHMSPackageName() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageName");
        refresh();
        String str = this.f47717c;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f47716b.getPackageStates(str))) {
                HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                i();
            }
            String str2 = this.f47717c;
            if (str2 != null) {
                return str2;
            }
        }
        if (!PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f47716b.getPackageStates("com.huawei.hwid"))) {
            "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(this.f47716b.getPackageSignature("com.huawei.hwid"));
        }
        return "com.huawei.hwid";
    }

    public String getHMSPackageNameForMultiService() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageNameForMultiService");
        refreshForMultiService();
        String str = this.f47720f;
        if (str == null) {
            return "com.huawei.hwid";
        }
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f47716b.getPackageStates(str))) {
            HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
            j();
        }
        String str2 = this.f47720f;
        return str2 != null ? str2 : "com.huawei.hwid";
    }

    public PackageManagerHelper.PackageStates getHMSPackageStates() {
        synchronized (f47712n) {
            refresh();
            PackageManagerHelper.PackageStates packageStates = this.f47716b.getPackageStates(this.f47717c);
            PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
            if (packageStates == packageStates2) {
                e();
                return packageStates2;
            }
            if ("com.huawei.hwid".equals(this.f47717c) && c() == 1) {
                return PackageManagerHelper.PackageStates.SPOOF;
            }
            return (packageStates != PackageManagerHelper.PackageStates.ENABLED || this.f47718d.equals(this.f47716b.getPackageSignature(this.f47717c))) ? packageStates : packageStates2;
        }
    }

    public PackageManagerHelper.PackageStates getHMSPackageStatesForMultiService() {
        synchronized (f47712n) {
            refreshForMultiService();
            PackageManagerHelper.PackageStates packageStates = this.f47716b.getPackageStates(this.f47720f);
            PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
            if (packageStates == packageStates2) {
                d();
                return packageStates2;
            }
            if ("com.huawei.hwid".equals(this.f47720f) && c() == 1) {
                return PackageManagerHelper.PackageStates.SPOOF;
            }
            return (packageStates != PackageManagerHelper.PackageStates.ENABLED || this.f47721g.equals(this.f47716b.getPackageSignature(this.f47720f))) ? packageStates : packageStates2;
        }
    }

    public int getHmsMultiServiceVersion() {
        return this.f47716b.getPackageVersionCode(getHMSPackageNameForMultiService());
    }

    public int getHmsVersionCode() {
        return this.f47716b.getPackageVersionCode(getHMSPackageName());
    }

    public String getInnerServiceAction() {
        return PackageConstants.INTERNAL_SERVICES_ACTION;
    }

    public String getServiceAction() {
        return !TextUtils.isEmpty(this.f47722h) ? this.f47722h : "com.huawei.hms.core.aidlservice";
    }

    public final ArrayList<b> h() {
        List<ResolveInfo> listQueryIntentServices = this.f47715a.getPackageManager().queryIntentServices(new Intent(PackageConstants.GENERAL_SERVICES_ACTION), 128);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            HMSLog.e("HMSPackageManager", "resolveInfoList is null or empty");
            return null;
        }
        ArrayList<b> arrayList = new ArrayList<>();
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            String str = resolveInfo.serviceInfo.applicationInfo.packageName;
            long packageFirstInstallTime = this.f47716b.getPackageFirstInstallTime(str);
            Bundle bundle = resolveInfo.serviceInfo.metaData;
            if (bundle == null) {
                HMSLog.e("HMSPackageManager", "package " + str + " get metaData is null");
            } else {
                String strA = a(bundle, "hms_app_checker_config");
                String strA2 = a(strA);
                if (TextUtils.isEmpty(strA2)) {
                    HMSLog.i("HMSPackageManager", "get priority fail. hmsCheckerCfg: " + strA);
                } else {
                    String strA3 = a(bundle, "hms_app_signer_v2");
                    if (TextUtils.isEmpty(strA3)) {
                        HMSLog.i("HMSPackageManager", "get signerV2 fail.");
                    } else {
                        String strA4 = a(bundle, "hms_app_cert_chain");
                        if (TextUtils.isEmpty(strA4)) {
                            HMSLog.i("HMSPackageManager", "get certChain fail.");
                        } else {
                            StringBuilder sbC = i.c("add: ", str, AVFSCacheConstants.COMMA_SEP, strA, AVFSCacheConstants.COMMA_SEP);
                            sbC.append(packageFirstInstallTime);
                            HMSLog.i("HMSPackageManager", sbC.toString());
                            arrayList.add(new b(str, strA, strA3, strA4, strA2, packageFirstInstallTime));
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public boolean hmsVerHigherThan(int i12) {
        if (this.f47719e >= i12 || !k()) {
            return true;
        }
        int packageVersionCode = this.f47716b.getPackageVersionCode(getHMSPackageName());
        this.f47719e = packageVersionCode;
        return packageVersionCode >= i12;
    }

    public final void i() {
        synchronized (f47713o) {
            try {
                Pair<String, String> pairF = f();
                if (pairF == null) {
                    HMSLog.e("HMSPackageManager", "<initHmsPackageInfo> Failed to find HMS apk");
                    e();
                    return;
                }
                this.f47717c = (String) pairF.first;
                this.f47718d = (String) pairF.second;
                this.f47719e = this.f47716b.getPackageVersionCode(getHMSPackageName());
                HMSLog.i("HMSPackageManager", "<initHmsPackageInfo> Succeed to find HMS apk: " + this.f47717c + " version: " + this.f47719e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean isApkNeedUpdate(int i12) {
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", target version requirements: " + i12);
        return hmsVersionCode < i12;
    }

    public boolean isApkUpdateNecessary(int i12) {
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", minimum version requirements: " + i12);
        return k() && hmsVersionCode < i12;
    }

    public boolean isUseOldCertificate() {
        return this.f47726l;
    }

    public final void j() {
        synchronized (f47713o) {
            try {
                Pair<String, String> pairG = g();
                if (pairG == null) {
                    HMSLog.e("HMSPackageManager", "<initHmsPackageInfoForMultiService> Failed to find HMS apk");
                    d();
                    return;
                }
                this.f47720f = (String) pairG.first;
                this.f47721g = (String) pairG.second;
                this.f47723i = this.f47716b.getPackageVersionCode(getHMSPackageNameForMultiService());
                HMSLog.i("HMSPackageManager", "<initHmsPackageInfoForMultiService> Succeed to find HMS apk: " + this.f47720f + " version: " + this.f47723i);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean k() {
        Bundle bundle;
        PackageManager packageManager = this.f47715a.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to get 'PackageManager' instance.");
            return true;
        }
        try {
            if (TextUtils.isEmpty(this.f47722h) || (!this.f47722h.equals(PackageConstants.GENERAL_SERVICES_ACTION) && !this.f47722h.equals(PackageConstants.INTERNAL_SERVICES_ACTION))) {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(getHMSPackageName(), 128).applicationInfo;
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("com.huawei.hms.kit.api_level:hmscore") && (getHmsVersionCode() >= 50000000 || getHmsVersionCode() <= 19999999)) {
                    HMSLog.i("HMSPackageManager", "MinApkVersion is disabled.");
                    return false;
                }
                return true;
            }
            HMSLog.i("HMSPackageManager", "action = " + this.f47722h + " exist");
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.");
        } catch (RuntimeException e12) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.", e12);
        }
    }

    public void refresh() {
        if (TextUtils.isEmpty(this.f47717c) || TextUtils.isEmpty(this.f47718d)) {
            i();
        }
    }

    public void refreshForMultiService() {
        if (TextUtils.isEmpty(this.f47720f) || TextUtils.isEmpty(this.f47721g)) {
            j();
        }
    }

    public void resetMultiServiceState() {
        d();
    }

    public void setUseOldCertificate(boolean z12) {
        this.f47726l = z12;
    }

    public final String a(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return bundle.getString(str);
        }
        HMSLog.e("HMSPackageManager", "no " + str + " in metaData");
        return null;
    }

    public final void b(String str) {
        String strA = a(str);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        strA.substring(9);
    }

    public final String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("priority=");
        if (iIndexOf == -1) {
            HMSLog.e("HMSPackageManager", "get indexOfIdentifier -1");
            return null;
        }
        int iIndexOf2 = str.indexOf(",", iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.length();
        }
        return str.substring(iIndexOf, iIndexOf2);
    }

    public final boolean b() {
        String hmsPath = ReadApkFileUtil.getHmsPath(this.f47715a);
        if (hmsPath == null) {
            HMSLog.i("HMSPackageManager", "hmsPath is null!");
            return false;
        }
        if (!ReadApkFileUtil.isCertFound(hmsPath)) {
            HMSLog.i("HMSPackageManager", "NO huawer.cer in HMS!");
            return false;
        }
        if (!ReadApkFileUtil.checkSignature()) {
            HMSLog.i("HMSPackageManager", "checkSignature fail!");
            return false;
        }
        if (ReadApkFileUtil.verifyApkHash(hmsPath)) {
            return true;
        }
        HMSLog.i("HMSPackageManager", "verifyApkHash fail!");
        return false;
    }

    public final boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            List<X509Certificate> listB = com.huawei.hms.device.a.b(str3);
            if (listB.size() == 0) {
                HMSLog.e("HMSPackageManager", "certChain is empty");
                return false;
            }
            if (!com.huawei.hms.device.a.a(com.huawei.hms.device.a.a(this.f47715a), listB)) {
                HMSLog.e("HMSPackageManager", "failed to verify cert chain");
                return false;
            }
            X509Certificate x509Certificate = (X509Certificate) androidx.appcompat.view.menu.a.a(1, listB);
            if (!com.huawei.hms.device.a.a(x509Certificate, "Huawei CBG HMS")) {
                HMSLog.e("HMSPackageManager", "CN is invalid");
                return false;
            }
            if (!com.huawei.hms.device.a.b(x509Certificate, "Huawei CBG Cloud Security Signer")) {
                HMSLog.e("HMSPackageManager", "OU is invalid");
                return false;
            }
            if (com.huawei.hms.device.a.a(x509Certificate, str, str2)) {
                return true;
            }
            HMSLog.e("HMSPackageManager", "signature is invalid: " + str);
            return false;
        }
        HMSLog.e("HMSPackageManager", "args is invalid");
        return false;
    }

    public final void a() {
        new Thread(new a(), "Thread-asyncOnceCheckMDMState").start();
    }

    public static String a(int i12) {
        if (i12 == 1) {
            return "SPOOFED";
        }
        if (i12 == 2) {
            return "SUCCESS";
        }
        if (i12 == 3) {
            return "UNCHECKED";
        }
        HMSLog.e("HMSPackageManager", "invalid checkMDM state: " + i12);
        return "";
    }
}
