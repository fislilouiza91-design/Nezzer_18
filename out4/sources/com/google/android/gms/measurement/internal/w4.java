package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.android.gms.internal.measurement.zzos;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:114:0x0303  */
    /* JADX WARN: Code duplicated, block: B:115:0x0305 A[Catch: NotFoundException -> 0x030a, TRY_LEAVE, TryCatch #1 {NotFoundException -> 0x030a, blocks: (B:112:0x02f3, B:115:0x0305), top: B:265:0x02f3 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x031b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0321  */
    /* JADX WARN: Code duplicated, block: B:124:0x032c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0336  */
    /* JADX WARN: Code duplicated, block: B:130:0x034b  */
    /* JADX WARN: Code duplicated, block: B:132:0x034f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0356  */
    /* JADX WARN: Code duplicated, block: B:136:0x0389  */
    /* JADX WARN: Code duplicated, block: B:138:0x038f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0391  */
    /* JADX WARN: Code duplicated, block: B:141:0x039f  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:145:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:148:0x040e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0410  */
    /* JADX WARN: Code duplicated, block: B:153:0x041c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0422 A[PHI: r13
      0x0422: PHI (r13v17 com.google.android.gms.measurement.internal.d4) = (r13v4 com.google.android.gms.measurement.internal.d4), (r13v18 com.google.android.gms.measurement.internal.d4) binds: [B:152:0x041a, B:150:0x0413] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:156:0x0432  */
    /* JADX WARN: Code duplicated, block: B:166:0x044f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0451  */
    /* JADX WARN: Code duplicated, block: B:169:0x045f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x048b  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:186:0x04be  */
    /* JADX WARN: Code duplicated, block: B:191:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:193:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:195:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:198:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:201:0x0511  */
    /* JADX WARN: Code duplicated, block: B:205:0x051d  */
    /* JADX WARN: Code duplicated, block: B:208:0x052d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0543  */
    /* JADX WARN: Code duplicated, block: B:212:0x0555  */
    /* JADX WARN: Code duplicated, block: B:215:0x0565  */
    /* JADX WARN: Code duplicated, block: B:216:0x0569  */
    /* JADX WARN: Code duplicated, block: B:218:0x059d  */
    /* JADX WARN: Code duplicated, block: B:220:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:221:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:224:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:229:0x0643  */
    /* JADX WARN: Code duplicated, block: B:232:0x065d  */
    /* JADX WARN: Code duplicated, block: B:234:0x066d  */
    /* JADX WARN: Code duplicated, block: B:240:0x069a  */
    /* JADX WARN: Code duplicated, block: B:242:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:244:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:245:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:247:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:251:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:265:0x02f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x028b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0180 A[Catch: NameNotFoundException -> 0x019f, TryCatch #6 {NameNotFoundException -> 0x019f, blocks: (B:41:0x0175, B:43:0x0180, B:45:0x018c), top: B:275:0x0175 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x018c A[Catch: NameNotFoundException -> 0x019f, TRY_LEAVE, TryCatch #6 {NameNotFoundException -> 0x019f, blocks: (B:41:0x0175, B:43:0x0180, B:45:0x018c), top: B:275:0x0175 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0191  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0208  */
    /* JADX WARN: Code duplicated, block: B:67:0x0215  */
    /* JADX WARN: Code duplicated, block: B:68:0x0222  */
    /* JADX WARN: Code duplicated, block: B:69:0x022f  */
    /* JADX WARN: Code duplicated, block: B:70:0x023c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0249  */
    /* JADX WARN: Code duplicated, block: B:74:0x025b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0268  */
    /* JADX WARN: Code duplicated, block: B:79:0x0269  */
    /* JADX WARN: Code duplicated, block: B:82:0x0272 A[Catch: IllegalStateException -> 0x0294, TryCatch #2 {IllegalStateException -> 0x0294, blocks: (B:76:0x025e, B:80:0x026a, B:82:0x0272, B:86:0x0281, B:89:0x028b, B:92:0x0291, B:85:0x027d, B:96:0x0298, B:98:0x02a9, B:100:0x02ae, B:99:0x02ac), top: B:267:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:84:0x027c  */
    /* JADX WARN: Code duplicated, block: B:85:0x027d A[Catch: IllegalStateException -> 0x0294, TryCatch #2 {IllegalStateException -> 0x0294, blocks: (B:76:0x025e, B:80:0x026a, B:82:0x0272, B:86:0x0281, B:89:0x028b, B:92:0x0291, B:85:0x027d, B:96:0x0298, B:98:0x02a9, B:100:0x02ae, B:99:0x02ac), top: B:267:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0290  */
    /* JADX WARN: Code duplicated, block: B:96:0x0298 A[Catch: IllegalStateException -> 0x0294, TryCatch #2 {IllegalStateException -> 0x0294, blocks: (B:76:0x025e, B:80:0x026a, B:82:0x0272, B:86:0x0281, B:89:0x028b, B:92:0x0291, B:85:0x027d, B:96:0x0298, B:98:0x02a9, B:100:0x02ae, B:99:0x02ac), top: B:267:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02a9 A[Catch: IllegalStateException -> 0x0294, TryCatch #2 {IllegalStateException -> 0x0294, blocks: (B:76:0x025e, B:80:0x026a, B:82:0x0272, B:86:0x0281, B:89:0x028b, B:92:0x0291, B:85:0x027d, B:96:0x0298, B:98:0x02a9, B:100:0x02ae, B:99:0x02ac), top: B:267:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02ac A[Catch: IllegalStateException -> 0x0294, TryCatch #2 {IllegalStateException -> 0x0294, blocks: (B:76:0x025e, B:80:0x026a, B:82:0x0272, B:86:0x0281, B:89:0x028b, B:92:0x0291, B:85:0x027d, B:96:0x0298, B:98:0x02a9, B:100:0x02ae, B:99:0x02ac), top: B:267:0x025e }] */
    @Override // java.lang.Runnable
    public final void run() {
        h3 h3Var;
        s9 s9Var;
        d4 d4Var;
        String string;
        PackageInfo packageInfo;
        CharSequence applicationLabel;
        String str;
        int i;
        String str2;
        String str3;
        long j;
        boolean z;
        int iL;
        Bundle bundleM;
        x4 x4Var;
        Integer numValueOf;
        String[] stringArray;
        List listAsList;
        p3 p3Var;
        n3 n3Var;
        String strK;
        int i2;
        AtomicInteger atomicInteger;
        u5 u5VarL;
        Boolean boolN;
        Boolean boolN2;
        long j2;
        z6 z6Var;
        d4 d4Var2;
        u5 u5Var;
        a4 a4Var;
        y9 y9Var;
        s9 s9Var2;
        boolean zIsEmpty;
        c4 c4Var;
        String strL;
        String string2;
        String str4;
        d4 d4Var3;
        Boolean boolValueOf;
        boolean zG;
        SharedPreferences sharedPreferences;
        boolean zContains;
        h3 h3VarO;
        h3 h3VarO2;
        s9 s9Var3;
        Context context;
        int i3;
        boolean zEquals;
        Iterator it;
        String str5;
        s9 s9Var4;
        String strB;
        String str6;
        Resources resources;
        int identifier;
        String string3;
        switch (this.a) {
            case 0:
                x4 x4Var2 = (x4) this.c;
                v4 v4Var = x4Var2.j;
                x4.k(v4Var);
                v4Var.g();
                f fVar = x4Var2.g;
                fVar.a.getClass();
                n nVar = new n(x4Var2);
                nVar.j();
                x4Var2.v = nVar;
                a6 a6Var = (a6) this.b;
                h3 h3Var2 = new h3(x4Var2, a6Var.f);
                h3Var2.i();
                x4Var2.w = h3Var2;
                j3 j3Var = new j3(x4Var2);
                j3Var.i();
                x4Var2.t = j3Var;
                g8 g8Var = new g8(x4Var2);
                g8Var.i();
                x4Var2.u = g8Var;
                s9 s9Var5 = x4Var2.l;
                if (s9Var5.b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                s9Var5.g();
                SecureRandom secureRandom = new SecureRandom();
                long jNextLong = secureRandom.nextLong();
                if (jNextLong == 0) {
                    jNextLong = secureRandom.nextLong();
                    if (jNextLong == 0) {
                        p3 p3Var2 = s9Var5.a.i;
                        x4.k(p3Var2);
                        p3Var2.i.a("Utils falling back to Random for random id");
                    }
                }
                s9Var5.d.set(jNextLong);
                x4 x4Var3 = s9Var5.a;
                x4Var3.e();
                s9Var5.b = true;
                d4 d4Var4 = x4Var2.h;
                if (d4Var4.b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                SharedPreferences sharedPreferences2 = d4Var4.a.a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                d4Var4.c = sharedPreferences2;
                boolean z2 = sharedPreferences2.getBoolean("has_been_opened", false);
                d4Var4.p = z2;
                if (!z2) {
                    SharedPreferences.Editor editorEdit = d4Var4.c.edit();
                    editorEdit.putBoolean("has_been_opened", true);
                    editorEdit.apply();
                }
                d4Var4.d = new b4(d4Var4, Math.max(0L, ((Long) g3.d.a(null)).longValue()));
                d4Var4.a.e();
                d4Var4.b = true;
                h3 h3Var3 = x4Var2.w;
                if (h3Var3.b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                x4 x4Var4 = h3Var3.a;
                Context context2 = x4Var4.a;
                String strA = x4Var4.s;
                String packageName = context2.getPackageName();
                Context context3 = x4Var4.a;
                PackageManager packageManager = context3.getPackageManager();
                p3 p3Var3 = x4Var4.i;
                String str7 = "Unknown";
                String str8 = "";
                String installerPackageName = "unknown";
                try {
                    if (packageManager != null) {
                        h3Var = h3Var2;
                        s9Var = s9Var5;
                        d4Var = d4Var4;
                        try {
                            installerPackageName = packageManager.getInstallerPackageName(packageName);
                            break;
                        } catch (IllegalArgumentException unused) {
                            x4.k(p3Var3);
                            p3Var3.f.b(p3.n(packageName), "Error retrieving app installer package name. appId");
                        }
                        String str9 = installerPackageName;
                        try {
                            if (str9 != null) {
                                if ("com.android.vending".equals(str9)) {
                                    installerPackageName = "";
                                }
                                packageInfo = packageManager.getPackageInfo(context3.getPackageName(), 0);
                                if (packageInfo != null) {
                                    applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                    if (!TextUtils.isEmpty(applicationLabel)) {
                                        string = applicationLabel.toString();
                                    } else {
                                        string = str7;
                                    }
                                    try {
                                        str = packageInfo.versionName;
                                        try {
                                            i = packageInfo.versionCode;
                                            packageManager = packageManager;
                                            str2 = installerPackageName;
                                        } catch (PackageManager.NameNotFoundException unused2) {
                                            str7 = str;
                                            x4.k(p3Var3);
                                            p3Var3.f.c(p3.n(packageName), string, "Error retrieving package info. appId, appName");
                                            str = str7;
                                            str2 = installerPackageName;
                                            i = Integer.MIN_VALUE;
                                        }
                                    } catch (PackageManager.NameNotFoundException unused3) {
                                    }
                                    break;
                                }
                                h3Var3.c = packageName;
                                h3Var3.f = str2;
                                h3Var3.d = str;
                                h3Var3.e = i;
                                h3Var3.g = 0L;
                                str3 = x4Var4.b;
                                if (!TextUtils.isEmpty(str3)) {
                                    j = 0;
                                    z = "am".equals(x4Var4.c);
                                    iL = x4Var4.l();
                                    switch (iL) {
                                        case 0:
                                            x4.k(p3Var3);
                                            p3Var3.n.a("App measurement collection enabled");
                                            break;
                                        case 1:
                                            x4.k(p3Var3);
                                            p3Var3.l.a("App measurement deactivated via the manifest");
                                            break;
                                        case 2:
                                            x4.k(p3Var3);
                                            p3Var3.n.a("App measurement deactivated via the init parameters");
                                            break;
                                        case 3:
                                            x4.k(p3Var3);
                                            p3Var3.l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                                            break;
                                        case 4:
                                            x4.k(p3Var3);
                                            p3Var3.l.a("App measurement disabled via the manifest");
                                            break;
                                        case 5:
                                            x4.k(p3Var3);
                                            p3Var3.n.a("App measurement disabled via the init parameters");
                                            break;
                                        case 6:
                                            x4.k(p3Var3);
                                            p3Var3.k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                                            break;
                                        case 7:
                                            x4.k(p3Var3);
                                            p3Var3.l.a("App measurement disabled via the global data collection setting");
                                            break;
                                        default:
                                            x4.k(p3Var3);
                                            p3Var3.l.a("App measurement disabled due to denied storage consent");
                                            break;
                                    }
                                    h3Var3.l = "";
                                    h3Var3.m = "";
                                    if (z) {
                                        h3Var3.m = str3;
                                    }
                                    strB = t0.b(context3, strA);
                                    if (TextUtils.isEmpty(strB)) {
                                        str8 = strB;
                                    }
                                    h3Var3.l = str8;
                                    if (!TextUtils.isEmpty(strB)) {
                                        resources = context3.getResources();
                                        if (!TextUtils.isEmpty(strA)) {
                                            strA = r4.a(context3);
                                        }
                                        identifier = resources.getIdentifier("admob_app_id", "string", strA);
                                        if (identifier != 0) {
                                            string3 = null;
                                        } else {
                                            try {
                                                string3 = resources.getString(identifier);
                                            } catch (Resources.NotFoundException unused4) {
                                                string3 = null;
                                            }
                                        }
                                        h3Var3.m = string3;
                                        break;
                                    }
                                    if (iL == 0) {
                                        x4.k(p3Var3);
                                        n3 n3Var2 = p3Var3.n;
                                        String str10 = h3Var3.c;
                                        if (TextUtils.isEmpty(h3Var3.l)) {
                                            str6 = h3Var3.m;
                                        } else {
                                            str6 = h3Var3.l;
                                        }
                                        n3Var2.c(str10, str6, "App measurement enabled for app package, google app id");
                                        break;
                                    }
                                    h3Var3.i = null;
                                    f fVar2 = x4Var4.g;
                                    fVar2.getClass();
                                    com.google.android.gms.common.internal.g.e("analytics.safelisted_events");
                                    bundleM = fVar2.m();
                                    x4Var = fVar2.a;
                                    if (bundleM == null) {
                                        if (!bundleM.containsKey("analytics.safelisted_events")) {
                                            numValueOf = Integer.valueOf(bundleM.getInt("analytics.safelisted_events"));
                                        }
                                        if (numValueOf != null) {
                                            try {
                                                stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                                                if (stringArray == null) {
                                                    listAsList = Arrays.asList(stringArray);
                                                } else {
                                                    listAsList = null;
                                                }
                                            } catch (Resources.NotFoundException e) {
                                                p3 p3Var4 = x4Var.i;
                                                x4.k(p3Var4);
                                                p3Var4.f.b(e, "Failed to load string array from metadata: resource not found");
                                            }
                                            break;
                                        } else {
                                            listAsList = null;
                                        }
                                        if (listAsList != null) {
                                            h3Var3.i = listAsList;
                                        } else if (listAsList.isEmpty()) {
                                            x4.k(p3Var3);
                                            p3Var3.k.a("Safelisted event list is empty. Ignoring");
                                        } else {
                                            it = listAsList.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    str5 = (String) it.next();
                                                    s9Var4 = x4Var4.l;
                                                    x4.i(s9Var4);
                                                } else {
                                                    h3Var3.i = listAsList;
                                                }
                                            } while (s9Var4.L("safelisted event", str5));
                                        }
                                        if (packageManager != null) {
                                            h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                                        } else {
                                            h3Var3.k = 0;
                                        }
                                        x4Var4.e();
                                        h3Var3.b = true;
                                        p3Var = x4Var2.i;
                                        x4.k(p3Var);
                                        fVar.k();
                                        n3Var = p3Var.l;
                                        n3Var.b(79000L, "App measurement initialized, version");
                                        x4.k(p3Var);
                                        n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                                        strK = h3Var.k();
                                        if (TextUtils.isEmpty(x4Var2.b)) {
                                            if (TextUtils.isEmpty(strK)) {
                                                zEquals = false;
                                            } else {
                                                zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                                            }
                                            if (zEquals) {
                                                x4.k(p3Var);
                                                n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                            } else {
                                                x4.k(p3Var);
                                                n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                                            }
                                        }
                                        x4.k(p3Var);
                                        p3Var.m.a("Debug-level message logging enabled");
                                        i2 = x4Var2.E;
                                        atomicInteger = x4Var2.F;
                                        if (i2 != atomicInteger.get()) {
                                            x4.k(p3Var);
                                            p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                                        }
                                        x4Var2.x = true;
                                        zzcl zzclVar = a6Var.g;
                                        v4 v4Var2 = x4Var2.j;
                                        x4.k(v4Var2);
                                        v4Var2.g();
                                        x4.i(d4Var);
                                        u5VarL = d4Var.l();
                                        x4 x4Var5 = fVar.a;
                                        boolN = fVar.n("google_analytics_default_allow_ad_storage");
                                        boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                                        j2 = x4Var2.G;
                                        z6Var = x4Var2.p;
                                        if (boolN == null || boolN2 != null) {
                                            d4Var2 = d4Var;
                                            if (d4Var2.o(-10)) {
                                                u5Var = new u5(boolN, boolN2, -10);
                                            }
                                            if (u5Var != null) {
                                                x4.j(z6Var);
                                                z6Var.s(u5Var, j2);
                                                u5VarL = u5Var;
                                            }
                                            x4.j(z6Var);
                                            z6Var.u(u5VarL);
                                            a4Var = d4Var2.e;
                                            if (a4Var.a() == j) {
                                                x4.k(p3Var);
                                                p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                                a4Var.b(j2);
                                            }
                                            x4.j(z6Var);
                                            y9Var = z6Var.l;
                                            if (y9Var.b() && y9Var.c()) {
                                                d4 d4Var5 = y9Var.a.h;
                                                x4.i(d4Var5);
                                                d4Var5.u.b(null);
                                            }
                                            if (!x4Var2.h()) {
                                                s9Var2 = s9Var;
                                                zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                                c4Var = d4Var2.f;
                                                if (zIsEmpty) {
                                                    h3VarO2 = x4Var2.o();
                                                    h3VarO2.h();
                                                    if (TextUtils.isEmpty(h3VarO2.m)) {
                                                        d4Var3 = d4Var2;
                                                    } else {
                                                        x4.i(s9Var2);
                                                        strL = x4Var2.o().l();
                                                        d4Var2.g();
                                                        string2 = d4Var2.k().getString("gmp_app_id", null);
                                                        h3 h3VarO3 = x4Var2.o();
                                                        h3VarO3.h();
                                                        str4 = h3VarO3.m;
                                                        d4Var2.g();
                                                        d4Var3 = d4Var2;
                                                        if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                            x4.k(p3Var);
                                                            p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                            d4Var3.g();
                                                            d4Var3.g();
                                                            if (d4Var3.k().contains("measurement_enabled")) {
                                                                boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                            } else {
                                                                boolValueOf = null;
                                                            }
                                                            SharedPreferences.Editor editorEdit2 = d4Var3.k().edit();
                                                            editorEdit2.clear();
                                                            editorEdit2.apply();
                                                            if (boolValueOf != null) {
                                                                d4Var3.g();
                                                                SharedPreferences.Editor editorEdit3 = d4Var3.k().edit();
                                                                editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                                editorEdit3.apply();
                                                            }
                                                            x4Var2.p().l();
                                                            x4Var2.u.v();
                                                            x4Var2.u.u();
                                                            a4Var.b(j2);
                                                            c4Var.b(null);
                                                        }
                                                        String strL2 = x4Var2.o().l();
                                                        d4Var3.g();
                                                        SharedPreferences.Editor editorEdit4 = d4Var3.k().edit();
                                                        editorEdit4.putString("gmp_app_id", strL2);
                                                        editorEdit4.apply();
                                                        h3 h3VarO4 = x4Var2.o();
                                                        h3VarO4.h();
                                                        String str11 = h3VarO4.m;
                                                        d4Var3.g();
                                                        SharedPreferences.Editor editorEdit5 = d4Var3.k().edit();
                                                        editorEdit5.putString("admob_app_id", str11);
                                                        editorEdit5.apply();
                                                    }
                                                } else {
                                                    x4.i(s9Var2);
                                                    strL = x4Var2.o().l();
                                                    d4Var2.g();
                                                    string2 = d4Var2.k().getString("gmp_app_id", null);
                                                    h3 h3VarO5 = x4Var2.o();
                                                    h3VarO5.h();
                                                    str4 = h3VarO5.m;
                                                    d4Var2.g();
                                                    d4Var3 = d4Var2;
                                                    if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                        x4.k(p3Var);
                                                        p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                        d4Var3.g();
                                                        d4Var3.g();
                                                        if (d4Var3.k().contains("measurement_enabled")) {
                                                            boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                        } else {
                                                            boolValueOf = null;
                                                        }
                                                        SharedPreferences.Editor editorEdit6 = d4Var3.k().edit();
                                                        editorEdit6.clear();
                                                        editorEdit6.apply();
                                                        if (boolValueOf != null) {
                                                            d4Var3.g();
                                                            SharedPreferences.Editor editorEdit7 = d4Var3.k().edit();
                                                            editorEdit7.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                            editorEdit7.apply();
                                                        }
                                                        x4Var2.p().l();
                                                        x4Var2.u.v();
                                                        x4Var2.u.u();
                                                        a4Var.b(j2);
                                                        c4Var.b(null);
                                                    }
                                                    String strL3 = x4Var2.o().l();
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit8 = d4Var3.k().edit();
                                                    editorEdit8.putString("gmp_app_id", strL3);
                                                    editorEdit8.apply();
                                                    h3 h3VarO6 = x4Var2.o();
                                                    h3VarO6.h();
                                                    String str12 = h3VarO6.m;
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit9 = d4Var3.k().edit();
                                                    editorEdit9.putString("admob_app_id", str12);
                                                    editorEdit9.apply();
                                                }
                                                if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                                    c4Var.b(null);
                                                }
                                                x4.j(z6Var);
                                                z6Var.g.set(c4Var.a());
                                                zzos.zzc();
                                                if (fVar.o(null, g3.e0)) {
                                                    x4.i(s9Var2);
                                                    try {
                                                        s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                                        d4Var2 = d4Var3;
                                                    } catch (ClassNotFoundException unused5) {
                                                        d4Var2 = d4Var3;
                                                        c4 c4Var2 = d4Var2.t;
                                                        if (!TextUtils.isEmpty(c4Var2.a())) {
                                                            x4.k(p3Var);
                                                            p3Var.i.a("Remote config removed with active feature rollouts");
                                                            c4Var2.b(null);
                                                        }
                                                    }
                                                } else {
                                                    d4Var2 = d4Var3;
                                                }
                                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                                    h3VarO = x4Var2.o();
                                                    h3VarO.h();
                                                    if (!TextUtils.isEmpty(h3VarO.m)) {
                                                        zG = x4Var2.g();
                                                        sharedPreferences = d4Var2.c;
                                                        if (sharedPreferences == null) {
                                                            zContains = false;
                                                        } else {
                                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                        }
                                                        if (!zContains && !fVar.q()) {
                                                            d4Var2.m(!zG);
                                                        }
                                                        if (zG) {
                                                            x4.j(z6Var);
                                                            z6Var.C();
                                                        }
                                                        x8 x8Var = x4Var2.k;
                                                        x4.j(x8Var);
                                                        x8Var.e.a();
                                                        x4Var2.s().w(new AtomicReference());
                                                        g8 g8VarS = x4Var2.s();
                                                        Bundle bundleA = d4Var2.w.a();
                                                        g8VarS.g();
                                                        g8VarS.h();
                                                        g8VarS.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS, g8VarS.p(false), bundleA));
                                                    }
                                                } else {
                                                    zG = x4Var2.g();
                                                    sharedPreferences = d4Var2.c;
                                                    if (sharedPreferences == null) {
                                                        zContains = false;
                                                    } else {
                                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                    }
                                                    if (!zContains) {
                                                        d4Var2.m(!zG);
                                                    }
                                                    if (zG) {
                                                        x4.j(z6Var);
                                                        z6Var.C();
                                                    }
                                                    x8 x8Var2 = x4Var2.k;
                                                    x4.j(x8Var2);
                                                    x8Var2.e.a();
                                                    x4Var2.s().w(new AtomicReference());
                                                    g8 g8VarS2 = x4Var2.s();
                                                    Bundle bundleA2 = d4Var2.w.a();
                                                    g8VarS2.g();
                                                    g8VarS2.h();
                                                    g8VarS2.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS2, g8VarS2.p(false), bundleA2));
                                                }
                                            } else if (x4Var2.g()) {
                                                x4.i(s9Var);
                                                s9Var3 = s9Var;
                                                if (!s9Var3.N("android.permission.INTERNET")) {
                                                    x4.k(p3Var);
                                                    p3Var.f.a("App is missing INTERNET permission");
                                                }
                                                if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                                    x4.k(p3Var);
                                                    p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                                }
                                                context = x4Var2.a;
                                                if (!gi1.c.a(context).c() && !fVar.s()) {
                                                    if (!s9.T(context)) {
                                                        x4.k(p3Var);
                                                        p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                                    }
                                                    if (!s9.U(context)) {
                                                        x4.k(p3Var);
                                                        p3Var.f.a("AppMeasurementService not registered/enabled");
                                                    }
                                                }
                                                x4.k(p3Var);
                                                p3Var.f.a("Uploading is not possible. App measurement disabled");
                                            }
                                            d4Var2.m.a(true);
                                            return;
                                        }
                                        d4Var2 = d4Var;
                                        if (!TextUtils.isEmpty(x4Var2.o().l()) || ((i3 = u5VarL.b) != 0 && i3 != 30 && i3 != 10 && i3 != 30 && i3 != 30 && i3 != 40)) {
                                            if (TextUtils.isEmpty(x4Var2.o().l()) && zzclVar != null && zzclVar.zzg != null && d4Var2.o(30)) {
                                                u5Var = u5.a(30, zzclVar.zzg);
                                                Iterator it2 = u5Var.a.values().iterator();
                                                do {
                                                    if (it2.hasNext()) {
                                                    }
                                                } while (((Boolean) it2.next()) == null);
                                            }
                                            if (u5Var != null) {
                                                x4.j(z6Var);
                                                z6Var.s(u5Var, j2);
                                                u5VarL = u5Var;
                                            }
                                            x4.j(z6Var);
                                            z6Var.u(u5VarL);
                                            a4Var = d4Var2.e;
                                            if (a4Var.a() == j) {
                                                x4.k(p3Var);
                                                p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                                a4Var.b(j2);
                                            }
                                            x4.j(z6Var);
                                            y9Var = z6Var.l;
                                            if (y9Var.b()) {
                                                d4 d4Var6 = y9Var.a.h;
                                                x4.i(d4Var6);
                                                d4Var6.u.b(null);
                                            }
                                            if (!x4Var2.h()) {
                                                s9Var2 = s9Var;
                                                zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                                c4Var = d4Var2.f;
                                                if (zIsEmpty) {
                                                    h3VarO2 = x4Var2.o();
                                                    h3VarO2.h();
                                                    if (TextUtils.isEmpty(h3VarO2.m)) {
                                                        x4.i(s9Var2);
                                                        strL = x4Var2.o().l();
                                                        d4Var2.g();
                                                        string2 = d4Var2.k().getString("gmp_app_id", null);
                                                        h3 h3VarO7 = x4Var2.o();
                                                        h3VarO7.h();
                                                        str4 = h3VarO7.m;
                                                        d4Var2.g();
                                                        d4Var3 = d4Var2;
                                                        if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                            x4.k(p3Var);
                                                            p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                            d4Var3.g();
                                                            d4Var3.g();
                                                            if (d4Var3.k().contains("measurement_enabled")) {
                                                                boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                            } else {
                                                                boolValueOf = null;
                                                            }
                                                            SharedPreferences.Editor editorEdit10 = d4Var3.k().edit();
                                                            editorEdit10.clear();
                                                            editorEdit10.apply();
                                                            if (boolValueOf != null) {
                                                                d4Var3.g();
                                                                SharedPreferences.Editor editorEdit11 = d4Var3.k().edit();
                                                                editorEdit11.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                                editorEdit11.apply();
                                                            }
                                                            x4Var2.p().l();
                                                            x4Var2.u.v();
                                                            x4Var2.u.u();
                                                            a4Var.b(j2);
                                                            c4Var.b(null);
                                                        }
                                                        String strL4 = x4Var2.o().l();
                                                        d4Var3.g();
                                                        SharedPreferences.Editor editorEdit12 = d4Var3.k().edit();
                                                        editorEdit12.putString("gmp_app_id", strL4);
                                                        editorEdit12.apply();
                                                        h3 h3VarO8 = x4Var2.o();
                                                        h3VarO8.h();
                                                        String str13 = h3VarO8.m;
                                                        d4Var3.g();
                                                        SharedPreferences.Editor editorEdit13 = d4Var3.k().edit();
                                                        editorEdit13.putString("admob_app_id", str13);
                                                        editorEdit13.apply();
                                                    } else {
                                                        d4Var3 = d4Var2;
                                                    }
                                                } else {
                                                    x4.i(s9Var2);
                                                    strL = x4Var2.o().l();
                                                    d4Var2.g();
                                                    string2 = d4Var2.k().getString("gmp_app_id", null);
                                                    h3 h3VarO9 = x4Var2.o();
                                                    h3VarO9.h();
                                                    str4 = h3VarO9.m;
                                                    d4Var2.g();
                                                    d4Var3 = d4Var2;
                                                    if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                        x4.k(p3Var);
                                                        p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                        d4Var3.g();
                                                        d4Var3.g();
                                                        if (d4Var3.k().contains("measurement_enabled")) {
                                                            boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                        } else {
                                                            boolValueOf = null;
                                                        }
                                                        SharedPreferences.Editor editorEdit14 = d4Var3.k().edit();
                                                        editorEdit14.clear();
                                                        editorEdit14.apply();
                                                        if (boolValueOf != null) {
                                                            d4Var3.g();
                                                            SharedPreferences.Editor editorEdit15 = d4Var3.k().edit();
                                                            editorEdit15.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                            editorEdit15.apply();
                                                        }
                                                        x4Var2.p().l();
                                                        x4Var2.u.v();
                                                        x4Var2.u.u();
                                                        a4Var.b(j2);
                                                        c4Var.b(null);
                                                    }
                                                    String strL5 = x4Var2.o().l();
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit16 = d4Var3.k().edit();
                                                    editorEdit16.putString("gmp_app_id", strL5);
                                                    editorEdit16.apply();
                                                    h3 h3VarO10 = x4Var2.o();
                                                    h3VarO10.h();
                                                    String str14 = h3VarO10.m;
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit17 = d4Var3.k().edit();
                                                    editorEdit17.putString("admob_app_id", str14);
                                                    editorEdit17.apply();
                                                }
                                                if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                                    c4Var.b(null);
                                                }
                                                x4.j(z6Var);
                                                z6Var.g.set(c4Var.a());
                                                zzos.zzc();
                                                if (fVar.o(null, g3.e0)) {
                                                    x4.i(s9Var2);
                                                    s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                                    d4Var2 = d4Var3;
                                                } else {
                                                    d4Var2 = d4Var3;
                                                }
                                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                                    h3VarO = x4Var2.o();
                                                    h3VarO.h();
                                                    if (!TextUtils.isEmpty(h3VarO.m)) {
                                                        zG = x4Var2.g();
                                                        sharedPreferences = d4Var2.c;
                                                        if (sharedPreferences == null) {
                                                            zContains = false;
                                                        } else {
                                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                        }
                                                        if (!zContains) {
                                                            d4Var2.m(!zG);
                                                        }
                                                        if (zG) {
                                                            x4.j(z6Var);
                                                            z6Var.C();
                                                        }
                                                        x8 x8Var3 = x4Var2.k;
                                                        x4.j(x8Var3);
                                                        x8Var3.e.a();
                                                        x4Var2.s().w(new AtomicReference());
                                                        g8 g8VarS3 = x4Var2.s();
                                                        Bundle bundleA3 = d4Var2.w.a();
                                                        g8VarS3.g();
                                                        g8VarS3.h();
                                                        g8VarS3.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS3, g8VarS3.p(false), bundleA3));
                                                    }
                                                } else {
                                                    zG = x4Var2.g();
                                                    sharedPreferences = d4Var2.c;
                                                    if (sharedPreferences == null) {
                                                        zContains = false;
                                                    } else {
                                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                    }
                                                    if (!zContains) {
                                                        d4Var2.m(!zG);
                                                    }
                                                    if (zG) {
                                                        x4.j(z6Var);
                                                        z6Var.C();
                                                    }
                                                    x8 x8Var4 = x4Var2.k;
                                                    x4.j(x8Var4);
                                                    x8Var4.e.a();
                                                    x4Var2.s().w(new AtomicReference());
                                                    g8 g8VarS4 = x4Var2.s();
                                                    Bundle bundleA4 = d4Var2.w.a();
                                                    g8VarS4.g();
                                                    g8VarS4.h();
                                                    g8VarS4.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS4, g8VarS4.p(false), bundleA4));
                                                }
                                            } else if (x4Var2.g()) {
                                                x4.i(s9Var);
                                                s9Var3 = s9Var;
                                                if (!s9Var3.N("android.permission.INTERNET")) {
                                                    x4.k(p3Var);
                                                    p3Var.f.a("App is missing INTERNET permission");
                                                }
                                                if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                                    x4.k(p3Var);
                                                    p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                                }
                                                context = x4Var2.a;
                                                if (!gi1.c.a(context).c()) {
                                                    if (!s9.T(context)) {
                                                        x4.k(p3Var);
                                                        p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                                    }
                                                    if (!s9.U(context)) {
                                                        x4.k(p3Var);
                                                        p3Var.f.a("AppMeasurementService not registered/enabled");
                                                    }
                                                }
                                                x4.k(p3Var);
                                                p3Var.f.a("Uploading is not possible. App measurement disabled");
                                            }
                                            d4Var2.m.a(true);
                                            return;
                                        }
                                        x4.j(z6Var);
                                        z6Var.s(new u5(null, null, -10), j2);
                                        u5Var = null;
                                        if (u5Var != null) {
                                            x4.j(z6Var);
                                            z6Var.s(u5Var, j2);
                                            u5VarL = u5Var;
                                        }
                                        x4.j(z6Var);
                                        z6Var.u(u5VarL);
                                        a4Var = d4Var2.e;
                                        if (a4Var.a() == j) {
                                            x4.k(p3Var);
                                            p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                            a4Var.b(j2);
                                        }
                                        x4.j(z6Var);
                                        y9Var = z6Var.l;
                                        if (y9Var.b()) {
                                            d4 d4Var7 = y9Var.a.h;
                                            x4.i(d4Var7);
                                            d4Var7.u.b(null);
                                        }
                                        if (!x4Var2.h()) {
                                            s9Var2 = s9Var;
                                            zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                            c4Var = d4Var2.f;
                                            if (zIsEmpty) {
                                                h3VarO2 = x4Var2.o();
                                                h3VarO2.h();
                                                if (TextUtils.isEmpty(h3VarO2.m)) {
                                                    x4.i(s9Var2);
                                                    strL = x4Var2.o().l();
                                                    d4Var2.g();
                                                    string2 = d4Var2.k().getString("gmp_app_id", null);
                                                    h3 h3VarO11 = x4Var2.o();
                                                    h3VarO11.h();
                                                    str4 = h3VarO11.m;
                                                    d4Var2.g();
                                                    d4Var3 = d4Var2;
                                                    if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                        x4.k(p3Var);
                                                        p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                        d4Var3.g();
                                                        d4Var3.g();
                                                        if (d4Var3.k().contains("measurement_enabled")) {
                                                            boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                        } else {
                                                            boolValueOf = null;
                                                        }
                                                        SharedPreferences.Editor editorEdit18 = d4Var3.k().edit();
                                                        editorEdit18.clear();
                                                        editorEdit18.apply();
                                                        if (boolValueOf != null) {
                                                            d4Var3.g();
                                                            SharedPreferences.Editor editorEdit19 = d4Var3.k().edit();
                                                            editorEdit19.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                            editorEdit19.apply();
                                                        }
                                                        x4Var2.p().l();
                                                        x4Var2.u.v();
                                                        x4Var2.u.u();
                                                        a4Var.b(j2);
                                                        c4Var.b(null);
                                                    }
                                                    String strL6 = x4Var2.o().l();
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit110 = d4Var3.k().edit();
                                                    editorEdit110.putString("gmp_app_id", strL6);
                                                    editorEdit110.apply();
                                                    h3 h3VarO12 = x4Var2.o();
                                                    h3VarO12.h();
                                                    String str15 = h3VarO12.m;
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit111 = d4Var3.k().edit();
                                                    editorEdit111.putString("admob_app_id", str15);
                                                    editorEdit111.apply();
                                                } else {
                                                    d4Var3 = d4Var2;
                                                }
                                            } else {
                                                x4.i(s9Var2);
                                                strL = x4Var2.o().l();
                                                d4Var2.g();
                                                string2 = d4Var2.k().getString("gmp_app_id", null);
                                                h3 h3VarO13 = x4Var2.o();
                                                h3VarO13.h();
                                                str4 = h3VarO13.m;
                                                d4Var2.g();
                                                d4Var3 = d4Var2;
                                                if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                    x4.k(p3Var);
                                                    p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                    d4Var3.g();
                                                    d4Var3.g();
                                                    if (d4Var3.k().contains("measurement_enabled")) {
                                                        boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                    } else {
                                                        boolValueOf = null;
                                                    }
                                                    SharedPreferences.Editor editorEdit112 = d4Var3.k().edit();
                                                    editorEdit112.clear();
                                                    editorEdit112.apply();
                                                    if (boolValueOf != null) {
                                                        d4Var3.g();
                                                        SharedPreferences.Editor editorEdit113 = d4Var3.k().edit();
                                                        editorEdit113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                        editorEdit113.apply();
                                                    }
                                                    x4Var2.p().l();
                                                    x4Var2.u.v();
                                                    x4Var2.u.u();
                                                    a4Var.b(j2);
                                                    c4Var.b(null);
                                                }
                                                String strL7 = x4Var2.o().l();
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit114 = d4Var3.k().edit();
                                                editorEdit114.putString("gmp_app_id", strL7);
                                                editorEdit114.apply();
                                                h3 h3VarO14 = x4Var2.o();
                                                h3VarO14.h();
                                                String str16 = h3VarO14.m;
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit115 = d4Var3.k().edit();
                                                editorEdit115.putString("admob_app_id", str16);
                                                editorEdit115.apply();
                                            }
                                            if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                                c4Var.b(null);
                                            }
                                            x4.j(z6Var);
                                            z6Var.g.set(c4Var.a());
                                            zzos.zzc();
                                            if (fVar.o(null, g3.e0)) {
                                                x4.i(s9Var2);
                                                s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                                d4Var2 = d4Var3;
                                            } else {
                                                d4Var2 = d4Var3;
                                            }
                                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                                h3VarO = x4Var2.o();
                                                h3VarO.h();
                                                if (!TextUtils.isEmpty(h3VarO.m)) {
                                                    zG = x4Var2.g();
                                                    sharedPreferences = d4Var2.c;
                                                    if (sharedPreferences == null) {
                                                        zContains = false;
                                                    } else {
                                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                    }
                                                    if (!zContains) {
                                                        d4Var2.m(!zG);
                                                    }
                                                    if (zG) {
                                                        x4.j(z6Var);
                                                        z6Var.C();
                                                    }
                                                    x8 x8Var5 = x4Var2.k;
                                                    x4.j(x8Var5);
                                                    x8Var5.e.a();
                                                    x4Var2.s().w(new AtomicReference());
                                                    g8 g8VarS5 = x4Var2.s();
                                                    Bundle bundleA5 = d4Var2.w.a();
                                                    g8VarS5.g();
                                                    g8VarS5.h();
                                                    g8VarS5.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS5, g8VarS5.p(false), bundleA5));
                                                }
                                            } else {
                                                zG = x4Var2.g();
                                                sharedPreferences = d4Var2.c;
                                                if (sharedPreferences == null) {
                                                    zContains = false;
                                                } else {
                                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                }
                                                if (!zContains) {
                                                    d4Var2.m(!zG);
                                                }
                                                if (zG) {
                                                    x4.j(z6Var);
                                                    z6Var.C();
                                                }
                                                x8 x8Var6 = x4Var2.k;
                                                x4.j(x8Var6);
                                                x8Var6.e.a();
                                                x4Var2.s().w(new AtomicReference());
                                                g8 g8VarS6 = x4Var2.s();
                                                Bundle bundleA6 = d4Var2.w.a();
                                                g8VarS6.g();
                                                g8VarS6.h();
                                                g8VarS6.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS6, g8VarS6.p(false), bundleA6));
                                            }
                                        } else if (x4Var2.g()) {
                                            x4.i(s9Var);
                                            s9Var3 = s9Var;
                                            if (!s9Var3.N("android.permission.INTERNET")) {
                                                x4.k(p3Var);
                                                p3Var.f.a("App is missing INTERNET permission");
                                            }
                                            if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                                x4.k(p3Var);
                                                p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                            }
                                            context = x4Var2.a;
                                            if (!gi1.c.a(context).c()) {
                                                if (!s9.T(context)) {
                                                    x4.k(p3Var);
                                                    p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                                }
                                                if (!s9.U(context)) {
                                                    x4.k(p3Var);
                                                    p3Var.f.a("AppMeasurementService not registered/enabled");
                                                }
                                            }
                                            x4.k(p3Var);
                                            p3Var.f.a("Uploading is not possible. App measurement disabled");
                                        }
                                        d4Var2.m.a(true);
                                        return;
                                    }
                                    p3 p3Var5 = x4Var.i;
                                    x4.k(p3Var5);
                                    p3Var5.f.a("Failed to load metadata: Metadata bundle is null");
                                    numValueOf = null;
                                    if (numValueOf != null) {
                                        stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                                        if (stringArray == null) {
                                            listAsList = Arrays.asList(stringArray);
                                        } else {
                                            listAsList = null;
                                        }
                                        break;
                                    } else {
                                        listAsList = null;
                                    }
                                    if (listAsList != null) {
                                        h3Var3.i = listAsList;
                                    } else if (listAsList.isEmpty()) {
                                        x4.k(p3Var3);
                                        p3Var3.k.a("Safelisted event list is empty. Ignoring");
                                    } else {
                                        it = listAsList.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                str5 = (String) it.next();
                                                s9Var4 = x4Var4.l;
                                                x4.i(s9Var4);
                                            } else {
                                                h3Var3.i = listAsList;
                                            }
                                        } while (s9Var4.L("safelisted event", str5));
                                    }
                                    if (packageManager != null) {
                                        h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                                    } else {
                                        h3Var3.k = 0;
                                    }
                                    x4Var4.e();
                                    h3Var3.b = true;
                                    p3Var = x4Var2.i;
                                    x4.k(p3Var);
                                    fVar.k();
                                    n3Var = p3Var.l;
                                    n3Var.b(79000L, "App measurement initialized, version");
                                    x4.k(p3Var);
                                    n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                                    strK = h3Var.k();
                                    if (TextUtils.isEmpty(x4Var2.b)) {
                                        if (TextUtils.isEmpty(strK)) {
                                            zEquals = false;
                                        } else {
                                            zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                                        }
                                        if (zEquals) {
                                            x4.k(p3Var);
                                            n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                        } else {
                                            x4.k(p3Var);
                                            n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                                        }
                                    }
                                    x4.k(p3Var);
                                    p3Var.m.a("Debug-level message logging enabled");
                                    i2 = x4Var2.E;
                                    atomicInteger = x4Var2.F;
                                    if (i2 != atomicInteger.get()) {
                                        x4.k(p3Var);
                                        p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                                    }
                                    x4Var2.x = true;
                                    zzcl zzclVar2 = a6Var.g;
                                    v4 v4Var3 = x4Var2.j;
                                    x4.k(v4Var3);
                                    v4Var3.g();
                                    x4.i(d4Var);
                                    u5VarL = d4Var.l();
                                    x4 x4Var6 = fVar.a;
                                    boolN = fVar.n("google_analytics_default_allow_ad_storage");
                                    boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                                    j2 = x4Var2.G;
                                    z6Var = x4Var2.p;
                                    if (boolN == null) {
                                        d4Var2 = d4Var;
                                        if (d4Var2.o(-10)) {
                                            u5Var = new u5(boolN, boolN2, -10);
                                        } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                                u5Var = null;
                                            } else {
                                                u5Var = null;
                                            }
                                        } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            u5Var = null;
                                        } else {
                                            u5Var = null;
                                        }
                                    } else {
                                        d4Var2 = d4Var;
                                        if (d4Var2.o(-10)) {
                                            u5Var = new u5(boolN, boolN2, -10);
                                        } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                                u5Var = null;
                                            } else {
                                                u5Var = null;
                                            }
                                        } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            u5Var = null;
                                        } else {
                                            u5Var = null;
                                        }
                                    }
                                    if (u5Var != null) {
                                        x4.j(z6Var);
                                        z6Var.s(u5Var, j2);
                                        u5VarL = u5Var;
                                    }
                                    x4.j(z6Var);
                                    z6Var.u(u5VarL);
                                    a4Var = d4Var2.e;
                                    if (a4Var.a() == j) {
                                        x4.k(p3Var);
                                        p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                        a4Var.b(j2);
                                    }
                                    x4.j(z6Var);
                                    y9Var = z6Var.l;
                                    if (y9Var.b()) {
                                        d4 d4Var8 = y9Var.a.h;
                                        x4.i(d4Var8);
                                        d4Var8.u.b(null);
                                    }
                                    if (!x4Var2.h()) {
                                        s9Var2 = s9Var;
                                        zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                        c4Var = d4Var2.f;
                                        if (zIsEmpty) {
                                            h3VarO2 = x4Var2.o();
                                            h3VarO2.h();
                                            if (TextUtils.isEmpty(h3VarO2.m)) {
                                                x4.i(s9Var2);
                                                strL = x4Var2.o().l();
                                                d4Var2.g();
                                                string2 = d4Var2.k().getString("gmp_app_id", null);
                                                h3 h3VarO15 = x4Var2.o();
                                                h3VarO15.h();
                                                str4 = h3VarO15.m;
                                                d4Var2.g();
                                                d4Var3 = d4Var2;
                                                if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                    x4.k(p3Var);
                                                    p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                    d4Var3.g();
                                                    d4Var3.g();
                                                    if (d4Var3.k().contains("measurement_enabled")) {
                                                        boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                    } else {
                                                        boolValueOf = null;
                                                    }
                                                    SharedPreferences.Editor editorEdit116 = d4Var3.k().edit();
                                                    editorEdit116.clear();
                                                    editorEdit116.apply();
                                                    if (boolValueOf != null) {
                                                        d4Var3.g();
                                                        SharedPreferences.Editor editorEdit117 = d4Var3.k().edit();
                                                        editorEdit117.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                        editorEdit117.apply();
                                                    }
                                                    x4Var2.p().l();
                                                    x4Var2.u.v();
                                                    x4Var2.u.u();
                                                    a4Var.b(j2);
                                                    c4Var.b(null);
                                                }
                                                String strL8 = x4Var2.o().l();
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit118 = d4Var3.k().edit();
                                                editorEdit118.putString("gmp_app_id", strL8);
                                                editorEdit118.apply();
                                                h3 h3VarO16 = x4Var2.o();
                                                h3VarO16.h();
                                                String str17 = h3VarO16.m;
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit119 = d4Var3.k().edit();
                                                editorEdit119.putString("admob_app_id", str17);
                                                editorEdit119.apply();
                                            } else {
                                                d4Var3 = d4Var2;
                                            }
                                        } else {
                                            x4.i(s9Var2);
                                            strL = x4Var2.o().l();
                                            d4Var2.g();
                                            string2 = d4Var2.k().getString("gmp_app_id", null);
                                            h3 h3VarO17 = x4Var2.o();
                                            h3VarO17.h();
                                            str4 = h3VarO17.m;
                                            d4Var2.g();
                                            d4Var3 = d4Var2;
                                            if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                x4.k(p3Var);
                                                p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                d4Var3.g();
                                                d4Var3.g();
                                                if (d4Var3.k().contains("measurement_enabled")) {
                                                    boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                SharedPreferences.Editor editorEdit1110 = d4Var3.k().edit();
                                                editorEdit1110.clear();
                                                editorEdit1110.apply();
                                                if (boolValueOf != null) {
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit1111 = d4Var3.k().edit();
                                                    editorEdit1111.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                    editorEdit1111.apply();
                                                }
                                                x4Var2.p().l();
                                                x4Var2.u.v();
                                                x4Var2.u.u();
                                                a4Var.b(j2);
                                                c4Var.b(null);
                                            }
                                            String strL9 = x4Var2.o().l();
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit1112 = d4Var3.k().edit();
                                            editorEdit1112.putString("gmp_app_id", strL9);
                                            editorEdit1112.apply();
                                            h3 h3VarO18 = x4Var2.o();
                                            h3VarO18.h();
                                            String str18 = h3VarO18.m;
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit1113 = d4Var3.k().edit();
                                            editorEdit1113.putString("admob_app_id", str18);
                                            editorEdit1113.apply();
                                        }
                                        if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                            c4Var.b(null);
                                        }
                                        x4.j(z6Var);
                                        z6Var.g.set(c4Var.a());
                                        zzos.zzc();
                                        if (fVar.o(null, g3.e0)) {
                                            x4.i(s9Var2);
                                            s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                            d4Var2 = d4Var3;
                                        } else {
                                            d4Var2 = d4Var3;
                                        }
                                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            h3VarO = x4Var2.o();
                                            h3VarO.h();
                                            if (!TextUtils.isEmpty(h3VarO.m)) {
                                                zG = x4Var2.g();
                                                sharedPreferences = d4Var2.c;
                                                if (sharedPreferences == null) {
                                                    zContains = false;
                                                } else {
                                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                }
                                                if (!zContains) {
                                                    d4Var2.m(!zG);
                                                }
                                                if (zG) {
                                                    x4.j(z6Var);
                                                    z6Var.C();
                                                }
                                                x8 x8Var7 = x4Var2.k;
                                                x4.j(x8Var7);
                                                x8Var7.e.a();
                                                x4Var2.s().w(new AtomicReference());
                                                g8 g8VarS7 = x4Var2.s();
                                                Bundle bundleA7 = d4Var2.w.a();
                                                g8VarS7.g();
                                                g8VarS7.h();
                                                g8VarS7.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS7, g8VarS7.p(false), bundleA7));
                                            }
                                        } else {
                                            zG = x4Var2.g();
                                            sharedPreferences = d4Var2.c;
                                            if (sharedPreferences == null) {
                                                zContains = false;
                                            } else {
                                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                                            }
                                            if (!zContains) {
                                                d4Var2.m(!zG);
                                            }
                                            if (zG) {
                                                x4.j(z6Var);
                                                z6Var.C();
                                            }
                                            x8 x8Var8 = x4Var2.k;
                                            x4.j(x8Var8);
                                            x8Var8.e.a();
                                            x4Var2.s().w(new AtomicReference());
                                            g8 g8VarS8 = x4Var2.s();
                                            Bundle bundleA8 = d4Var2.w.a();
                                            g8VarS8.g();
                                            g8VarS8.h();
                                            g8VarS8.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS8, g8VarS8.p(false), bundleA8));
                                        }
                                    } else if (x4Var2.g()) {
                                        x4.i(s9Var);
                                        s9Var3 = s9Var;
                                        if (!s9Var3.N("android.permission.INTERNET")) {
                                            x4.k(p3Var);
                                            p3Var.f.a("App is missing INTERNET permission");
                                        }
                                        if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                            x4.k(p3Var);
                                            p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                        }
                                        context = x4Var2.a;
                                        if (!gi1.c.a(context).c()) {
                                            if (!s9.T(context)) {
                                                x4.k(p3Var);
                                                p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                            }
                                            if (!s9.U(context)) {
                                                x4.k(p3Var);
                                                p3Var.f.a("AppMeasurementService not registered/enabled");
                                            }
                                        }
                                        x4.k(p3Var);
                                        p3Var.f.a("Uploading is not possible. App measurement disabled");
                                    }
                                    d4Var2.m.a(true);
                                    return;
                                }
                                j = 0;
                                iL = x4Var4.l();
                                switch (iL) {
                                    case 0:
                                        x4.k(p3Var3);
                                        p3Var3.n.a("App measurement collection enabled");
                                        break;
                                    case 1:
                                        x4.k(p3Var3);
                                        p3Var3.l.a("App measurement deactivated via the manifest");
                                        break;
                                    case 2:
                                        x4.k(p3Var3);
                                        p3Var3.n.a("App measurement deactivated via the init parameters");
                                        break;
                                    case 3:
                                        x4.k(p3Var3);
                                        p3Var3.l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                                        break;
                                    case 4:
                                        x4.k(p3Var3);
                                        p3Var3.l.a("App measurement disabled via the manifest");
                                        break;
                                    case 5:
                                        x4.k(p3Var3);
                                        p3Var3.n.a("App measurement disabled via the init parameters");
                                        break;
                                    case 6:
                                        x4.k(p3Var3);
                                        p3Var3.k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                                        break;
                                    case 7:
                                        x4.k(p3Var3);
                                        p3Var3.l.a("App measurement disabled via the global data collection setting");
                                        break;
                                    default:
                                        x4.k(p3Var3);
                                        p3Var3.l.a("App measurement disabled due to denied storage consent");
                                        break;
                                }
                                h3Var3.l = "";
                                h3Var3.m = "";
                                if (z) {
                                    h3Var3.m = str3;
                                }
                                strB = t0.b(context3, strA);
                                if (TextUtils.isEmpty(strB)) {
                                    str8 = strB;
                                }
                                h3Var3.l = str8;
                                if (!TextUtils.isEmpty(strB)) {
                                    resources = context3.getResources();
                                    if (!TextUtils.isEmpty(strA)) {
                                        strA = r4.a(context3);
                                    }
                                    identifier = resources.getIdentifier("admob_app_id", "string", strA);
                                    if (identifier != 0) {
                                        string3 = resources.getString(identifier);
                                    } else {
                                        string3 = null;
                                    }
                                    h3Var3.m = string3;
                                    break;
                                }
                                if (iL == 0) {
                                    x4.k(p3Var3);
                                    n3 n3Var3 = p3Var3.n;
                                    String str19 = h3Var3.c;
                                    if (TextUtils.isEmpty(h3Var3.l)) {
                                        str6 = h3Var3.m;
                                    } else {
                                        str6 = h3Var3.l;
                                    }
                                    n3Var3.c(str19, str6, "App measurement enabled for app package, google app id");
                                    break;
                                }
                                h3Var3.i = null;
                                f fVar3 = x4Var4.g;
                                fVar3.getClass();
                                com.google.android.gms.common.internal.g.e("analytics.safelisted_events");
                                bundleM = fVar3.m();
                                x4Var = fVar3.a;
                                if (bundleM == null) {
                                    if (!bundleM.containsKey("analytics.safelisted_events")) {
                                        numValueOf = Integer.valueOf(bundleM.getInt("analytics.safelisted_events"));
                                    }
                                    if (numValueOf != null) {
                                        stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                                        if (stringArray == null) {
                                            listAsList = Arrays.asList(stringArray);
                                        } else {
                                            listAsList = null;
                                        }
                                        break;
                                    } else {
                                        listAsList = null;
                                    }
                                    if (listAsList != null) {
                                        h3Var3.i = listAsList;
                                    } else if (listAsList.isEmpty()) {
                                        x4.k(p3Var3);
                                        p3Var3.k.a("Safelisted event list is empty. Ignoring");
                                    } else {
                                        it = listAsList.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                str5 = (String) it.next();
                                                s9Var4 = x4Var4.l;
                                                x4.i(s9Var4);
                                            } else {
                                                h3Var3.i = listAsList;
                                            }
                                        } while (s9Var4.L("safelisted event", str5));
                                    }
                                    if (packageManager != null) {
                                        h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                                    } else {
                                        h3Var3.k = 0;
                                    }
                                    x4Var4.e();
                                    h3Var3.b = true;
                                    p3Var = x4Var2.i;
                                    x4.k(p3Var);
                                    fVar.k();
                                    n3Var = p3Var.l;
                                    n3Var.b(79000L, "App measurement initialized, version");
                                    x4.k(p3Var);
                                    n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                                    strK = h3Var.k();
                                    if (TextUtils.isEmpty(x4Var2.b)) {
                                        if (TextUtils.isEmpty(strK)) {
                                            zEquals = false;
                                        } else {
                                            zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                                        }
                                        if (zEquals) {
                                            x4.k(p3Var);
                                            n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                        } else {
                                            x4.k(p3Var);
                                            n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                                        }
                                    }
                                    x4.k(p3Var);
                                    p3Var.m.a("Debug-level message logging enabled");
                                    i2 = x4Var2.E;
                                    atomicInteger = x4Var2.F;
                                    if (i2 != atomicInteger.get()) {
                                        x4.k(p3Var);
                                        p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                                    }
                                    x4Var2.x = true;
                                    zzcl zzclVar3 = a6Var.g;
                                    v4 v4Var4 = x4Var2.j;
                                    x4.k(v4Var4);
                                    v4Var4.g();
                                    x4.i(d4Var);
                                    u5VarL = d4Var.l();
                                    x4 x4Var7 = fVar.a;
                                    boolN = fVar.n("google_analytics_default_allow_ad_storage");
                                    boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                                    j2 = x4Var2.G;
                                    z6Var = x4Var2.p;
                                    if (boolN == null) {
                                        d4Var2 = d4Var;
                                        if (d4Var2.o(-10)) {
                                            u5Var = new u5(boolN, boolN2, -10);
                                        } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                                u5Var = null;
                                            } else {
                                                u5Var = null;
                                            }
                                        } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            u5Var = null;
                                        } else {
                                            u5Var = null;
                                        }
                                    } else {
                                        d4Var2 = d4Var;
                                        if (d4Var2.o(-10)) {
                                            u5Var = new u5(boolN, boolN2, -10);
                                        } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                                u5Var = null;
                                            } else {
                                                u5Var = null;
                                            }
                                        } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            u5Var = null;
                                        } else {
                                            u5Var = null;
                                        }
                                    }
                                    if (u5Var != null) {
                                        x4.j(z6Var);
                                        z6Var.s(u5Var, j2);
                                        u5VarL = u5Var;
                                    }
                                    x4.j(z6Var);
                                    z6Var.u(u5VarL);
                                    a4Var = d4Var2.e;
                                    if (a4Var.a() == j) {
                                        x4.k(p3Var);
                                        p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                        a4Var.b(j2);
                                    }
                                    x4.j(z6Var);
                                    y9Var = z6Var.l;
                                    if (y9Var.b()) {
                                        d4 d4Var9 = y9Var.a.h;
                                        x4.i(d4Var9);
                                        d4Var9.u.b(null);
                                    }
                                    if (!x4Var2.h()) {
                                        s9Var2 = s9Var;
                                        zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                        c4Var = d4Var2.f;
                                        if (zIsEmpty) {
                                            h3VarO2 = x4Var2.o();
                                            h3VarO2.h();
                                            if (TextUtils.isEmpty(h3VarO2.m)) {
                                                x4.i(s9Var2);
                                                strL = x4Var2.o().l();
                                                d4Var2.g();
                                                string2 = d4Var2.k().getString("gmp_app_id", null);
                                                h3 h3VarO19 = x4Var2.o();
                                                h3VarO19.h();
                                                str4 = h3VarO19.m;
                                                d4Var2.g();
                                                d4Var3 = d4Var2;
                                                if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                    x4.k(p3Var);
                                                    p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                    d4Var3.g();
                                                    d4Var3.g();
                                                    if (d4Var3.k().contains("measurement_enabled")) {
                                                        boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                    } else {
                                                        boolValueOf = null;
                                                    }
                                                    SharedPreferences.Editor editorEdit1114 = d4Var3.k().edit();
                                                    editorEdit1114.clear();
                                                    editorEdit1114.apply();
                                                    if (boolValueOf != null) {
                                                        d4Var3.g();
                                                        SharedPreferences.Editor editorEdit1115 = d4Var3.k().edit();
                                                        editorEdit1115.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                        editorEdit1115.apply();
                                                    }
                                                    x4Var2.p().l();
                                                    x4Var2.u.v();
                                                    x4Var2.u.u();
                                                    a4Var.b(j2);
                                                    c4Var.b(null);
                                                }
                                                String strL10 = x4Var2.o().l();
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit1116 = d4Var3.k().edit();
                                                editorEdit1116.putString("gmp_app_id", strL10);
                                                editorEdit1116.apply();
                                                h3 h3VarO110 = x4Var2.o();
                                                h3VarO110.h();
                                                String str110 = h3VarO110.m;
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit1117 = d4Var3.k().edit();
                                                editorEdit1117.putString("admob_app_id", str110);
                                                editorEdit1117.apply();
                                            } else {
                                                d4Var3 = d4Var2;
                                            }
                                        } else {
                                            x4.i(s9Var2);
                                            strL = x4Var2.o().l();
                                            d4Var2.g();
                                            string2 = d4Var2.k().getString("gmp_app_id", null);
                                            h3 h3VarO111 = x4Var2.o();
                                            h3VarO111.h();
                                            str4 = h3VarO111.m;
                                            d4Var2.g();
                                            d4Var3 = d4Var2;
                                            if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                x4.k(p3Var);
                                                p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                d4Var3.g();
                                                d4Var3.g();
                                                if (d4Var3.k().contains("measurement_enabled")) {
                                                    boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                SharedPreferences.Editor editorEdit1118 = d4Var3.k().edit();
                                                editorEdit1118.clear();
                                                editorEdit1118.apply();
                                                if (boolValueOf != null) {
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit1119 = d4Var3.k().edit();
                                                    editorEdit1119.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                    editorEdit1119.apply();
                                                }
                                                x4Var2.p().l();
                                                x4Var2.u.v();
                                                x4Var2.u.u();
                                                a4Var.b(j2);
                                                c4Var.b(null);
                                            }
                                            String strL11 = x4Var2.o().l();
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit11110 = d4Var3.k().edit();
                                            editorEdit11110.putString("gmp_app_id", strL11);
                                            editorEdit11110.apply();
                                            h3 h3VarO112 = x4Var2.o();
                                            h3VarO112.h();
                                            String str111 = h3VarO112.m;
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit11111 = d4Var3.k().edit();
                                            editorEdit11111.putString("admob_app_id", str111);
                                            editorEdit11111.apply();
                                        }
                                        if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                            c4Var.b(null);
                                        }
                                        x4.j(z6Var);
                                        z6Var.g.set(c4Var.a());
                                        zzos.zzc();
                                        if (fVar.o(null, g3.e0)) {
                                            x4.i(s9Var2);
                                            s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                            d4Var2 = d4Var3;
                                        } else {
                                            d4Var2 = d4Var3;
                                        }
                                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            h3VarO = x4Var2.o();
                                            h3VarO.h();
                                            if (!TextUtils.isEmpty(h3VarO.m)) {
                                                zG = x4Var2.g();
                                                sharedPreferences = d4Var2.c;
                                                if (sharedPreferences == null) {
                                                    zContains = false;
                                                } else {
                                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                                }
                                                if (!zContains) {
                                                    d4Var2.m(!zG);
                                                }
                                                if (zG) {
                                                    x4.j(z6Var);
                                                    z6Var.C();
                                                }
                                                x8 x8Var9 = x4Var2.k;
                                                x4.j(x8Var9);
                                                x8Var9.e.a();
                                                x4Var2.s().w(new AtomicReference());
                                                g8 g8VarS9 = x4Var2.s();
                                                Bundle bundleA9 = d4Var2.w.a();
                                                g8VarS9.g();
                                                g8VarS9.h();
                                                g8VarS9.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS9, g8VarS9.p(false), bundleA9));
                                            }
                                        } else {
                                            zG = x4Var2.g();
                                            sharedPreferences = d4Var2.c;
                                            if (sharedPreferences == null) {
                                                zContains = false;
                                            } else {
                                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                                            }
                                            if (!zContains) {
                                                d4Var2.m(!zG);
                                            }
                                            if (zG) {
                                                x4.j(z6Var);
                                                z6Var.C();
                                            }
                                            x8 x8Var10 = x4Var2.k;
                                            x4.j(x8Var10);
                                            x8Var10.e.a();
                                            x4Var2.s().w(new AtomicReference());
                                            g8 g8VarS10 = x4Var2.s();
                                            Bundle bundleA10 = d4Var2.w.a();
                                            g8VarS10.g();
                                            g8VarS10.h();
                                            g8VarS10.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS10, g8VarS10.p(false), bundleA10));
                                        }
                                    } else if (x4Var2.g()) {
                                        x4.i(s9Var);
                                        s9Var3 = s9Var;
                                        if (!s9Var3.N("android.permission.INTERNET")) {
                                            x4.k(p3Var);
                                            p3Var.f.a("App is missing INTERNET permission");
                                        }
                                        if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                            x4.k(p3Var);
                                            p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                        }
                                        context = x4Var2.a;
                                        if (!gi1.c.a(context).c()) {
                                            if (!s9.T(context)) {
                                                x4.k(p3Var);
                                                p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                            }
                                            if (!s9.U(context)) {
                                                x4.k(p3Var);
                                                p3Var.f.a("AppMeasurementService not registered/enabled");
                                            }
                                        }
                                        x4.k(p3Var);
                                        p3Var.f.a("Uploading is not possible. App measurement disabled");
                                    }
                                    d4Var2.m.a(true);
                                    return;
                                }
                                p3 p3Var6 = x4Var.i;
                                x4.k(p3Var6);
                                p3Var6.f.a("Failed to load metadata: Metadata bundle is null");
                                numValueOf = null;
                                if (numValueOf != null) {
                                    stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                                    if (stringArray == null) {
                                        listAsList = Arrays.asList(stringArray);
                                    } else {
                                        listAsList = null;
                                    }
                                    break;
                                } else {
                                    listAsList = null;
                                }
                                if (listAsList != null) {
                                    h3Var3.i = listAsList;
                                } else if (listAsList.isEmpty()) {
                                    x4.k(p3Var3);
                                    p3Var3.k.a("Safelisted event list is empty. Ignoring");
                                } else {
                                    it = listAsList.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            str5 = (String) it.next();
                                            s9Var4 = x4Var4.l;
                                            x4.i(s9Var4);
                                        } else {
                                            h3Var3.i = listAsList;
                                        }
                                    } while (s9Var4.L("safelisted event", str5));
                                }
                                if (packageManager != null) {
                                    h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                                } else {
                                    h3Var3.k = 0;
                                }
                                x4Var4.e();
                                h3Var3.b = true;
                                p3Var = x4Var2.i;
                                x4.k(p3Var);
                                fVar.k();
                                n3Var = p3Var.l;
                                n3Var.b(79000L, "App measurement initialized, version");
                                x4.k(p3Var);
                                n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                                strK = h3Var.k();
                                if (TextUtils.isEmpty(x4Var2.b)) {
                                    if (TextUtils.isEmpty(strK)) {
                                        zEquals = false;
                                    } else {
                                        zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                                    }
                                    if (zEquals) {
                                        x4.k(p3Var);
                                        n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                    } else {
                                        x4.k(p3Var);
                                        n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                                    }
                                }
                                x4.k(p3Var);
                                p3Var.m.a("Debug-level message logging enabled");
                                i2 = x4Var2.E;
                                atomicInteger = x4Var2.F;
                                if (i2 != atomicInteger.get()) {
                                    x4.k(p3Var);
                                    p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                                }
                                x4Var2.x = true;
                                zzcl zzclVar4 = a6Var.g;
                                v4 v4Var5 = x4Var2.j;
                                x4.k(v4Var5);
                                v4Var5.g();
                                x4.i(d4Var);
                                u5VarL = d4Var.l();
                                x4 x4Var8 = fVar.a;
                                boolN = fVar.n("google_analytics_default_allow_ad_storage");
                                boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                                j2 = x4Var2.G;
                                z6Var = x4Var2.p;
                                if (boolN == null) {
                                    d4Var2 = d4Var;
                                    if (d4Var2.o(-10)) {
                                        u5Var = new u5(boolN, boolN2, -10);
                                    } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            u5Var = null;
                                        } else {
                                            u5Var = null;
                                        }
                                    } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                } else {
                                    d4Var2 = d4Var;
                                    if (d4Var2.o(-10)) {
                                        u5Var = new u5(boolN, boolN2, -10);
                                    } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            u5Var = null;
                                        } else {
                                            u5Var = null;
                                        }
                                    } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                }
                                if (u5Var != null) {
                                    x4.j(z6Var);
                                    z6Var.s(u5Var, j2);
                                    u5VarL = u5Var;
                                }
                                x4.j(z6Var);
                                z6Var.u(u5VarL);
                                a4Var = d4Var2.e;
                                if (a4Var.a() == j) {
                                    x4.k(p3Var);
                                    p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                    a4Var.b(j2);
                                }
                                x4.j(z6Var);
                                y9Var = z6Var.l;
                                if (y9Var.b()) {
                                    d4 d4Var10 = y9Var.a.h;
                                    x4.i(d4Var10);
                                    d4Var10.u.b(null);
                                }
                                if (!x4Var2.h()) {
                                    s9Var2 = s9Var;
                                    zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                    c4Var = d4Var2.f;
                                    if (zIsEmpty) {
                                        h3VarO2 = x4Var2.o();
                                        h3VarO2.h();
                                        if (TextUtils.isEmpty(h3VarO2.m)) {
                                            x4.i(s9Var2);
                                            strL = x4Var2.o().l();
                                            d4Var2.g();
                                            string2 = d4Var2.k().getString("gmp_app_id", null);
                                            h3 h3VarO113 = x4Var2.o();
                                            h3VarO113.h();
                                            str4 = h3VarO113.m;
                                            d4Var2.g();
                                            d4Var3 = d4Var2;
                                            if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                x4.k(p3Var);
                                                p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                d4Var3.g();
                                                d4Var3.g();
                                                if (d4Var3.k().contains("measurement_enabled")) {
                                                    boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                SharedPreferences.Editor editorEdit11112 = d4Var3.k().edit();
                                                editorEdit11112.clear();
                                                editorEdit11112.apply();
                                                if (boolValueOf != null) {
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit11113 = d4Var3.k().edit();
                                                    editorEdit11113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                    editorEdit11113.apply();
                                                }
                                                x4Var2.p().l();
                                                x4Var2.u.v();
                                                x4Var2.u.u();
                                                a4Var.b(j2);
                                                c4Var.b(null);
                                            }
                                            String strL12 = x4Var2.o().l();
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit11114 = d4Var3.k().edit();
                                            editorEdit11114.putString("gmp_app_id", strL12);
                                            editorEdit11114.apply();
                                            h3 h3VarO114 = x4Var2.o();
                                            h3VarO114.h();
                                            String str112 = h3VarO114.m;
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit11115 = d4Var3.k().edit();
                                            editorEdit11115.putString("admob_app_id", str112);
                                            editorEdit11115.apply();
                                        } else {
                                            d4Var3 = d4Var2;
                                        }
                                    } else {
                                        x4.i(s9Var2);
                                        strL = x4Var2.o().l();
                                        d4Var2.g();
                                        string2 = d4Var2.k().getString("gmp_app_id", null);
                                        h3 h3VarO115 = x4Var2.o();
                                        h3VarO115.h();
                                        str4 = h3VarO115.m;
                                        d4Var2.g();
                                        d4Var3 = d4Var2;
                                        if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                            x4.k(p3Var);
                                            p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                            d4Var3.g();
                                            d4Var3.g();
                                            if (d4Var3.k().contains("measurement_enabled")) {
                                                boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            SharedPreferences.Editor editorEdit11116 = d4Var3.k().edit();
                                            editorEdit11116.clear();
                                            editorEdit11116.apply();
                                            if (boolValueOf != null) {
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit11117 = d4Var3.k().edit();
                                                editorEdit11117.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                editorEdit11117.apply();
                                            }
                                            x4Var2.p().l();
                                            x4Var2.u.v();
                                            x4Var2.u.u();
                                            a4Var.b(j2);
                                            c4Var.b(null);
                                        }
                                        String strL13 = x4Var2.o().l();
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit11118 = d4Var3.k().edit();
                                        editorEdit11118.putString("gmp_app_id", strL13);
                                        editorEdit11118.apply();
                                        h3 h3VarO116 = x4Var2.o();
                                        h3VarO116.h();
                                        String str113 = h3VarO116.m;
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit11119 = d4Var3.k().edit();
                                        editorEdit11119.putString("admob_app_id", str113);
                                        editorEdit11119.apply();
                                    }
                                    if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                        c4Var.b(null);
                                    }
                                    x4.j(z6Var);
                                    z6Var.g.set(c4Var.a());
                                    zzos.zzc();
                                    if (fVar.o(null, g3.e0)) {
                                        x4.i(s9Var2);
                                        s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                        d4Var2 = d4Var3;
                                    } else {
                                        d4Var2 = d4Var3;
                                    }
                                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        h3VarO = x4Var2.o();
                                        h3VarO.h();
                                        if (!TextUtils.isEmpty(h3VarO.m)) {
                                            zG = x4Var2.g();
                                            sharedPreferences = d4Var2.c;
                                            if (sharedPreferences == null) {
                                                zContains = false;
                                            } else {
                                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                                            }
                                            if (!zContains) {
                                                d4Var2.m(!zG);
                                            }
                                            if (zG) {
                                                x4.j(z6Var);
                                                z6Var.C();
                                            }
                                            x8 x8Var11 = x4Var2.k;
                                            x4.j(x8Var11);
                                            x8Var11.e.a();
                                            x4Var2.s().w(new AtomicReference());
                                            g8 g8VarS11 = x4Var2.s();
                                            Bundle bundleA11 = d4Var2.w.a();
                                            g8VarS11.g();
                                            g8VarS11.h();
                                            g8VarS11.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS11, g8VarS11.p(false), bundleA11));
                                        }
                                    } else {
                                        zG = x4Var2.g();
                                        sharedPreferences = d4Var2.c;
                                        if (sharedPreferences == null) {
                                            zContains = false;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains) {
                                            d4Var2.m(!zG);
                                        }
                                        if (zG) {
                                            x4.j(z6Var);
                                            z6Var.C();
                                        }
                                        x8 x8Var12 = x4Var2.k;
                                        x4.j(x8Var12);
                                        x8Var12.e.a();
                                        x4Var2.s().w(new AtomicReference());
                                        g8 g8VarS12 = x4Var2.s();
                                        Bundle bundleA12 = d4Var2.w.a();
                                        g8VarS12.g();
                                        g8VarS12.h();
                                        g8VarS12.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS12, g8VarS12.p(false), bundleA12));
                                    }
                                } else if (x4Var2.g()) {
                                    x4.i(s9Var);
                                    s9Var3 = s9Var;
                                    if (!s9Var3.N("android.permission.INTERNET")) {
                                        x4.k(p3Var);
                                        p3Var.f.a("App is missing INTERNET permission");
                                    }
                                    if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                        x4.k(p3Var);
                                        p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    context = x4Var2.a;
                                    if (!gi1.c.a(context).c()) {
                                        if (!s9.T(context)) {
                                            x4.k(p3Var);
                                            p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                        }
                                        if (!s9.U(context)) {
                                            x4.k(p3Var);
                                            p3Var.f.a("AppMeasurementService not registered/enabled");
                                        }
                                    }
                                    x4.k(p3Var);
                                    p3Var.f.a("Uploading is not possible. App measurement disabled");
                                }
                                d4Var2.m.a(true);
                                return;
                            }
                            str9 = "manual_install";
                            packageInfo = packageManager.getPackageInfo(context3.getPackageName(), 0);
                            if (packageInfo != null) {
                                applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(applicationLabel)) {
                                    string = applicationLabel.toString();
                                } else {
                                    string = str7;
                                }
                                str = packageInfo.versionName;
                                i = packageInfo.versionCode;
                                packageManager = packageManager;
                                str2 = installerPackageName;
                            }
                            break;
                        } catch (PackageManager.NameNotFoundException unused6) {
                            string = str7;
                        }
                        installerPackageName = str9;
                        h3Var3.c = packageName;
                        h3Var3.f = str2;
                        h3Var3.d = str;
                        h3Var3.e = i;
                        h3Var3.g = 0L;
                        str3 = x4Var4.b;
                        if (!TextUtils.isEmpty(str3)) {
                            j = 0;
                            if ("am".equals(x4Var4.c)) {
                            }
                            iL = x4Var4.l();
                            switch (iL) {
                                case 0:
                                    x4.k(p3Var3);
                                    p3Var3.n.a("App measurement collection enabled");
                                    break;
                                case 1:
                                    x4.k(p3Var3);
                                    p3Var3.l.a("App measurement deactivated via the manifest");
                                    break;
                                case 2:
                                    x4.k(p3Var3);
                                    p3Var3.n.a("App measurement deactivated via the init parameters");
                                    break;
                                case 3:
                                    x4.k(p3Var3);
                                    p3Var3.l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                                    break;
                                case 4:
                                    x4.k(p3Var3);
                                    p3Var3.l.a("App measurement disabled via the manifest");
                                    break;
                                case 5:
                                    x4.k(p3Var3);
                                    p3Var3.n.a("App measurement disabled via the init parameters");
                                    break;
                                case 6:
                                    x4.k(p3Var3);
                                    p3Var3.k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                                    break;
                                case 7:
                                    x4.k(p3Var3);
                                    p3Var3.l.a("App measurement disabled via the global data collection setting");
                                    break;
                                default:
                                    x4.k(p3Var3);
                                    p3Var3.l.a("App measurement disabled due to denied storage consent");
                                    break;
                            }
                            h3Var3.l = "";
                            h3Var3.m = "";
                            if (z) {
                                h3Var3.m = str3;
                            }
                            strB = t0.b(context3, strA);
                            if (TextUtils.isEmpty(strB)) {
                                str8 = strB;
                            }
                            h3Var3.l = str8;
                            if (!TextUtils.isEmpty(strB)) {
                                resources = context3.getResources();
                                if (!TextUtils.isEmpty(strA)) {
                                    strA = r4.a(context3);
                                }
                                identifier = resources.getIdentifier("admob_app_id", "string", strA);
                                if (identifier != 0) {
                                    string3 = resources.getString(identifier);
                                } else {
                                    string3 = null;
                                }
                                h3Var3.m = string3;
                                break;
                            }
                            if (iL == 0) {
                                x4.k(p3Var3);
                                n3 n3Var4 = p3Var3.n;
                                String str114 = h3Var3.c;
                                if (TextUtils.isEmpty(h3Var3.l)) {
                                    str6 = h3Var3.m;
                                } else {
                                    str6 = h3Var3.l;
                                }
                                n3Var4.c(str114, str6, "App measurement enabled for app package, google app id");
                                break;
                            }
                            h3Var3.i = null;
                            f fVar4 = x4Var4.g;
                            fVar4.getClass();
                            com.google.android.gms.common.internal.g.e("analytics.safelisted_events");
                            bundleM = fVar4.m();
                            x4Var = fVar4.a;
                            if (bundleM == null) {
                                if (!bundleM.containsKey("analytics.safelisted_events")) {
                                    numValueOf = Integer.valueOf(bundleM.getInt("analytics.safelisted_events"));
                                }
                                if (numValueOf != null) {
                                    stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                                    if (stringArray == null) {
                                        listAsList = Arrays.asList(stringArray);
                                    } else {
                                        listAsList = null;
                                    }
                                    break;
                                } else {
                                    listAsList = null;
                                }
                                if (listAsList != null) {
                                    h3Var3.i = listAsList;
                                } else if (listAsList.isEmpty()) {
                                    x4.k(p3Var3);
                                    p3Var3.k.a("Safelisted event list is empty. Ignoring");
                                } else {
                                    it = listAsList.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            str5 = (String) it.next();
                                            s9Var4 = x4Var4.l;
                                            x4.i(s9Var4);
                                        } else {
                                            h3Var3.i = listAsList;
                                        }
                                    } while (s9Var4.L("safelisted event", str5));
                                }
                                if (packageManager != null) {
                                    h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                                } else {
                                    h3Var3.k = 0;
                                }
                                x4Var4.e();
                                h3Var3.b = true;
                                p3Var = x4Var2.i;
                                x4.k(p3Var);
                                fVar.k();
                                n3Var = p3Var.l;
                                n3Var.b(79000L, "App measurement initialized, version");
                                x4.k(p3Var);
                                n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                                strK = h3Var.k();
                                if (TextUtils.isEmpty(x4Var2.b)) {
                                    if (TextUtils.isEmpty(strK)) {
                                        zEquals = false;
                                    } else {
                                        zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                                    }
                                    if (zEquals) {
                                        x4.k(p3Var);
                                        n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                    } else {
                                        x4.k(p3Var);
                                        n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                                    }
                                }
                                x4.k(p3Var);
                                p3Var.m.a("Debug-level message logging enabled");
                                i2 = x4Var2.E;
                                atomicInteger = x4Var2.F;
                                if (i2 != atomicInteger.get()) {
                                    x4.k(p3Var);
                                    p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                                }
                                x4Var2.x = true;
                                zzcl zzclVar5 = a6Var.g;
                                v4 v4Var6 = x4Var2.j;
                                x4.k(v4Var6);
                                v4Var6.g();
                                x4.i(d4Var);
                                u5VarL = d4Var.l();
                                x4 x4Var9 = fVar.a;
                                boolN = fVar.n("google_analytics_default_allow_ad_storage");
                                boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                                j2 = x4Var2.G;
                                z6Var = x4Var2.p;
                                if (boolN == null) {
                                    d4Var2 = d4Var;
                                    if (d4Var2.o(-10)) {
                                        u5Var = new u5(boolN, boolN2, -10);
                                    } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            u5Var = null;
                                        } else {
                                            u5Var = null;
                                        }
                                    } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                } else {
                                    d4Var2 = d4Var;
                                    if (d4Var2.o(-10)) {
                                        u5Var = new u5(boolN, boolN2, -10);
                                    } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                                            u5Var = null;
                                        } else {
                                            u5Var = null;
                                        }
                                    } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                }
                                if (u5Var != null) {
                                    x4.j(z6Var);
                                    z6Var.s(u5Var, j2);
                                    u5VarL = u5Var;
                                }
                                x4.j(z6Var);
                                z6Var.u(u5VarL);
                                a4Var = d4Var2.e;
                                if (a4Var.a() == j) {
                                    x4.k(p3Var);
                                    p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                    a4Var.b(j2);
                                }
                                x4.j(z6Var);
                                y9Var = z6Var.l;
                                if (y9Var.b()) {
                                    d4 d4Var11 = y9Var.a.h;
                                    x4.i(d4Var11);
                                    d4Var11.u.b(null);
                                }
                                if (!x4Var2.h()) {
                                    s9Var2 = s9Var;
                                    zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                    c4Var = d4Var2.f;
                                    if (zIsEmpty) {
                                        h3VarO2 = x4Var2.o();
                                        h3VarO2.h();
                                        if (TextUtils.isEmpty(h3VarO2.m)) {
                                            x4.i(s9Var2);
                                            strL = x4Var2.o().l();
                                            d4Var2.g();
                                            string2 = d4Var2.k().getString("gmp_app_id", null);
                                            h3 h3VarO117 = x4Var2.o();
                                            h3VarO117.h();
                                            str4 = h3VarO117.m;
                                            d4Var2.g();
                                            d4Var3 = d4Var2;
                                            if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                                x4.k(p3Var);
                                                p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                                d4Var3.g();
                                                d4Var3.g();
                                                if (d4Var3.k().contains("measurement_enabled")) {
                                                    boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                SharedPreferences.Editor editorEdit111110 = d4Var3.k().edit();
                                                editorEdit111110.clear();
                                                editorEdit111110.apply();
                                                if (boolValueOf != null) {
                                                    d4Var3.g();
                                                    SharedPreferences.Editor editorEdit111111 = d4Var3.k().edit();
                                                    editorEdit111111.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                    editorEdit111111.apply();
                                                }
                                                x4Var2.p().l();
                                                x4Var2.u.v();
                                                x4Var2.u.u();
                                                a4Var.b(j2);
                                                c4Var.b(null);
                                            }
                                            String strL14 = x4Var2.o().l();
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit111112 = d4Var3.k().edit();
                                            editorEdit111112.putString("gmp_app_id", strL14);
                                            editorEdit111112.apply();
                                            h3 h3VarO118 = x4Var2.o();
                                            h3VarO118.h();
                                            String str115 = h3VarO118.m;
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit111113 = d4Var3.k().edit();
                                            editorEdit111113.putString("admob_app_id", str115);
                                            editorEdit111113.apply();
                                        } else {
                                            d4Var3 = d4Var2;
                                        }
                                    } else {
                                        x4.i(s9Var2);
                                        strL = x4Var2.o().l();
                                        d4Var2.g();
                                        string2 = d4Var2.k().getString("gmp_app_id", null);
                                        h3 h3VarO119 = x4Var2.o();
                                        h3VarO119.h();
                                        str4 = h3VarO119.m;
                                        d4Var2.g();
                                        d4Var3 = d4Var2;
                                        if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                            x4.k(p3Var);
                                            p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                            d4Var3.g();
                                            d4Var3.g();
                                            if (d4Var3.k().contains("measurement_enabled")) {
                                                boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            SharedPreferences.Editor editorEdit111114 = d4Var3.k().edit();
                                            editorEdit111114.clear();
                                            editorEdit111114.apply();
                                            if (boolValueOf != null) {
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit111115 = d4Var3.k().edit();
                                                editorEdit111115.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                editorEdit111115.apply();
                                            }
                                            x4Var2.p().l();
                                            x4Var2.u.v();
                                            x4Var2.u.u();
                                            a4Var.b(j2);
                                            c4Var.b(null);
                                        }
                                        String strL15 = x4Var2.o().l();
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit111116 = d4Var3.k().edit();
                                        editorEdit111116.putString("gmp_app_id", strL15);
                                        editorEdit111116.apply();
                                        h3 h3VarO1110 = x4Var2.o();
                                        h3VarO1110.h();
                                        String str116 = h3VarO1110.m;
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit111117 = d4Var3.k().edit();
                                        editorEdit111117.putString("admob_app_id", str116);
                                        editorEdit111117.apply();
                                    }
                                    if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                        c4Var.b(null);
                                    }
                                    x4.j(z6Var);
                                    z6Var.g.set(c4Var.a());
                                    zzos.zzc();
                                    if (fVar.o(null, g3.e0)) {
                                        x4.i(s9Var2);
                                        s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                        d4Var2 = d4Var3;
                                    } else {
                                        d4Var2 = d4Var3;
                                    }
                                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        h3VarO = x4Var2.o();
                                        h3VarO.h();
                                        if (!TextUtils.isEmpty(h3VarO.m)) {
                                            zG = x4Var2.g();
                                            sharedPreferences = d4Var2.c;
                                            if (sharedPreferences == null) {
                                                zContains = false;
                                            } else {
                                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                                            }
                                            if (!zContains) {
                                                d4Var2.m(!zG);
                                            }
                                            if (zG) {
                                                x4.j(z6Var);
                                                z6Var.C();
                                            }
                                            x8 x8Var13 = x4Var2.k;
                                            x4.j(x8Var13);
                                            x8Var13.e.a();
                                            x4Var2.s().w(new AtomicReference());
                                            g8 g8VarS13 = x4Var2.s();
                                            Bundle bundleA13 = d4Var2.w.a();
                                            g8VarS13.g();
                                            g8VarS13.h();
                                            g8VarS13.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS13, g8VarS13.p(false), bundleA13));
                                        }
                                    } else {
                                        zG = x4Var2.g();
                                        sharedPreferences = d4Var2.c;
                                        if (sharedPreferences == null) {
                                            zContains = false;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains) {
                                            d4Var2.m(!zG);
                                        }
                                        if (zG) {
                                            x4.j(z6Var);
                                            z6Var.C();
                                        }
                                        x8 x8Var14 = x4Var2.k;
                                        x4.j(x8Var14);
                                        x8Var14.e.a();
                                        x4Var2.s().w(new AtomicReference());
                                        g8 g8VarS14 = x4Var2.s();
                                        Bundle bundleA14 = d4Var2.w.a();
                                        g8VarS14.g();
                                        g8VarS14.h();
                                        g8VarS14.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS14, g8VarS14.p(false), bundleA14));
                                    }
                                } else if (x4Var2.g()) {
                                    x4.i(s9Var);
                                    s9Var3 = s9Var;
                                    if (!s9Var3.N("android.permission.INTERNET")) {
                                        x4.k(p3Var);
                                        p3Var.f.a("App is missing INTERNET permission");
                                    }
                                    if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                        x4.k(p3Var);
                                        p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    context = x4Var2.a;
                                    if (!gi1.c.a(context).c()) {
                                        if (!s9.T(context)) {
                                            x4.k(p3Var);
                                            p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                        }
                                        if (!s9.U(context)) {
                                            x4.k(p3Var);
                                            p3Var.f.a("AppMeasurementService not registered/enabled");
                                        }
                                    }
                                    x4.k(p3Var);
                                    p3Var.f.a("Uploading is not possible. App measurement disabled");
                                }
                                d4Var2.m.a(true);
                                return;
                            }
                            p3 p3Var7 = x4Var.i;
                            x4.k(p3Var7);
                            p3Var7.f.a("Failed to load metadata: Metadata bundle is null");
                            numValueOf = null;
                            if (numValueOf != null) {
                                stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                                if (stringArray == null) {
                                    listAsList = Arrays.asList(stringArray);
                                } else {
                                    listAsList = null;
                                }
                                break;
                            } else {
                                listAsList = null;
                            }
                            if (listAsList != null) {
                                h3Var3.i = listAsList;
                            } else if (listAsList.isEmpty()) {
                                x4.k(p3Var3);
                                p3Var3.k.a("Safelisted event list is empty. Ignoring");
                            } else {
                                it = listAsList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        str5 = (String) it.next();
                                        s9Var4 = x4Var4.l;
                                        x4.i(s9Var4);
                                    } else {
                                        h3Var3.i = listAsList;
                                    }
                                } while (s9Var4.L("safelisted event", str5));
                            }
                            if (packageManager != null) {
                                h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                            } else {
                                h3Var3.k = 0;
                            }
                            x4Var4.e();
                            h3Var3.b = true;
                            p3Var = x4Var2.i;
                            x4.k(p3Var);
                            fVar.k();
                            n3Var = p3Var.l;
                            n3Var.b(79000L, "App measurement initialized, version");
                            x4.k(p3Var);
                            n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                            strK = h3Var.k();
                            if (TextUtils.isEmpty(x4Var2.b)) {
                                if (TextUtils.isEmpty(strK)) {
                                    zEquals = false;
                                } else {
                                    zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                                }
                                if (zEquals) {
                                    x4.k(p3Var);
                                    n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                } else {
                                    x4.k(p3Var);
                                    n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                                }
                            }
                            x4.k(p3Var);
                            p3Var.m.a("Debug-level message logging enabled");
                            i2 = x4Var2.E;
                            atomicInteger = x4Var2.F;
                            if (i2 != atomicInteger.get()) {
                                x4.k(p3Var);
                                p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                            }
                            x4Var2.x = true;
                            zzcl zzclVar6 = a6Var.g;
                            v4 v4Var7 = x4Var2.j;
                            x4.k(v4Var7);
                            v4Var7.g();
                            x4.i(d4Var);
                            u5VarL = d4Var.l();
                            x4 x4Var10 = fVar.a;
                            boolN = fVar.n("google_analytics_default_allow_ad_storage");
                            boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                            j2 = x4Var2.G;
                            z6Var = x4Var2.p;
                            if (boolN == null) {
                                d4Var2 = d4Var;
                                if (d4Var2.o(-10)) {
                                    u5Var = new u5(boolN, boolN2, -10);
                                } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            } else {
                                d4Var2 = d4Var;
                                if (d4Var2.o(-10)) {
                                    u5Var = new u5(boolN, boolN2, -10);
                                } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            }
                            if (u5Var != null) {
                                x4.j(z6Var);
                                z6Var.s(u5Var, j2);
                                u5VarL = u5Var;
                            }
                            x4.j(z6Var);
                            z6Var.u(u5VarL);
                            a4Var = d4Var2.e;
                            if (a4Var.a() == j) {
                                x4.k(p3Var);
                                p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                a4Var.b(j2);
                            }
                            x4.j(z6Var);
                            y9Var = z6Var.l;
                            if (y9Var.b()) {
                                d4 d4Var12 = y9Var.a.h;
                                x4.i(d4Var12);
                                d4Var12.u.b(null);
                            }
                            if (!x4Var2.h()) {
                                s9Var2 = s9Var;
                                zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                c4Var = d4Var2.f;
                                if (zIsEmpty) {
                                    h3VarO2 = x4Var2.o();
                                    h3VarO2.h();
                                    if (TextUtils.isEmpty(h3VarO2.m)) {
                                        x4.i(s9Var2);
                                        strL = x4Var2.o().l();
                                        d4Var2.g();
                                        string2 = d4Var2.k().getString("gmp_app_id", null);
                                        h3 h3VarO1111 = x4Var2.o();
                                        h3VarO1111.h();
                                        str4 = h3VarO1111.m;
                                        d4Var2.g();
                                        d4Var3 = d4Var2;
                                        if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                            x4.k(p3Var);
                                            p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                            d4Var3.g();
                                            d4Var3.g();
                                            if (d4Var3.k().contains("measurement_enabled")) {
                                                boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            SharedPreferences.Editor editorEdit111118 = d4Var3.k().edit();
                                            editorEdit111118.clear();
                                            editorEdit111118.apply();
                                            if (boolValueOf != null) {
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit111119 = d4Var3.k().edit();
                                                editorEdit111119.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                editorEdit111119.apply();
                                            }
                                            x4Var2.p().l();
                                            x4Var2.u.v();
                                            x4Var2.u.u();
                                            a4Var.b(j2);
                                            c4Var.b(null);
                                        }
                                        String strL16 = x4Var2.o().l();
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit1111110 = d4Var3.k().edit();
                                        editorEdit1111110.putString("gmp_app_id", strL16);
                                        editorEdit1111110.apply();
                                        h3 h3VarO1112 = x4Var2.o();
                                        h3VarO1112.h();
                                        String str117 = h3VarO1112.m;
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit1111111 = d4Var3.k().edit();
                                        editorEdit1111111.putString("admob_app_id", str117);
                                        editorEdit1111111.apply();
                                    } else {
                                        d4Var3 = d4Var2;
                                    }
                                } else {
                                    x4.i(s9Var2);
                                    strL = x4Var2.o().l();
                                    d4Var2.g();
                                    string2 = d4Var2.k().getString("gmp_app_id", null);
                                    h3 h3VarO1113 = x4Var2.o();
                                    h3VarO1113.h();
                                    str4 = h3VarO1113.m;
                                    d4Var2.g();
                                    d4Var3 = d4Var2;
                                    if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                        x4.k(p3Var);
                                        p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                        d4Var3.g();
                                        d4Var3.g();
                                        if (d4Var3.k().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit1111112 = d4Var3.k().edit();
                                        editorEdit1111112.clear();
                                        editorEdit1111112.apply();
                                        if (boolValueOf != null) {
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit1111113 = d4Var3.k().edit();
                                            editorEdit1111113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit1111113.apply();
                                        }
                                        x4Var2.p().l();
                                        x4Var2.u.v();
                                        x4Var2.u.u();
                                        a4Var.b(j2);
                                        c4Var.b(null);
                                    }
                                    String strL17 = x4Var2.o().l();
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit1111114 = d4Var3.k().edit();
                                    editorEdit1111114.putString("gmp_app_id", strL17);
                                    editorEdit1111114.apply();
                                    h3 h3VarO1114 = x4Var2.o();
                                    h3VarO1114.h();
                                    String str118 = h3VarO1114.m;
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit1111115 = d4Var3.k().edit();
                                    editorEdit1111115.putString("admob_app_id", str118);
                                    editorEdit1111115.apply();
                                }
                                if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                    c4Var.b(null);
                                }
                                x4.j(z6Var);
                                z6Var.g.set(c4Var.a());
                                zzos.zzc();
                                if (fVar.o(null, g3.e0)) {
                                    x4.i(s9Var2);
                                    s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                    d4Var2 = d4Var3;
                                } else {
                                    d4Var2 = d4Var3;
                                }
                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    h3VarO = x4Var2.o();
                                    h3VarO.h();
                                    if (!TextUtils.isEmpty(h3VarO.m)) {
                                        zG = x4Var2.g();
                                        sharedPreferences = d4Var2.c;
                                        if (sharedPreferences == null) {
                                            zContains = false;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains) {
                                            d4Var2.m(!zG);
                                        }
                                        if (zG) {
                                            x4.j(z6Var);
                                            z6Var.C();
                                        }
                                        x8 x8Var15 = x4Var2.k;
                                        x4.j(x8Var15);
                                        x8Var15.e.a();
                                        x4Var2.s().w(new AtomicReference());
                                        g8 g8VarS15 = x4Var2.s();
                                        Bundle bundleA15 = d4Var2.w.a();
                                        g8VarS15.g();
                                        g8VarS15.h();
                                        g8VarS15.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS15, g8VarS15.p(false), bundleA15));
                                    }
                                } else {
                                    zG = x4Var2.g();
                                    sharedPreferences = d4Var2.c;
                                    if (sharedPreferences == null) {
                                        zContains = false;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        d4Var2.m(!zG);
                                    }
                                    if (zG) {
                                        x4.j(z6Var);
                                        z6Var.C();
                                    }
                                    x8 x8Var16 = x4Var2.k;
                                    x4.j(x8Var16);
                                    x8Var16.e.a();
                                    x4Var2.s().w(new AtomicReference());
                                    g8 g8VarS16 = x4Var2.s();
                                    Bundle bundleA16 = d4Var2.w.a();
                                    g8VarS16.g();
                                    g8VarS16.h();
                                    g8VarS16.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS16, g8VarS16.p(false), bundleA16));
                                }
                            } else if (x4Var2.g()) {
                                x4.i(s9Var);
                                s9Var3 = s9Var;
                                if (!s9Var3.N("android.permission.INTERNET")) {
                                    x4.k(p3Var);
                                    p3Var.f.a("App is missing INTERNET permission");
                                }
                                if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                    x4.k(p3Var);
                                    p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                context = x4Var2.a;
                                if (!gi1.c.a(context).c()) {
                                    if (!s9.T(context)) {
                                        x4.k(p3Var);
                                        p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                    }
                                    if (!s9.U(context)) {
                                        x4.k(p3Var);
                                        p3Var.f.a("AppMeasurementService not registered/enabled");
                                    }
                                }
                                x4.k(p3Var);
                                p3Var.f.a("Uploading is not possible. App measurement disabled");
                            }
                            d4Var2.m.a(true);
                            return;
                        }
                        j = 0;
                        iL = x4Var4.l();
                        switch (iL) {
                            case 0:
                                x4.k(p3Var3);
                                p3Var3.n.a("App measurement collection enabled");
                                break;
                            case 1:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement deactivated via the manifest");
                                break;
                            case 2:
                                x4.k(p3Var3);
                                p3Var3.n.a("App measurement deactivated via the init parameters");
                                break;
                            case 3:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                                break;
                            case 4:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement disabled via the manifest");
                                break;
                            case 5:
                                x4.k(p3Var3);
                                p3Var3.n.a("App measurement disabled via the init parameters");
                                break;
                            case 6:
                                x4.k(p3Var3);
                                p3Var3.k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                                break;
                            case 7:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement disabled via the global data collection setting");
                                break;
                            default:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement disabled due to denied storage consent");
                                break;
                        }
                        h3Var3.l = "";
                        h3Var3.m = "";
                        if (z) {
                            h3Var3.m = str3;
                        }
                        strB = t0.b(context3, strA);
                        if (TextUtils.isEmpty(strB)) {
                            str8 = strB;
                        }
                        h3Var3.l = str8;
                        if (!TextUtils.isEmpty(strB)) {
                            resources = context3.getResources();
                            if (!TextUtils.isEmpty(strA)) {
                                strA = r4.a(context3);
                            }
                            identifier = resources.getIdentifier("admob_app_id", "string", strA);
                            if (identifier != 0) {
                                string3 = resources.getString(identifier);
                            } else {
                                string3 = null;
                            }
                            h3Var3.m = string3;
                            break;
                        }
                        if (iL == 0) {
                            x4.k(p3Var3);
                            n3 n3Var5 = p3Var3.n;
                            String str119 = h3Var3.c;
                            if (TextUtils.isEmpty(h3Var3.l)) {
                                str6 = h3Var3.m;
                            } else {
                                str6 = h3Var3.l;
                            }
                            n3Var5.c(str119, str6, "App measurement enabled for app package, google app id");
                            break;
                        }
                        h3Var3.i = null;
                        f fVar5 = x4Var4.g;
                        fVar5.getClass();
                        com.google.android.gms.common.internal.g.e("analytics.safelisted_events");
                        bundleM = fVar5.m();
                        x4Var = fVar5.a;
                        if (bundleM == null) {
                            if (!bundleM.containsKey("analytics.safelisted_events")) {
                                numValueOf = Integer.valueOf(bundleM.getInt("analytics.safelisted_events"));
                            }
                            if (numValueOf != null) {
                                stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                                if (stringArray == null) {
                                    listAsList = Arrays.asList(stringArray);
                                } else {
                                    listAsList = null;
                                }
                                break;
                            } else {
                                listAsList = null;
                            }
                            if (listAsList != null) {
                                h3Var3.i = listAsList;
                            } else if (listAsList.isEmpty()) {
                                x4.k(p3Var3);
                                p3Var3.k.a("Safelisted event list is empty. Ignoring");
                            } else {
                                it = listAsList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        str5 = (String) it.next();
                                        s9Var4 = x4Var4.l;
                                        x4.i(s9Var4);
                                    } else {
                                        h3Var3.i = listAsList;
                                    }
                                } while (s9Var4.L("safelisted event", str5));
                            }
                            if (packageManager != null) {
                                h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                            } else {
                                h3Var3.k = 0;
                            }
                            x4Var4.e();
                            h3Var3.b = true;
                            p3Var = x4Var2.i;
                            x4.k(p3Var);
                            fVar.k();
                            n3Var = p3Var.l;
                            n3Var.b(79000L, "App measurement initialized, version");
                            x4.k(p3Var);
                            n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                            strK = h3Var.k();
                            if (TextUtils.isEmpty(x4Var2.b)) {
                                if (TextUtils.isEmpty(strK)) {
                                    zEquals = false;
                                } else {
                                    zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                                }
                                if (zEquals) {
                                    x4.k(p3Var);
                                    n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                } else {
                                    x4.k(p3Var);
                                    n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                                }
                            }
                            x4.k(p3Var);
                            p3Var.m.a("Debug-level message logging enabled");
                            i2 = x4Var2.E;
                            atomicInteger = x4Var2.F;
                            if (i2 != atomicInteger.get()) {
                                x4.k(p3Var);
                                p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                            }
                            x4Var2.x = true;
                            zzcl zzclVar7 = a6Var.g;
                            v4 v4Var8 = x4Var2.j;
                            x4.k(v4Var8);
                            v4Var8.g();
                            x4.i(d4Var);
                            u5VarL = d4Var.l();
                            x4 x4Var11 = fVar.a;
                            boolN = fVar.n("google_analytics_default_allow_ad_storage");
                            boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                            j2 = x4Var2.G;
                            z6Var = x4Var2.p;
                            if (boolN == null) {
                                d4Var2 = d4Var;
                                if (d4Var2.o(-10)) {
                                    u5Var = new u5(boolN, boolN2, -10);
                                } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            } else {
                                d4Var2 = d4Var;
                                if (d4Var2.o(-10)) {
                                    u5Var = new u5(boolN, boolN2, -10);
                                } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            }
                            if (u5Var != null) {
                                x4.j(z6Var);
                                z6Var.s(u5Var, j2);
                                u5VarL = u5Var;
                            }
                            x4.j(z6Var);
                            z6Var.u(u5VarL);
                            a4Var = d4Var2.e;
                            if (a4Var.a() == j) {
                                x4.k(p3Var);
                                p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                a4Var.b(j2);
                            }
                            x4.j(z6Var);
                            y9Var = z6Var.l;
                            if (y9Var.b()) {
                                d4 d4Var13 = y9Var.a.h;
                                x4.i(d4Var13);
                                d4Var13.u.b(null);
                            }
                            if (!x4Var2.h()) {
                                s9Var2 = s9Var;
                                zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                c4Var = d4Var2.f;
                                if (zIsEmpty) {
                                    h3VarO2 = x4Var2.o();
                                    h3VarO2.h();
                                    if (TextUtils.isEmpty(h3VarO2.m)) {
                                        x4.i(s9Var2);
                                        strL = x4Var2.o().l();
                                        d4Var2.g();
                                        string2 = d4Var2.k().getString("gmp_app_id", null);
                                        h3 h3VarO1115 = x4Var2.o();
                                        h3VarO1115.h();
                                        str4 = h3VarO1115.m;
                                        d4Var2.g();
                                        d4Var3 = d4Var2;
                                        if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                            x4.k(p3Var);
                                            p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                            d4Var3.g();
                                            d4Var3.g();
                                            if (d4Var3.k().contains("measurement_enabled")) {
                                                boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            SharedPreferences.Editor editorEdit1111116 = d4Var3.k().edit();
                                            editorEdit1111116.clear();
                                            editorEdit1111116.apply();
                                            if (boolValueOf != null) {
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit1111117 = d4Var3.k().edit();
                                                editorEdit1111117.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                editorEdit1111117.apply();
                                            }
                                            x4Var2.p().l();
                                            x4Var2.u.v();
                                            x4Var2.u.u();
                                            a4Var.b(j2);
                                            c4Var.b(null);
                                        }
                                        String strL18 = x4Var2.o().l();
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit1111118 = d4Var3.k().edit();
                                        editorEdit1111118.putString("gmp_app_id", strL18);
                                        editorEdit1111118.apply();
                                        h3 h3VarO1116 = x4Var2.o();
                                        h3VarO1116.h();
                                        String str1110 = h3VarO1116.m;
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit1111119 = d4Var3.k().edit();
                                        editorEdit1111119.putString("admob_app_id", str1110);
                                        editorEdit1111119.apply();
                                    } else {
                                        d4Var3 = d4Var2;
                                    }
                                } else {
                                    x4.i(s9Var2);
                                    strL = x4Var2.o().l();
                                    d4Var2.g();
                                    string2 = d4Var2.k().getString("gmp_app_id", null);
                                    h3 h3VarO1117 = x4Var2.o();
                                    h3VarO1117.h();
                                    str4 = h3VarO1117.m;
                                    d4Var2.g();
                                    d4Var3 = d4Var2;
                                    if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                        x4.k(p3Var);
                                        p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                        d4Var3.g();
                                        d4Var3.g();
                                        if (d4Var3.k().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit11111110 = d4Var3.k().edit();
                                        editorEdit11111110.clear();
                                        editorEdit11111110.apply();
                                        if (boolValueOf != null) {
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit11111111 = d4Var3.k().edit();
                                            editorEdit11111111.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit11111111.apply();
                                        }
                                        x4Var2.p().l();
                                        x4Var2.u.v();
                                        x4Var2.u.u();
                                        a4Var.b(j2);
                                        c4Var.b(null);
                                    }
                                    String strL19 = x4Var2.o().l();
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit11111112 = d4Var3.k().edit();
                                    editorEdit11111112.putString("gmp_app_id", strL19);
                                    editorEdit11111112.apply();
                                    h3 h3VarO1118 = x4Var2.o();
                                    h3VarO1118.h();
                                    String str1111 = h3VarO1118.m;
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit11111113 = d4Var3.k().edit();
                                    editorEdit11111113.putString("admob_app_id", str1111);
                                    editorEdit11111113.apply();
                                }
                                if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                    c4Var.b(null);
                                }
                                x4.j(z6Var);
                                z6Var.g.set(c4Var.a());
                                zzos.zzc();
                                if (fVar.o(null, g3.e0)) {
                                    x4.i(s9Var2);
                                    s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                    d4Var2 = d4Var3;
                                } else {
                                    d4Var2 = d4Var3;
                                }
                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    h3VarO = x4Var2.o();
                                    h3VarO.h();
                                    if (!TextUtils.isEmpty(h3VarO.m)) {
                                        zG = x4Var2.g();
                                        sharedPreferences = d4Var2.c;
                                        if (sharedPreferences == null) {
                                            zContains = false;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains) {
                                            d4Var2.m(!zG);
                                        }
                                        if (zG) {
                                            x4.j(z6Var);
                                            z6Var.C();
                                        }
                                        x8 x8Var17 = x4Var2.k;
                                        x4.j(x8Var17);
                                        x8Var17.e.a();
                                        x4Var2.s().w(new AtomicReference());
                                        g8 g8VarS17 = x4Var2.s();
                                        Bundle bundleA17 = d4Var2.w.a();
                                        g8VarS17.g();
                                        g8VarS17.h();
                                        g8VarS17.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS17, g8VarS17.p(false), bundleA17));
                                    }
                                } else {
                                    zG = x4Var2.g();
                                    sharedPreferences = d4Var2.c;
                                    if (sharedPreferences == null) {
                                        zContains = false;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        d4Var2.m(!zG);
                                    }
                                    if (zG) {
                                        x4.j(z6Var);
                                        z6Var.C();
                                    }
                                    x8 x8Var18 = x4Var2.k;
                                    x4.j(x8Var18);
                                    x8Var18.e.a();
                                    x4Var2.s().w(new AtomicReference());
                                    g8 g8VarS18 = x4Var2.s();
                                    Bundle bundleA18 = d4Var2.w.a();
                                    g8VarS18.g();
                                    g8VarS18.h();
                                    g8VarS18.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS18, g8VarS18.p(false), bundleA18));
                                }
                            } else if (x4Var2.g()) {
                                x4.i(s9Var);
                                s9Var3 = s9Var;
                                if (!s9Var3.N("android.permission.INTERNET")) {
                                    x4.k(p3Var);
                                    p3Var.f.a("App is missing INTERNET permission");
                                }
                                if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                    x4.k(p3Var);
                                    p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                context = x4Var2.a;
                                if (!gi1.c.a(context).c()) {
                                    if (!s9.T(context)) {
                                        x4.k(p3Var);
                                        p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                    }
                                    if (!s9.U(context)) {
                                        x4.k(p3Var);
                                        p3Var.f.a("AppMeasurementService not registered/enabled");
                                    }
                                }
                                x4.k(p3Var);
                                p3Var.f.a("Uploading is not possible. App measurement disabled");
                            }
                            d4Var2.m.a(true);
                            return;
                        }
                        p3 p3Var8 = x4Var.i;
                        x4.k(p3Var8);
                        p3Var8.f.a("Failed to load metadata: Metadata bundle is null");
                        numValueOf = null;
                        if (numValueOf != null) {
                            stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                            if (stringArray == null) {
                                listAsList = Arrays.asList(stringArray);
                            } else {
                                listAsList = null;
                            }
                            break;
                        } else {
                            listAsList = null;
                        }
                        if (listAsList != null) {
                            h3Var3.i = listAsList;
                        } else if (listAsList.isEmpty()) {
                            x4.k(p3Var3);
                            p3Var3.k.a("Safelisted event list is empty. Ignoring");
                        } else {
                            it = listAsList.iterator();
                            do {
                                if (it.hasNext()) {
                                    str5 = (String) it.next();
                                    s9Var4 = x4Var4.l;
                                    x4.i(s9Var4);
                                } else {
                                    h3Var3.i = listAsList;
                                }
                            } while (s9Var4.L("safelisted event", str5));
                        }
                        if (packageManager != null) {
                            h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                        } else {
                            h3Var3.k = 0;
                        }
                        x4Var4.e();
                        h3Var3.b = true;
                        p3Var = x4Var2.i;
                        x4.k(p3Var);
                        fVar.k();
                        n3Var = p3Var.l;
                        n3Var.b(79000L, "App measurement initialized, version");
                        x4.k(p3Var);
                        n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                        strK = h3Var.k();
                        if (TextUtils.isEmpty(x4Var2.b)) {
                            if (TextUtils.isEmpty(strK)) {
                                zEquals = false;
                            } else {
                                zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                            }
                            if (zEquals) {
                                x4.k(p3Var);
                                n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                            } else {
                                x4.k(p3Var);
                                n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                            }
                        }
                        x4.k(p3Var);
                        p3Var.m.a("Debug-level message logging enabled");
                        i2 = x4Var2.E;
                        atomicInteger = x4Var2.F;
                        if (i2 != atomicInteger.get()) {
                            x4.k(p3Var);
                            p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                        }
                        x4Var2.x = true;
                        zzcl zzclVar8 = a6Var.g;
                        v4 v4Var9 = x4Var2.j;
                        x4.k(v4Var9);
                        v4Var9.g();
                        x4.i(d4Var);
                        u5VarL = d4Var.l();
                        x4 x4Var12 = fVar.a;
                        boolN = fVar.n("google_analytics_default_allow_ad_storage");
                        boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                        j2 = x4Var2.G;
                        z6Var = x4Var2.p;
                        if (boolN == null) {
                            d4Var2 = d4Var;
                            if (d4Var2.o(-10)) {
                                u5Var = new u5(boolN, boolN2, -10);
                            } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                u5Var = null;
                            } else {
                                u5Var = null;
                            }
                        } else {
                            d4Var2 = d4Var;
                            if (d4Var2.o(-10)) {
                                u5Var = new u5(boolN, boolN2, -10);
                            } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                u5Var = null;
                            } else {
                                u5Var = null;
                            }
                        }
                        if (u5Var != null) {
                            x4.j(z6Var);
                            z6Var.s(u5Var, j2);
                            u5VarL = u5Var;
                        }
                        x4.j(z6Var);
                        z6Var.u(u5VarL);
                        a4Var = d4Var2.e;
                        if (a4Var.a() == j) {
                            x4.k(p3Var);
                            p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                            a4Var.b(j2);
                        }
                        x4.j(z6Var);
                        y9Var = z6Var.l;
                        if (y9Var.b()) {
                            d4 d4Var14 = y9Var.a.h;
                            x4.i(d4Var14);
                            d4Var14.u.b(null);
                        }
                        if (!x4Var2.h()) {
                            s9Var2 = s9Var;
                            zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                            c4Var = d4Var2.f;
                            if (zIsEmpty) {
                                h3VarO2 = x4Var2.o();
                                h3VarO2.h();
                                if (TextUtils.isEmpty(h3VarO2.m)) {
                                    x4.i(s9Var2);
                                    strL = x4Var2.o().l();
                                    d4Var2.g();
                                    string2 = d4Var2.k().getString("gmp_app_id", null);
                                    h3 h3VarO1119 = x4Var2.o();
                                    h3VarO1119.h();
                                    str4 = h3VarO1119.m;
                                    d4Var2.g();
                                    d4Var3 = d4Var2;
                                    if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                        x4.k(p3Var);
                                        p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                        d4Var3.g();
                                        d4Var3.g();
                                        if (d4Var3.k().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit11111114 = d4Var3.k().edit();
                                        editorEdit11111114.clear();
                                        editorEdit11111114.apply();
                                        if (boolValueOf != null) {
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit11111115 = d4Var3.k().edit();
                                            editorEdit11111115.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit11111115.apply();
                                        }
                                        x4Var2.p().l();
                                        x4Var2.u.v();
                                        x4Var2.u.u();
                                        a4Var.b(j2);
                                        c4Var.b(null);
                                    }
                                    String strL110 = x4Var2.o().l();
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit11111116 = d4Var3.k().edit();
                                    editorEdit11111116.putString("gmp_app_id", strL110);
                                    editorEdit11111116.apply();
                                    h3 h3VarO11110 = x4Var2.o();
                                    h3VarO11110.h();
                                    String str1112 = h3VarO11110.m;
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit11111117 = d4Var3.k().edit();
                                    editorEdit11111117.putString("admob_app_id", str1112);
                                    editorEdit11111117.apply();
                                } else {
                                    d4Var3 = d4Var2;
                                }
                            } else {
                                x4.i(s9Var2);
                                strL = x4Var2.o().l();
                                d4Var2.g();
                                string2 = d4Var2.k().getString("gmp_app_id", null);
                                h3 h3VarO11111 = x4Var2.o();
                                h3VarO11111.h();
                                str4 = h3VarO11111.m;
                                d4Var2.g();
                                d4Var3 = d4Var2;
                                if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                    x4.k(p3Var);
                                    p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                    d4Var3.g();
                                    d4Var3.g();
                                    if (d4Var3.k().contains("measurement_enabled")) {
                                        boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    SharedPreferences.Editor editorEdit11111118 = d4Var3.k().edit();
                                    editorEdit11111118.clear();
                                    editorEdit11111118.apply();
                                    if (boolValueOf != null) {
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit11111119 = d4Var3.k().edit();
                                        editorEdit11111119.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                        editorEdit11111119.apply();
                                    }
                                    x4Var2.p().l();
                                    x4Var2.u.v();
                                    x4Var2.u.u();
                                    a4Var.b(j2);
                                    c4Var.b(null);
                                }
                                String strL111 = x4Var2.o().l();
                                d4Var3.g();
                                SharedPreferences.Editor editorEdit111111110 = d4Var3.k().edit();
                                editorEdit111111110.putString("gmp_app_id", strL111);
                                editorEdit111111110.apply();
                                h3 h3VarO11112 = x4Var2.o();
                                h3VarO11112.h();
                                String str1113 = h3VarO11112.m;
                                d4Var3.g();
                                SharedPreferences.Editor editorEdit111111111 = d4Var3.k().edit();
                                editorEdit111111111.putString("admob_app_id", str1113);
                                editorEdit111111111.apply();
                            }
                            if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                c4Var.b(null);
                            }
                            x4.j(z6Var);
                            z6Var.g.set(c4Var.a());
                            zzos.zzc();
                            if (fVar.o(null, g3.e0)) {
                                x4.i(s9Var2);
                                s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                d4Var2 = d4Var3;
                            } else {
                                d4Var2 = d4Var3;
                            }
                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                h3VarO = x4Var2.o();
                                h3VarO.h();
                                if (!TextUtils.isEmpty(h3VarO.m)) {
                                    zG = x4Var2.g();
                                    sharedPreferences = d4Var2.c;
                                    if (sharedPreferences == null) {
                                        zContains = false;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        d4Var2.m(!zG);
                                    }
                                    if (zG) {
                                        x4.j(z6Var);
                                        z6Var.C();
                                    }
                                    x8 x8Var19 = x4Var2.k;
                                    x4.j(x8Var19);
                                    x8Var19.e.a();
                                    x4Var2.s().w(new AtomicReference());
                                    g8 g8VarS19 = x4Var2.s();
                                    Bundle bundleA19 = d4Var2.w.a();
                                    g8VarS19.g();
                                    g8VarS19.h();
                                    g8VarS19.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS19, g8VarS19.p(false), bundleA19));
                                }
                            } else {
                                zG = x4Var2.g();
                                sharedPreferences = d4Var2.c;
                                if (sharedPreferences == null) {
                                    zContains = false;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    d4Var2.m(!zG);
                                }
                                if (zG) {
                                    x4.j(z6Var);
                                    z6Var.C();
                                }
                                x8 x8Var110 = x4Var2.k;
                                x4.j(x8Var110);
                                x8Var110.e.a();
                                x4Var2.s().w(new AtomicReference());
                                g8 g8VarS110 = x4Var2.s();
                                Bundle bundleA110 = d4Var2.w.a();
                                g8VarS110.g();
                                g8VarS110.h();
                                g8VarS110.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS110, g8VarS110.p(false), bundleA110));
                            }
                        } else if (x4Var2.g()) {
                            x4.i(s9Var);
                            s9Var3 = s9Var;
                            if (!s9Var3.N("android.permission.INTERNET")) {
                                x4.k(p3Var);
                                p3Var.f.a("App is missing INTERNET permission");
                            }
                            if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                x4.k(p3Var);
                                p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                            }
                            context = x4Var2.a;
                            if (!gi1.c.a(context).c()) {
                                if (!s9.T(context)) {
                                    x4.k(p3Var);
                                    p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                }
                                if (!s9.U(context)) {
                                    x4.k(p3Var);
                                    p3Var.f.a("AppMeasurementService not registered/enabled");
                                }
                            }
                            x4.k(p3Var);
                            p3Var.f.a("Uploading is not possible. App measurement disabled");
                        }
                        d4Var2.m.a(true);
                        return;
                    }
                    x4.k(p3Var3);
                    h3Var = h3Var2;
                    s9Var = s9Var5;
                    d4Var = d4Var4;
                    p3Var3.f.b(p3.n(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
                    if (!TextUtils.isEmpty(str3)) {
                        j = 0;
                        if ("am".equals(x4Var4.c)) {
                        }
                        iL = x4Var4.l();
                        switch (iL) {
                            case 0:
                                x4.k(p3Var3);
                                p3Var3.n.a("App measurement collection enabled");
                                break;
                            case 1:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement deactivated via the manifest");
                                break;
                            case 2:
                                x4.k(p3Var3);
                                p3Var3.n.a("App measurement deactivated via the init parameters");
                                break;
                            case 3:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                                break;
                            case 4:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement disabled via the manifest");
                                break;
                            case 5:
                                x4.k(p3Var3);
                                p3Var3.n.a("App measurement disabled via the init parameters");
                                break;
                            case 6:
                                x4.k(p3Var3);
                                p3Var3.k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                                break;
                            case 7:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement disabled via the global data collection setting");
                                break;
                            default:
                                x4.k(p3Var3);
                                p3Var3.l.a("App measurement disabled due to denied storage consent");
                                break;
                        }
                        h3Var3.l = "";
                        h3Var3.m = "";
                        if (z) {
                            h3Var3.m = str3;
                        }
                        strB = t0.b(context3, strA);
                        if (TextUtils.isEmpty(strB)) {
                            str8 = strB;
                        }
                        h3Var3.l = str8;
                        if (!TextUtils.isEmpty(strB)) {
                            resources = context3.getResources();
                            if (!TextUtils.isEmpty(strA)) {
                                strA = r4.a(context3);
                            }
                            identifier = resources.getIdentifier("admob_app_id", "string", strA);
                            if (identifier != 0) {
                                string3 = resources.getString(identifier);
                            } else {
                                string3 = null;
                            }
                            h3Var3.m = string3;
                            break;
                        }
                        if (iL == 0) {
                            x4.k(p3Var3);
                            n3 n3Var6 = p3Var3.n;
                            String str1114 = h3Var3.c;
                            if (TextUtils.isEmpty(h3Var3.l)) {
                                str6 = h3Var3.m;
                            } else {
                                str6 = h3Var3.l;
                            }
                            n3Var6.c(str1114, str6, "App measurement enabled for app package, google app id");
                            break;
                        }
                        h3Var3.i = null;
                        f fVar6 = x4Var4.g;
                        fVar6.getClass();
                        com.google.android.gms.common.internal.g.e("analytics.safelisted_events");
                        bundleM = fVar6.m();
                        x4Var = fVar6.a;
                        if (bundleM == null) {
                            if (!bundleM.containsKey("analytics.safelisted_events")) {
                                numValueOf = Integer.valueOf(bundleM.getInt("analytics.safelisted_events"));
                            }
                            if (numValueOf != null) {
                                stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                                if (stringArray == null) {
                                    listAsList = Arrays.asList(stringArray);
                                } else {
                                    listAsList = null;
                                }
                                break;
                            } else {
                                listAsList = null;
                            }
                            if (listAsList != null) {
                                h3Var3.i = listAsList;
                            } else if (listAsList.isEmpty()) {
                                x4.k(p3Var3);
                                p3Var3.k.a("Safelisted event list is empty. Ignoring");
                            } else {
                                it = listAsList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        str5 = (String) it.next();
                                        s9Var4 = x4Var4.l;
                                        x4.i(s9Var4);
                                    } else {
                                        h3Var3.i = listAsList;
                                    }
                                } while (s9Var4.L("safelisted event", str5));
                            }
                            if (packageManager != null) {
                                h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                            } else {
                                h3Var3.k = 0;
                            }
                            x4Var4.e();
                            h3Var3.b = true;
                            p3Var = x4Var2.i;
                            x4.k(p3Var);
                            fVar.k();
                            n3Var = p3Var.l;
                            n3Var.b(79000L, "App measurement initialized, version");
                            x4.k(p3Var);
                            n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                            strK = h3Var.k();
                            if (TextUtils.isEmpty(x4Var2.b)) {
                                if (TextUtils.isEmpty(strK)) {
                                    zEquals = false;
                                } else {
                                    zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                                }
                                if (zEquals) {
                                    x4.k(p3Var);
                                    n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                                } else {
                                    x4.k(p3Var);
                                    n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                                }
                            }
                            x4.k(p3Var);
                            p3Var.m.a("Debug-level message logging enabled");
                            i2 = x4Var2.E;
                            atomicInteger = x4Var2.F;
                            if (i2 != atomicInteger.get()) {
                                x4.k(p3Var);
                                p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                            }
                            x4Var2.x = true;
                            zzcl zzclVar9 = a6Var.g;
                            v4 v4Var10 = x4Var2.j;
                            x4.k(v4Var10);
                            v4Var10.g();
                            x4.i(d4Var);
                            u5VarL = d4Var.l();
                            x4 x4Var13 = fVar.a;
                            boolN = fVar.n("google_analytics_default_allow_ad_storage");
                            boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                            j2 = x4Var2.G;
                            z6Var = x4Var2.p;
                            if (boolN == null) {
                                d4Var2 = d4Var;
                                if (d4Var2.o(-10)) {
                                    u5Var = new u5(boolN, boolN2, -10);
                                } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            } else {
                                d4Var2 = d4Var;
                                if (d4Var2.o(-10)) {
                                    u5Var = new u5(boolN, boolN2, -10);
                                } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                                        u5Var = null;
                                    } else {
                                        u5Var = null;
                                    }
                                } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            }
                            if (u5Var != null) {
                                x4.j(z6Var);
                                z6Var.s(u5Var, j2);
                                u5VarL = u5Var;
                            }
                            x4.j(z6Var);
                            z6Var.u(u5VarL);
                            a4Var = d4Var2.e;
                            if (a4Var.a() == j) {
                                x4.k(p3Var);
                                p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                                a4Var.b(j2);
                            }
                            x4.j(z6Var);
                            y9Var = z6Var.l;
                            if (y9Var.b()) {
                                d4 d4Var15 = y9Var.a.h;
                                x4.i(d4Var15);
                                d4Var15.u.b(null);
                            }
                            if (!x4Var2.h()) {
                                s9Var2 = s9Var;
                                zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                                c4Var = d4Var2.f;
                                if (zIsEmpty) {
                                    h3VarO2 = x4Var2.o();
                                    h3VarO2.h();
                                    if (TextUtils.isEmpty(h3VarO2.m)) {
                                        x4.i(s9Var2);
                                        strL = x4Var2.o().l();
                                        d4Var2.g();
                                        string2 = d4Var2.k().getString("gmp_app_id", null);
                                        h3 h3VarO11113 = x4Var2.o();
                                        h3VarO11113.h();
                                        str4 = h3VarO11113.m;
                                        d4Var2.g();
                                        d4Var3 = d4Var2;
                                        if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                            x4.k(p3Var);
                                            p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                            d4Var3.g();
                                            d4Var3.g();
                                            if (d4Var3.k().contains("measurement_enabled")) {
                                                boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            SharedPreferences.Editor editorEdit111111112 = d4Var3.k().edit();
                                            editorEdit111111112.clear();
                                            editorEdit111111112.apply();
                                            if (boolValueOf != null) {
                                                d4Var3.g();
                                                SharedPreferences.Editor editorEdit111111113 = d4Var3.k().edit();
                                                editorEdit111111113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                editorEdit111111113.apply();
                                            }
                                            x4Var2.p().l();
                                            x4Var2.u.v();
                                            x4Var2.u.u();
                                            a4Var.b(j2);
                                            c4Var.b(null);
                                        }
                                        String strL112 = x4Var2.o().l();
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit111111114 = d4Var3.k().edit();
                                        editorEdit111111114.putString("gmp_app_id", strL112);
                                        editorEdit111111114.apply();
                                        h3 h3VarO11114 = x4Var2.o();
                                        h3VarO11114.h();
                                        String str1115 = h3VarO11114.m;
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit111111115 = d4Var3.k().edit();
                                        editorEdit111111115.putString("admob_app_id", str1115);
                                        editorEdit111111115.apply();
                                    } else {
                                        d4Var3 = d4Var2;
                                    }
                                } else {
                                    x4.i(s9Var2);
                                    strL = x4Var2.o().l();
                                    d4Var2.g();
                                    string2 = d4Var2.k().getString("gmp_app_id", null);
                                    h3 h3VarO11115 = x4Var2.o();
                                    h3VarO11115.h();
                                    str4 = h3VarO11115.m;
                                    d4Var2.g();
                                    d4Var3 = d4Var2;
                                    if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                        x4.k(p3Var);
                                        p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                        d4Var3.g();
                                        d4Var3.g();
                                        if (d4Var3.k().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit111111116 = d4Var3.k().edit();
                                        editorEdit111111116.clear();
                                        editorEdit111111116.apply();
                                        if (boolValueOf != null) {
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit111111117 = d4Var3.k().edit();
                                            editorEdit111111117.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit111111117.apply();
                                        }
                                        x4Var2.p().l();
                                        x4Var2.u.v();
                                        x4Var2.u.u();
                                        a4Var.b(j2);
                                        c4Var.b(null);
                                    }
                                    String strL113 = x4Var2.o().l();
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit111111118 = d4Var3.k().edit();
                                    editorEdit111111118.putString("gmp_app_id", strL113);
                                    editorEdit111111118.apply();
                                    h3 h3VarO11116 = x4Var2.o();
                                    h3VarO11116.h();
                                    String str1116 = h3VarO11116.m;
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit111111119 = d4Var3.k().edit();
                                    editorEdit111111119.putString("admob_app_id", str1116);
                                    editorEdit111111119.apply();
                                }
                                if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                    c4Var.b(null);
                                }
                                x4.j(z6Var);
                                z6Var.g.set(c4Var.a());
                                zzos.zzc();
                                if (fVar.o(null, g3.e0)) {
                                    x4.i(s9Var2);
                                    s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                    d4Var2 = d4Var3;
                                } else {
                                    d4Var2 = d4Var3;
                                }
                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    h3VarO = x4Var2.o();
                                    h3VarO.h();
                                    if (!TextUtils.isEmpty(h3VarO.m)) {
                                        zG = x4Var2.g();
                                        sharedPreferences = d4Var2.c;
                                        if (sharedPreferences == null) {
                                            zContains = false;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains) {
                                            d4Var2.m(!zG);
                                        }
                                        if (zG) {
                                            x4.j(z6Var);
                                            z6Var.C();
                                        }
                                        x8 x8Var111 = x4Var2.k;
                                        x4.j(x8Var111);
                                        x8Var111.e.a();
                                        x4Var2.s().w(new AtomicReference());
                                        g8 g8VarS111 = x4Var2.s();
                                        Bundle bundleA111 = d4Var2.w.a();
                                        g8VarS111.g();
                                        g8VarS111.h();
                                        g8VarS111.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS111, g8VarS111.p(false), bundleA111));
                                    }
                                } else {
                                    zG = x4Var2.g();
                                    sharedPreferences = d4Var2.c;
                                    if (sharedPreferences == null) {
                                        zContains = false;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        d4Var2.m(!zG);
                                    }
                                    if (zG) {
                                        x4.j(z6Var);
                                        z6Var.C();
                                    }
                                    x8 x8Var112 = x4Var2.k;
                                    x4.j(x8Var112);
                                    x8Var112.e.a();
                                    x4Var2.s().w(new AtomicReference());
                                    g8 g8VarS112 = x4Var2.s();
                                    Bundle bundleA112 = d4Var2.w.a();
                                    g8VarS112.g();
                                    g8VarS112.h();
                                    g8VarS112.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS112, g8VarS112.p(false), bundleA112));
                                }
                            } else if (x4Var2.g()) {
                                x4.i(s9Var);
                                s9Var3 = s9Var;
                                if (!s9Var3.N("android.permission.INTERNET")) {
                                    x4.k(p3Var);
                                    p3Var.f.a("App is missing INTERNET permission");
                                }
                                if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                    x4.k(p3Var);
                                    p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                context = x4Var2.a;
                                if (!gi1.c.a(context).c()) {
                                    if (!s9.T(context)) {
                                        x4.k(p3Var);
                                        p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                    }
                                    if (!s9.U(context)) {
                                        x4.k(p3Var);
                                        p3Var.f.a("AppMeasurementService not registered/enabled");
                                    }
                                }
                                x4.k(p3Var);
                                p3Var.f.a("Uploading is not possible. App measurement disabled");
                            }
                            d4Var2.m.a(true);
                            return;
                        }
                        p3 p3Var9 = x4Var.i;
                        x4.k(p3Var9);
                        p3Var9.f.a("Failed to load metadata: Metadata bundle is null");
                        numValueOf = null;
                        if (numValueOf != null) {
                            stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                            if (stringArray == null) {
                                listAsList = Arrays.asList(stringArray);
                            } else {
                                listAsList = null;
                            }
                            break;
                        } else {
                            listAsList = null;
                        }
                        if (listAsList != null) {
                            h3Var3.i = listAsList;
                        } else if (listAsList.isEmpty()) {
                            x4.k(p3Var3);
                            p3Var3.k.a("Safelisted event list is empty. Ignoring");
                        } else {
                            it = listAsList.iterator();
                            do {
                                if (it.hasNext()) {
                                    str5 = (String) it.next();
                                    s9Var4 = x4Var4.l;
                                    x4.i(s9Var4);
                                } else {
                                    h3Var3.i = listAsList;
                                }
                            } while (s9Var4.L("safelisted event", str5));
                        }
                        if (packageManager != null) {
                            h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                        } else {
                            h3Var3.k = 0;
                        }
                        x4Var4.e();
                        h3Var3.b = true;
                        p3Var = x4Var2.i;
                        x4.k(p3Var);
                        fVar.k();
                        n3Var = p3Var.l;
                        n3Var.b(79000L, "App measurement initialized, version");
                        x4.k(p3Var);
                        n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                        strK = h3Var.k();
                        if (TextUtils.isEmpty(x4Var2.b)) {
                            if (TextUtils.isEmpty(strK)) {
                                zEquals = false;
                            } else {
                                zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                            }
                            if (zEquals) {
                                x4.k(p3Var);
                                n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                            } else {
                                x4.k(p3Var);
                                n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                            }
                        }
                        x4.k(p3Var);
                        p3Var.m.a("Debug-level message logging enabled");
                        i2 = x4Var2.E;
                        atomicInteger = x4Var2.F;
                        if (i2 != atomicInteger.get()) {
                            x4.k(p3Var);
                            p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                        }
                        x4Var2.x = true;
                        zzcl zzclVar10 = a6Var.g;
                        v4 v4Var11 = x4Var2.j;
                        x4.k(v4Var11);
                        v4Var11.g();
                        x4.i(d4Var);
                        u5VarL = d4Var.l();
                        x4 x4Var14 = fVar.a;
                        boolN = fVar.n("google_analytics_default_allow_ad_storage");
                        boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                        j2 = x4Var2.G;
                        z6Var = x4Var2.p;
                        if (boolN == null) {
                            d4Var2 = d4Var;
                            if (d4Var2.o(-10)) {
                                u5Var = new u5(boolN, boolN2, -10);
                            } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                u5Var = null;
                            } else {
                                u5Var = null;
                            }
                        } else {
                            d4Var2 = d4Var;
                            if (d4Var2.o(-10)) {
                                u5Var = new u5(boolN, boolN2, -10);
                            } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                                if (TextUtils.isEmpty(x4Var2.o().l())) {
                                    u5Var = null;
                                } else {
                                    u5Var = null;
                                }
                            } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                                u5Var = null;
                            } else {
                                u5Var = null;
                            }
                        }
                        if (u5Var != null) {
                            x4.j(z6Var);
                            z6Var.s(u5Var, j2);
                            u5VarL = u5Var;
                        }
                        x4.j(z6Var);
                        z6Var.u(u5VarL);
                        a4Var = d4Var2.e;
                        if (a4Var.a() == j) {
                            x4.k(p3Var);
                            p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                            a4Var.b(j2);
                        }
                        x4.j(z6Var);
                        y9Var = z6Var.l;
                        if (y9Var.b()) {
                            d4 d4Var16 = y9Var.a.h;
                            x4.i(d4Var16);
                            d4Var16.u.b(null);
                        }
                        if (!x4Var2.h()) {
                            s9Var2 = s9Var;
                            zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                            c4Var = d4Var2.f;
                            if (zIsEmpty) {
                                h3VarO2 = x4Var2.o();
                                h3VarO2.h();
                                if (TextUtils.isEmpty(h3VarO2.m)) {
                                    x4.i(s9Var2);
                                    strL = x4Var2.o().l();
                                    d4Var2.g();
                                    string2 = d4Var2.k().getString("gmp_app_id", null);
                                    h3 h3VarO11117 = x4Var2.o();
                                    h3VarO11117.h();
                                    str4 = h3VarO11117.m;
                                    d4Var2.g();
                                    d4Var3 = d4Var2;
                                    if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                        x4.k(p3Var);
                                        p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                        d4Var3.g();
                                        d4Var3.g();
                                        if (d4Var3.k().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit1111111110 = d4Var3.k().edit();
                                        editorEdit1111111110.clear();
                                        editorEdit1111111110.apply();
                                        if (boolValueOf != null) {
                                            d4Var3.g();
                                            SharedPreferences.Editor editorEdit1111111111 = d4Var3.k().edit();
                                            editorEdit1111111111.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit1111111111.apply();
                                        }
                                        x4Var2.p().l();
                                        x4Var2.u.v();
                                        x4Var2.u.u();
                                        a4Var.b(j2);
                                        c4Var.b(null);
                                    }
                                    String strL114 = x4Var2.o().l();
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit1111111112 = d4Var3.k().edit();
                                    editorEdit1111111112.putString("gmp_app_id", strL114);
                                    editorEdit1111111112.apply();
                                    h3 h3VarO11118 = x4Var2.o();
                                    h3VarO11118.h();
                                    String str1117 = h3VarO11118.m;
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit1111111113 = d4Var3.k().edit();
                                    editorEdit1111111113.putString("admob_app_id", str1117);
                                    editorEdit1111111113.apply();
                                } else {
                                    d4Var3 = d4Var2;
                                }
                            } else {
                                x4.i(s9Var2);
                                strL = x4Var2.o().l();
                                d4Var2.g();
                                string2 = d4Var2.k().getString("gmp_app_id", null);
                                h3 h3VarO11119 = x4Var2.o();
                                h3VarO11119.h();
                                str4 = h3VarO11119.m;
                                d4Var2.g();
                                d4Var3 = d4Var2;
                                if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                    x4.k(p3Var);
                                    p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                    d4Var3.g();
                                    d4Var3.g();
                                    if (d4Var3.k().contains("measurement_enabled")) {
                                        boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    SharedPreferences.Editor editorEdit1111111114 = d4Var3.k().edit();
                                    editorEdit1111111114.clear();
                                    editorEdit1111111114.apply();
                                    if (boolValueOf != null) {
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit1111111115 = d4Var3.k().edit();
                                        editorEdit1111111115.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                        editorEdit1111111115.apply();
                                    }
                                    x4Var2.p().l();
                                    x4Var2.u.v();
                                    x4Var2.u.u();
                                    a4Var.b(j2);
                                    c4Var.b(null);
                                }
                                String strL115 = x4Var2.o().l();
                                d4Var3.g();
                                SharedPreferences.Editor editorEdit1111111116 = d4Var3.k().edit();
                                editorEdit1111111116.putString("gmp_app_id", strL115);
                                editorEdit1111111116.apply();
                                h3 h3VarO111110 = x4Var2.o();
                                h3VarO111110.h();
                                String str1118 = h3VarO111110.m;
                                d4Var3.g();
                                SharedPreferences.Editor editorEdit1111111117 = d4Var3.k().edit();
                                editorEdit1111111117.putString("admob_app_id", str1118);
                                editorEdit1111111117.apply();
                            }
                            if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                                c4Var.b(null);
                            }
                            x4.j(z6Var);
                            z6Var.g.set(c4Var.a());
                            zzos.zzc();
                            if (fVar.o(null, g3.e0)) {
                                x4.i(s9Var2);
                                s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                d4Var2 = d4Var3;
                            } else {
                                d4Var2 = d4Var3;
                            }
                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                h3VarO = x4Var2.o();
                                h3VarO.h();
                                if (!TextUtils.isEmpty(h3VarO.m)) {
                                    zG = x4Var2.g();
                                    sharedPreferences = d4Var2.c;
                                    if (sharedPreferences == null) {
                                        zContains = false;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        d4Var2.m(!zG);
                                    }
                                    if (zG) {
                                        x4.j(z6Var);
                                        z6Var.C();
                                    }
                                    x8 x8Var113 = x4Var2.k;
                                    x4.j(x8Var113);
                                    x8Var113.e.a();
                                    x4Var2.s().w(new AtomicReference());
                                    g8 g8VarS113 = x4Var2.s();
                                    Bundle bundleA113 = d4Var2.w.a();
                                    g8VarS113.g();
                                    g8VarS113.h();
                                    g8VarS113.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS113, g8VarS113.p(false), bundleA113));
                                }
                            } else {
                                zG = x4Var2.g();
                                sharedPreferences = d4Var2.c;
                                if (sharedPreferences == null) {
                                    zContains = false;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    d4Var2.m(!zG);
                                }
                                if (zG) {
                                    x4.j(z6Var);
                                    z6Var.C();
                                }
                                x8 x8Var114 = x4Var2.k;
                                x4.j(x8Var114);
                                x8Var114.e.a();
                                x4Var2.s().w(new AtomicReference());
                                g8 g8VarS114 = x4Var2.s();
                                Bundle bundleA114 = d4Var2.w.a();
                                g8VarS114.g();
                                g8VarS114.h();
                                g8VarS114.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS114, g8VarS114.p(false), bundleA114));
                            }
                        } else if (x4Var2.g()) {
                            x4.i(s9Var);
                            s9Var3 = s9Var;
                            if (!s9Var3.N("android.permission.INTERNET")) {
                                x4.k(p3Var);
                                p3Var.f.a("App is missing INTERNET permission");
                            }
                            if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                                x4.k(p3Var);
                                p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                            }
                            context = x4Var2.a;
                            if (!gi1.c.a(context).c()) {
                                if (!s9.T(context)) {
                                    x4.k(p3Var);
                                    p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                                }
                                if (!s9.U(context)) {
                                    x4.k(p3Var);
                                    p3Var.f.a("AppMeasurementService not registered/enabled");
                                }
                            }
                            x4.k(p3Var);
                            p3Var.f.a("Uploading is not possible. App measurement disabled");
                        }
                        d4Var2.m.a(true);
                        return;
                    }
                    j = 0;
                    strB = t0.b(context3, strA);
                    if (TextUtils.isEmpty(strB)) {
                        str8 = strB;
                    }
                    h3Var3.l = str8;
                    if (!TextUtils.isEmpty(strB)) {
                        resources = context3.getResources();
                        if (!TextUtils.isEmpty(strA)) {
                            strA = r4.a(context3);
                        }
                        identifier = resources.getIdentifier("admob_app_id", "string", strA);
                        if (identifier != 0) {
                            string3 = resources.getString(identifier);
                        } else {
                            string3 = null;
                        }
                        h3Var3.m = string3;
                    }
                    if (iL == 0) {
                        x4.k(p3Var3);
                        n3 n3Var7 = p3Var3.n;
                        String str1119 = h3Var3.c;
                        if (TextUtils.isEmpty(h3Var3.l)) {
                            str6 = h3Var3.m;
                        } else {
                            str6 = h3Var3.l;
                        }
                        n3Var7.c(str1119, str6, "App measurement enabled for app package, google app id");
                    }
                    break;
                } catch (IllegalStateException e2) {
                    x4.k(p3Var3);
                    p3Var3.f.c(p3.n(packageName), e2, "Fetching Google App Id failed with exception. appId");
                }
                str = str7;
                str2 = installerPackageName;
                i = Integer.MIN_VALUE;
                h3Var3.c = packageName;
                h3Var3.f = str2;
                h3Var3.d = str;
                h3Var3.e = i;
                h3Var3.g = 0L;
                str3 = x4Var4.b;
                iL = x4Var4.l();
                switch (iL) {
                    case 0:
                        x4.k(p3Var3);
                        p3Var3.n.a("App measurement collection enabled");
                        break;
                    case 1:
                        x4.k(p3Var3);
                        p3Var3.l.a("App measurement deactivated via the manifest");
                        break;
                    case 2:
                        x4.k(p3Var3);
                        p3Var3.n.a("App measurement deactivated via the init parameters");
                        break;
                    case 3:
                        x4.k(p3Var3);
                        p3Var3.l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        break;
                    case 4:
                        x4.k(p3Var3);
                        p3Var3.l.a("App measurement disabled via the manifest");
                        break;
                    case 5:
                        x4.k(p3Var3);
                        p3Var3.n.a("App measurement disabled via the init parameters");
                        break;
                    case 6:
                        x4.k(p3Var3);
                        p3Var3.k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        break;
                    case 7:
                        x4.k(p3Var3);
                        p3Var3.l.a("App measurement disabled via the global data collection setting");
                        break;
                    default:
                        x4.k(p3Var3);
                        p3Var3.l.a("App measurement disabled due to denied storage consent");
                        break;
                }
                h3Var3.l = "";
                h3Var3.m = "";
                if (z) {
                    h3Var3.m = str3;
                }
                h3Var3.i = null;
                f fVar7 = x4Var4.g;
                fVar7.getClass();
                com.google.android.gms.common.internal.g.e("analytics.safelisted_events");
                bundleM = fVar7.m();
                x4Var = fVar7.a;
                if (bundleM == null) {
                    if (!bundleM.containsKey("analytics.safelisted_events")) {
                        numValueOf = Integer.valueOf(bundleM.getInt("analytics.safelisted_events"));
                    }
                    if (numValueOf != null) {
                        stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                        if (stringArray == null) {
                            listAsList = Arrays.asList(stringArray);
                        } else {
                            listAsList = null;
                        }
                        break;
                    } else {
                        listAsList = null;
                    }
                    if (listAsList != null) {
                        h3Var3.i = listAsList;
                    } else if (listAsList.isEmpty()) {
                        x4.k(p3Var3);
                        p3Var3.k.a("Safelisted event list is empty. Ignoring");
                    } else {
                        it = listAsList.iterator();
                        do {
                            if (it.hasNext()) {
                                str5 = (String) it.next();
                                s9Var4 = x4Var4.l;
                                x4.i(s9Var4);
                            } else {
                                h3Var3.i = listAsList;
                            }
                        } while (s9Var4.L("safelisted event", str5));
                    }
                    if (packageManager != null) {
                        h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                    } else {
                        h3Var3.k = 0;
                    }
                    x4Var4.e();
                    h3Var3.b = true;
                    p3Var = x4Var2.i;
                    x4.k(p3Var);
                    fVar.k();
                    n3Var = p3Var.l;
                    n3Var.b(79000L, "App measurement initialized, version");
                    x4.k(p3Var);
                    n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                    strK = h3Var.k();
                    if (TextUtils.isEmpty(x4Var2.b)) {
                        if (TextUtils.isEmpty(strK)) {
                            zEquals = false;
                        } else {
                            zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                        }
                        if (zEquals) {
                            x4.k(p3Var);
                            n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                        } else {
                            x4.k(p3Var);
                            n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                        }
                    }
                    x4.k(p3Var);
                    p3Var.m.a("Debug-level message logging enabled");
                    i2 = x4Var2.E;
                    atomicInteger = x4Var2.F;
                    if (i2 != atomicInteger.get()) {
                        x4.k(p3Var);
                        p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                    }
                    x4Var2.x = true;
                    zzcl zzclVar11 = a6Var.g;
                    v4 v4Var12 = x4Var2.j;
                    x4.k(v4Var12);
                    v4Var12.g();
                    x4.i(d4Var);
                    u5VarL = d4Var.l();
                    x4 x4Var15 = fVar.a;
                    boolN = fVar.n("google_analytics_default_allow_ad_storage");
                    boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                    j2 = x4Var2.G;
                    z6Var = x4Var2.p;
                    if (boolN == null) {
                        d4Var2 = d4Var;
                        if (d4Var2.o(-10)) {
                            u5Var = new u5(boolN, boolN2, -10);
                        } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                u5Var = null;
                            } else {
                                u5Var = null;
                            }
                        } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                            u5Var = null;
                        } else {
                            u5Var = null;
                        }
                    } else {
                        d4Var2 = d4Var;
                        if (d4Var2.o(-10)) {
                            u5Var = new u5(boolN, boolN2, -10);
                        } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                            if (TextUtils.isEmpty(x4Var2.o().l())) {
                                u5Var = null;
                            } else {
                                u5Var = null;
                            }
                        } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                            u5Var = null;
                        } else {
                            u5Var = null;
                        }
                    }
                    if (u5Var != null) {
                        x4.j(z6Var);
                        z6Var.s(u5Var, j2);
                        u5VarL = u5Var;
                    }
                    x4.j(z6Var);
                    z6Var.u(u5VarL);
                    a4Var = d4Var2.e;
                    if (a4Var.a() == j) {
                        x4.k(p3Var);
                        p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                        a4Var.b(j2);
                    }
                    x4.j(z6Var);
                    y9Var = z6Var.l;
                    if (y9Var.b()) {
                        d4 d4Var17 = y9Var.a.h;
                        x4.i(d4Var17);
                        d4Var17.u.b(null);
                    }
                    if (!x4Var2.h()) {
                        s9Var2 = s9Var;
                        zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                        c4Var = d4Var2.f;
                        if (zIsEmpty) {
                            h3VarO2 = x4Var2.o();
                            h3VarO2.h();
                            if (TextUtils.isEmpty(h3VarO2.m)) {
                                x4.i(s9Var2);
                                strL = x4Var2.o().l();
                                d4Var2.g();
                                string2 = d4Var2.k().getString("gmp_app_id", null);
                                h3 h3VarO111111 = x4Var2.o();
                                h3VarO111111.h();
                                str4 = h3VarO111111.m;
                                d4Var2.g();
                                d4Var3 = d4Var2;
                                if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                    x4.k(p3Var);
                                    p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                    d4Var3.g();
                                    d4Var3.g();
                                    if (d4Var3.k().contains("measurement_enabled")) {
                                        boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    SharedPreferences.Editor editorEdit1111111118 = d4Var3.k().edit();
                                    editorEdit1111111118.clear();
                                    editorEdit1111111118.apply();
                                    if (boolValueOf != null) {
                                        d4Var3.g();
                                        SharedPreferences.Editor editorEdit1111111119 = d4Var3.k().edit();
                                        editorEdit1111111119.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                        editorEdit1111111119.apply();
                                    }
                                    x4Var2.p().l();
                                    x4Var2.u.v();
                                    x4Var2.u.u();
                                    a4Var.b(j2);
                                    c4Var.b(null);
                                }
                                String strL116 = x4Var2.o().l();
                                d4Var3.g();
                                SharedPreferences.Editor editorEdit11111111110 = d4Var3.k().edit();
                                editorEdit11111111110.putString("gmp_app_id", strL116);
                                editorEdit11111111110.apply();
                                h3 h3VarO111112 = x4Var2.o();
                                h3VarO111112.h();
                                String str11110 = h3VarO111112.m;
                                d4Var3.g();
                                SharedPreferences.Editor editorEdit11111111111 = d4Var3.k().edit();
                                editorEdit11111111111.putString("admob_app_id", str11110);
                                editorEdit11111111111.apply();
                            } else {
                                d4Var3 = d4Var2;
                            }
                        } else {
                            x4.i(s9Var2);
                            strL = x4Var2.o().l();
                            d4Var2.g();
                            string2 = d4Var2.k().getString("gmp_app_id", null);
                            h3 h3VarO111113 = x4Var2.o();
                            h3VarO111113.h();
                            str4 = h3VarO111113.m;
                            d4Var2.g();
                            d4Var3 = d4Var2;
                            if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                x4.k(p3Var);
                                p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                d4Var3.g();
                                d4Var3.g();
                                if (d4Var3.k().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit11111111112 = d4Var3.k().edit();
                                editorEdit11111111112.clear();
                                editorEdit11111111112.apply();
                                if (boolValueOf != null) {
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit11111111113 = d4Var3.k().edit();
                                    editorEdit11111111113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit11111111113.apply();
                                }
                                x4Var2.p().l();
                                x4Var2.u.v();
                                x4Var2.u.u();
                                a4Var.b(j2);
                                c4Var.b(null);
                            }
                            String strL117 = x4Var2.o().l();
                            d4Var3.g();
                            SharedPreferences.Editor editorEdit11111111114 = d4Var3.k().edit();
                            editorEdit11111111114.putString("gmp_app_id", strL117);
                            editorEdit11111111114.apply();
                            h3 h3VarO111114 = x4Var2.o();
                            h3VarO111114.h();
                            String str11111 = h3VarO111114.m;
                            d4Var3.g();
                            SharedPreferences.Editor editorEdit11111111115 = d4Var3.k().edit();
                            editorEdit11111111115.putString("admob_app_id", str11111);
                            editorEdit11111111115.apply();
                        }
                        if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                            c4Var.b(null);
                        }
                        x4.j(z6Var);
                        z6Var.g.set(c4Var.a());
                        zzos.zzc();
                        if (fVar.o(null, g3.e0)) {
                            x4.i(s9Var2);
                            s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                            d4Var2 = d4Var3;
                        } else {
                            d4Var2 = d4Var3;
                        }
                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                            h3VarO = x4Var2.o();
                            h3VarO.h();
                            if (!TextUtils.isEmpty(h3VarO.m)) {
                                zG = x4Var2.g();
                                sharedPreferences = d4Var2.c;
                                if (sharedPreferences == null) {
                                    zContains = false;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    d4Var2.m(!zG);
                                }
                                if (zG) {
                                    x4.j(z6Var);
                                    z6Var.C();
                                }
                                x8 x8Var115 = x4Var2.k;
                                x4.j(x8Var115);
                                x8Var115.e.a();
                                x4Var2.s().w(new AtomicReference());
                                g8 g8VarS115 = x4Var2.s();
                                Bundle bundleA115 = d4Var2.w.a();
                                g8VarS115.g();
                                g8VarS115.h();
                                g8VarS115.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS115, g8VarS115.p(false), bundleA115));
                            }
                        } else {
                            zG = x4Var2.g();
                            sharedPreferences = d4Var2.c;
                            if (sharedPreferences == null) {
                                zContains = false;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                d4Var2.m(!zG);
                            }
                            if (zG) {
                                x4.j(z6Var);
                                z6Var.C();
                            }
                            x8 x8Var116 = x4Var2.k;
                            x4.j(x8Var116);
                            x8Var116.e.a();
                            x4Var2.s().w(new AtomicReference());
                            g8 g8VarS116 = x4Var2.s();
                            Bundle bundleA116 = d4Var2.w.a();
                            g8VarS116.g();
                            g8VarS116.h();
                            g8VarS116.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS116, g8VarS116.p(false), bundleA116));
                        }
                    } else if (x4Var2.g()) {
                        x4.i(s9Var);
                        s9Var3 = s9Var;
                        if (!s9Var3.N("android.permission.INTERNET")) {
                            x4.k(p3Var);
                            p3Var.f.a("App is missing INTERNET permission");
                        }
                        if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                            x4.k(p3Var);
                            p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        context = x4Var2.a;
                        if (!gi1.c.a(context).c()) {
                            if (!s9.T(context)) {
                                x4.k(p3Var);
                                p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                            }
                            if (!s9.U(context)) {
                                x4.k(p3Var);
                                p3Var.f.a("AppMeasurementService not registered/enabled");
                            }
                        }
                        x4.k(p3Var);
                        p3Var.f.a("Uploading is not possible. App measurement disabled");
                    }
                    d4Var2.m.a(true);
                    return;
                }
                p3 p3Var10 = x4Var.i;
                x4.k(p3Var10);
                p3Var10.f.a("Failed to load metadata: Metadata bundle is null");
                numValueOf = null;
                if (numValueOf != null) {
                    stringArray = x4Var.a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                    } else {
                        listAsList = null;
                    }
                    break;
                } else {
                    listAsList = null;
                }
                if (listAsList != null) {
                    h3Var3.i = listAsList;
                } else if (listAsList.isEmpty()) {
                    x4.k(p3Var3);
                    p3Var3.k.a("Safelisted event list is empty. Ignoring");
                } else {
                    it = listAsList.iterator();
                    do {
                        if (it.hasNext()) {
                            str5 = (String) it.next();
                            s9Var4 = x4Var4.l;
                            x4.i(s9Var4);
                        } else {
                            h3Var3.i = listAsList;
                        }
                    } while (s9Var4.L("safelisted event", str5));
                }
                if (packageManager != null) {
                    h3Var3.k = gi1.a.a(context3) ? 1 : 0;
                } else {
                    h3Var3.k = 0;
                }
                x4Var4.e();
                h3Var3.b = true;
                p3Var = x4Var2.i;
                x4.k(p3Var);
                fVar.k();
                n3Var = p3Var.l;
                n3Var.b(79000L, "App measurement initialized, version");
                x4.k(p3Var);
                n3Var.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                strK = h3Var.k();
                if (TextUtils.isEmpty(x4Var2.b)) {
                    if (TextUtils.isEmpty(strK)) {
                        zEquals = false;
                    } else {
                        zEquals = x4Var3.g.h("debug.firebase.analytics.app").equals(strK);
                    }
                    if (zEquals) {
                        x4.k(p3Var);
                        n3Var.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                    } else {
                        x4.k(p3Var);
                        n3Var.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strK)));
                    }
                }
                x4.k(p3Var);
                p3Var.m.a("Debug-level message logging enabled");
                i2 = x4Var2.E;
                atomicInteger = x4Var2.F;
                if (i2 != atomicInteger.get()) {
                    x4.k(p3Var);
                    p3Var.f.c(Integer.valueOf(x4Var2.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                }
                x4Var2.x = true;
                zzcl zzclVar12 = a6Var.g;
                v4 v4Var13 = x4Var2.j;
                x4.k(v4Var13);
                v4Var13.g();
                x4.i(d4Var);
                u5VarL = d4Var.l();
                x4 x4Var16 = fVar.a;
                boolN = fVar.n("google_analytics_default_allow_ad_storage");
                boolN2 = fVar.n("google_analytics_default_allow_analytics_storage");
                j2 = x4Var2.G;
                z6Var = x4Var2.p;
                if (boolN == null) {
                    d4Var2 = d4Var;
                    if (d4Var2.o(-10)) {
                        u5Var = new u5(boolN, boolN2, -10);
                    } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                            u5Var = null;
                        } else {
                            u5Var = null;
                        }
                    } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                        u5Var = null;
                    } else {
                        u5Var = null;
                    }
                } else {
                    d4Var2 = d4Var;
                    if (d4Var2.o(-10)) {
                        u5Var = new u5(boolN, boolN2, -10);
                    } else if (!TextUtils.isEmpty(x4Var2.o().l())) {
                        if (TextUtils.isEmpty(x4Var2.o().l())) {
                            u5Var = null;
                        } else {
                            u5Var = null;
                        }
                    } else if (TextUtils.isEmpty(x4Var2.o().l())) {
                        u5Var = null;
                    } else {
                        u5Var = null;
                    }
                }
                if (u5Var != null) {
                    x4.j(z6Var);
                    z6Var.s(u5Var, j2);
                    u5VarL = u5Var;
                }
                x4.j(z6Var);
                z6Var.u(u5VarL);
                a4Var = d4Var2.e;
                if (a4Var.a() == j) {
                    x4.k(p3Var);
                    p3Var.n.b(Long.valueOf(j2), "Persisting first open");
                    a4Var.b(j2);
                }
                x4.j(z6Var);
                y9Var = z6Var.l;
                if (y9Var.b()) {
                    d4 d4Var18 = y9Var.a.h;
                    x4.i(d4Var18);
                    d4Var18.u.b(null);
                }
                if (!x4Var2.h()) {
                    s9Var2 = s9Var;
                    zIsEmpty = TextUtils.isEmpty(x4Var2.o().l());
                    c4Var = d4Var2.f;
                    if (zIsEmpty) {
                        h3VarO2 = x4Var2.o();
                        h3VarO2.h();
                        if (TextUtils.isEmpty(h3VarO2.m)) {
                            x4.i(s9Var2);
                            strL = x4Var2.o().l();
                            d4Var2.g();
                            string2 = d4Var2.k().getString("gmp_app_id", null);
                            h3 h3VarO111115 = x4Var2.o();
                            h3VarO111115.h();
                            str4 = h3VarO111115.m;
                            d4Var2.g();
                            d4Var3 = d4Var2;
                            if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                                x4.k(p3Var);
                                p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                                d4Var3.g();
                                d4Var3.g();
                                if (d4Var3.k().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit11111111116 = d4Var3.k().edit();
                                editorEdit11111111116.clear();
                                editorEdit11111111116.apply();
                                if (boolValueOf != null) {
                                    d4Var3.g();
                                    SharedPreferences.Editor editorEdit11111111117 = d4Var3.k().edit();
                                    editorEdit11111111117.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit11111111117.apply();
                                }
                                x4Var2.p().l();
                                x4Var2.u.v();
                                x4Var2.u.u();
                                a4Var.b(j2);
                                c4Var.b(null);
                            }
                            String strL118 = x4Var2.o().l();
                            d4Var3.g();
                            SharedPreferences.Editor editorEdit11111111118 = d4Var3.k().edit();
                            editorEdit11111111118.putString("gmp_app_id", strL118);
                            editorEdit11111111118.apply();
                            h3 h3VarO111116 = x4Var2.o();
                            h3VarO111116.h();
                            String str11112 = h3VarO111116.m;
                            d4Var3.g();
                            SharedPreferences.Editor editorEdit11111111119 = d4Var3.k().edit();
                            editorEdit11111111119.putString("admob_app_id", str11112);
                            editorEdit11111111119.apply();
                        } else {
                            d4Var3 = d4Var2;
                        }
                    } else {
                        x4.i(s9Var2);
                        strL = x4Var2.o().l();
                        d4Var2.g();
                        string2 = d4Var2.k().getString("gmp_app_id", null);
                        h3 h3VarO111117 = x4Var2.o();
                        h3VarO111117.h();
                        str4 = h3VarO111117.m;
                        d4Var2.g();
                        d4Var3 = d4Var2;
                        if (s9.V(strL, string2, str4, d4Var3.k().getString("admob_app_id", null))) {
                            x4.k(p3Var);
                            p3Var.l.a("Rechecking which service to use due to a GMP App Id change");
                            d4Var3.g();
                            d4Var3.g();
                            if (d4Var3.k().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(d4Var3.k().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit111111111110 = d4Var3.k().edit();
                            editorEdit111111111110.clear();
                            editorEdit111111111110.apply();
                            if (boolValueOf != null) {
                                d4Var3.g();
                                SharedPreferences.Editor editorEdit111111111111 = d4Var3.k().edit();
                                editorEdit111111111111.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit111111111111.apply();
                            }
                            x4Var2.p().l();
                            x4Var2.u.v();
                            x4Var2.u.u();
                            a4Var.b(j2);
                            c4Var.b(null);
                        }
                        String strL119 = x4Var2.o().l();
                        d4Var3.g();
                        SharedPreferences.Editor editorEdit111111111112 = d4Var3.k().edit();
                        editorEdit111111111112.putString("gmp_app_id", strL119);
                        editorEdit111111111112.apply();
                        h3 h3VarO111118 = x4Var2.o();
                        h3VarO111118.h();
                        String str11113 = h3VarO111118.m;
                        d4Var3.g();
                        SharedPreferences.Editor editorEdit111111111113 = d4Var3.k().edit();
                        editorEdit111111111113.putString("admob_app_id", str11113);
                        editorEdit111111111113.apply();
                    }
                    if (!d4Var3.l().f(zzha.ANALYTICS_STORAGE)) {
                        c4Var.b(null);
                    }
                    x4.j(z6Var);
                    z6Var.g.set(c4Var.a());
                    zzos.zzc();
                    if (fVar.o(null, g3.e0)) {
                        x4.i(s9Var2);
                        s9Var2.a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                        d4Var2 = d4Var3;
                    } else {
                        d4Var2 = d4Var3;
                    }
                    if (TextUtils.isEmpty(x4Var2.o().l())) {
                        h3VarO = x4Var2.o();
                        h3VarO.h();
                        if (!TextUtils.isEmpty(h3VarO.m)) {
                            zG = x4Var2.g();
                            sharedPreferences = d4Var2.c;
                            if (sharedPreferences == null) {
                                zContains = false;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                d4Var2.m(!zG);
                            }
                            if (zG) {
                                x4.j(z6Var);
                                z6Var.C();
                            }
                            x8 x8Var117 = x4Var2.k;
                            x4.j(x8Var117);
                            x8Var117.e.a();
                            x4Var2.s().w(new AtomicReference());
                            g8 g8VarS117 = x4Var2.s();
                            Bundle bundleA117 = d4Var2.w.a();
                            g8VarS117.g();
                            g8VarS117.h();
                            g8VarS117.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS117, g8VarS117.p(false), bundleA117));
                        }
                    } else {
                        zG = x4Var2.g();
                        sharedPreferences = d4Var2.c;
                        if (sharedPreferences == null) {
                            zContains = false;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            d4Var2.m(!zG);
                        }
                        if (zG) {
                            x4.j(z6Var);
                            z6Var.C();
                        }
                        x8 x8Var118 = x4Var2.k;
                        x4.j(x8Var118);
                        x8Var118.e.a();
                        x4Var2.s().w(new AtomicReference());
                        g8 g8VarS118 = x4Var2.s();
                        Bundle bundleA118 = d4Var2.w.a();
                        g8VarS118.g();
                        g8VarS118.h();
                        g8VarS118.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS118, g8VarS118.p(false), bundleA118));
                    }
                } else if (x4Var2.g()) {
                    x4.i(s9Var);
                    s9Var3 = s9Var;
                    if (!s9Var3.N("android.permission.INTERNET")) {
                        x4.k(p3Var);
                        p3Var.f.a("App is missing INTERNET permission");
                    }
                    if (!s9Var3.N("android.permission.ACCESS_NETWORK_STATE")) {
                        x4.k(p3Var);
                        p3Var.f.a("App is missing ACCESS_NETWORK_STATE permission");
                    }
                    context = x4Var2.a;
                    if (!gi1.c.a(context).c()) {
                        if (!s9.T(context)) {
                            x4.k(p3Var);
                            p3Var.f.a("AppMeasurementReceiver not registered/enabled");
                        }
                        if (!s9.U(context)) {
                            x4.k(p3Var);
                            p3Var.f.a("AppMeasurementService not registered/enabled");
                        }
                    }
                    x4.k(p3Var);
                    p3Var.f.a("Uploading is not possible. App measurement disabled");
                }
                d4Var2.m.a(true);
                return;
            default:
                wf1.b bVar = (wf1.b) this.c;
                Object obj = bVar.b;
                eg1.c.a aVar = (eg1.c.a) this.b;
                if (obj != null) {
                    aVar.a(obj);
                    return;
                }
                Object obj2 = bVar.c;
                if (obj2 == null) {
                    bVar.i = aVar;
                    return;
                }
                eg1.e eVar = eg1.c.this.a;
                Message messageObtainMessage = eVar.a.obtainMessage();
                messageObtainMessage.what = 30001;
                messageObtainMessage.obj = ((Pair) obj2).b;
                eVar.a.sendMessage(messageObtainMessage);
                return;
        }
    }
}
