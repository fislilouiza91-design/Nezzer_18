package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.internal.z0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z0 f46219c = new z0("SplitInstallInfoProvider");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f46220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46221b;

    public g0(Context context) {
        this.f46220a = context;
        this.f46221b = context.getPackageName();
    }

    public static boolean d(String str) {
        return str.startsWith("config.") || str.contains(".config.");
    }

    public static final HashSet e(PackageInfo packageInfo) {
        HashSet hashSet = new HashSet();
        for (String str : g(packageInfo)) {
            if (!d(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public static final HashSet g(PackageInfo packageInfo) {
        Bundle bundle = packageInfo.applicationInfo.metaData;
        HashSet hashSet = new HashSet();
        z0 z0Var = f46219c;
        if (bundle != null) {
            String string = bundle.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                z0Var.a("App has no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSet, string.split(",", -1));
                hashSet.remove("");
                hashSet.remove("base");
            }
        }
        String[] strArr = packageInfo.splitNames;
        if (strArr != null) {
            z0Var.a("Adding splits from package manager: %s", Arrays.toString(strArr));
            Collections.addAll(hashSet, strArr);
        } else {
            z0Var.a("No splits are found or app cannot be found in package manager.", new Object[0]);
        }
        e0 e0Var = (e0) f0.f46213a.get();
        if (e0Var != null) {
            hashSet.addAll(e0Var.zza());
        }
        return hashSet;
    }

    @Nullable
    public final a0 a(@Nullable Bundle bundle) {
        a0 a0VarB = null;
        z0 z0Var = f46219c;
        if (bundle == null) {
            z0Var.e("No metadata found in Context.", new Object[0]);
            return null;
        }
        int i12 = bundle.getInt("com.android.vending.splits");
        if (i12 == 0) {
            z0Var.e("No metadata found in AndroidManifest.", new Object[0]);
            return null;
        }
        try {
            XmlResourceParser xml = this.f46220a.getResources().getXml(i12);
            z zVar = new z();
            while (xml.next() != 1) {
                try {
                    if (xml.getEventType() == 2) {
                        if (xml.getName().equals("splits")) {
                            while (xml.next() != 3) {
                                if (xml.getEventType() == 2) {
                                    if (xml.getName().equals("module")) {
                                        String strA = u.a("name", xml);
                                        if (strA != null) {
                                            while (xml.next() != 3) {
                                                if (xml.getEventType() == 2) {
                                                    if (xml.getName().equals("language")) {
                                                        while (xml.next() != 3) {
                                                            if (xml.getEventType() == 2) {
                                                                if (xml.getName().equals("entry")) {
                                                                    String strA2 = u.a("key", xml);
                                                                    String strA3 = u.a("split", xml);
                                                                    u.b(xml);
                                                                    if (strA2 != null && strA3 != null) {
                                                                        zVar.a(strA, strA2, strA3);
                                                                    }
                                                                } else {
                                                                    u.b(xml);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        u.b(xml);
                                                    }
                                                }
                                            }
                                        } else {
                                            u.b(xml);
                                        }
                                    } else {
                                        u.b(xml);
                                    }
                                }
                            }
                        } else {
                            u.b(xml);
                        }
                    }
                } catch (IOException | IllegalStateException | XmlPullParserException unused) {
                }
            }
            a0VarB = zVar.b();
            if (a0VarB == null) {
                z0Var.e("Can't parse languages metadata.", new Object[0]);
            }
            return a0VarB;
        } catch (Resources.NotFoundException unused2) {
            z0Var.e("Resource with languages metadata doesn't exist.", new Object[0]);
            return null;
        }
    }

    public final HashSet b() {
        PackageInfo packageInfoF = f();
        return (packageInfoF == null || packageInfoF.applicationInfo == null) ? new HashSet() : e(packageInfoF);
    }

    @Nullable
    public final HashSet c() {
        ApplicationInfo applicationInfo;
        a0 a0VarA;
        PackageInfo packageInfoF = f();
        if (packageInfoF == null || (applicationInfo = packageInfoF.applicationInfo) == null || (a0VarA = a(applicationInfo.metaData)) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSetG = g(packageInfoF);
        hashSetG.add("");
        HashSet hashSetE = e(packageInfoF);
        hashSetE.add("");
        for (Map.Entry entry : a0VarA.a(hashSetE).entrySet()) {
            if (hashSetG.containsAll((Collection) entry.getValue())) {
                hashSet.add((String) entry.getKey());
            }
        }
        return hashSet;
    }

    @Nullable
    public final PackageInfo f() {
        try {
            return this.f46220a.getPackageManager().getPackageInfo(this.f46221b, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            f46219c.b("App is not found in PackageManager", new Object[0]);
            return null;
        }
    }
}
