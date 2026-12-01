package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.RestrictedInheritance;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@CheckReturnValue
@ShowFirstParty
@KeepForSdk
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public final class l {

    @Nullable
    public static l c;
    public final Context a;
    public volatile String b;

    public l(@NonNull Context context) {
        this.a = context.getApplicationContext();
    }

    @NonNull
    @KeepForSdk
    public static l a(@NonNull Context context) {
        com.google.android.gms.common.internal.g.i(context);
        synchronized (l.class) {
            try {
                if (c == null) {
                    s.a(context);
                    c = new l(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @Nullable
    public static final zzj c(PackageInfo packageInfo, zzj... zzjVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < zzjVarArr.length; i++) {
            if (zzjVarArr[i].equals(zzkVar)) {
                return zzjVarArr[i];
            }
        }
        return null;
    }

    public static final boolean d(@NonNull PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        if (!z) {
            packageInfo2 = packageInfo;
        } else if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z ? c(packageInfo2, r.a) : c(packageInfo2, r.a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    @ShowFirstParty
    @KeepForSdk
    public final boolean b(int i) {
        x xVar;
        int length;
        boolean zZzi;
        ApplicationInfo applicationInfo;
        x xVar2;
        String[] packagesForUid = this.a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            xVar = new x("no pkgs", null, false);
        } else {
            xVar = null;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    com.google.android.gms.common.internal.g.i(xVar);
                    break;
                }
                String str = packagesForUid[i2];
                if (str == null) {
                    xVar = new x("null pkg", null, false);
                } else if (str.equals(this.b)) {
                    xVar = x.c;
                } else {
                    zzh zzhVar = s.a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        s.c();
                        zZzi = s.c.zzi();
                    } catch (RemoteException | DynamiteModule.LoadingException unused) {
                        zZzi = false;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    if (zZzi) {
                        boolean zB = k.b(this.a);
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                        try {
                            com.google.android.gms.common.internal.g.i(s.e);
                            try {
                                s.c();
                                try {
                                    zzq zzqVarZze = s.c.zze(new zzo(str, zB, false, ObjectWrapper.wrap(s.e), false, true));
                                    if (zzqVarZze.zzb()) {
                                        zzqVarZze.zzc();
                                        xVar = new x(null, null, true);
                                    } else {
                                        String strZza = zzqVarZze.zza();
                                        PackageManager.NameNotFoundException nameNotFoundException = zzqVarZze.zzd() == 4 ? new PackageManager.NameNotFoundException() : null;
                                        if (strZza == null) {
                                            strZza = "error checking package certificate";
                                        }
                                        zzqVarZze.zzc();
                                        zzqVarZze.zzd();
                                        xVar = new x(strZza, nameNotFoundException, false);
                                    }
                                } catch (RemoteException e) {
                                    xVar2 = new x("module call", e, false);
                                    xVar = xVar2;
                                }
                            } catch (DynamiteModule.LoadingException e2) {
                                xVar2 = new x("module init: ".concat(String.valueOf(e2.getMessage())), e2, false);
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                            throw th2;
                        }
                    } else {
                        try {
                            PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(str, 64);
                            boolean zB2 = k.b(this.a);
                            if (packageInfo == null) {
                                xVar = new x("null pkg", null, false);
                            } else {
                                Signature[] signatureArr = packageInfo.signatures;
                                if (signatureArr == null || signatureArr.length != 1) {
                                    xVar = new x("single cert required", null, false);
                                } else {
                                    zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
                                    String str2 = packageInfo.packageName;
                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                    try {
                                        x xVarB = s.b(str2, zzkVar, zB2, false);
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                        if (!xVarB.a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                            xVar = xVarB;
                                        } else {
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                            try {
                                                x xVarB2 = s.b(str2, zzkVar, false, true);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                if (xVarB2.a) {
                                                    xVar = new x("debuggable release cert app rejected", null, false);
                                                } else {
                                                    xVar = xVarB;
                                                }
                                            } catch (Throwable th3) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                throw th3;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                        throw th4;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e3) {
                            xVar = new x("no pkg ".concat(str), e3, false);
                        }
                    }
                    if (xVar.a) {
                        this.b = str;
                    }
                }
                if (xVar.a) {
                    break;
                }
                i2++;
            }
        }
        if (!xVar.a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            if (xVar.b != null) {
                xVar.a();
            } else {
                xVar.a();
            }
        }
        return xVar.a;
    }
}
