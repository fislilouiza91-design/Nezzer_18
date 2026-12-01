package uk1;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.taobao.analysis.v3.Constants;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class k {
    public final Context a;

    @GuardedBy("this")
    public String b;

    @GuardedBy("this")
    public String c;

    @GuardedBy("this")
    public int d;

    @GuardedBy("this")
    public int e = 0;

    public k(Context context) {
        this.a = context;
    }

    public static String c(mk1.e eVar) {
        eVar.a();
        mk1.f fVar = eVar.c;
        String str = fVar.e;
        if (str != null) {
            return str;
        }
        eVar.a();
        String str2 = fVar.b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(Constants.Symbol.COLON);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public final synchronized String a() {
        try {
            if (this.b == null) {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public final synchronized String b() {
        try {
            if (this.c == null) {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public final PackageInfo d(String str) {
        try {
            return this.a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            new StringBuilder(String.valueOf(e).length() + 23);
            return null;
        }
    }

    public final synchronized void e() {
        PackageInfo packageInfoD = d(this.a.getPackageName());
        if (packageInfoD != null) {
            this.b = Integer.toString(packageInfoD.versionCode);
            this.c = packageInfoD.versionName;
        }
    }
}
