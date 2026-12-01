package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.play.core.splitinstall.internal.t0;
import com.google.android.play.core.splitinstall.internal.v0;
import com.google.android.play.core.splitinstall.internal.z0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z0 f46345c = new z0("SplitInstallService");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Intent f46346d = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    public final com.google.android.play.core.splitinstall.internal.f f46348b;

    public q(Context context, String str) {
        String strEncodeToString;
        this.f46347a = str;
        z0 z0Var = com.google.android.play.core.splitinstall.internal.k0.f46284a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                if (signatureArr == null || (signatureArr.length) == 0) {
                    com.google.android.play.core.splitinstall.internal.k0.f46284a.e("Phonesky package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
                    return;
                }
                for (Signature signature : signatureArr) {
                    byte[] byteArray = signature.toByteArray();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        messageDigest.update(byteArray);
                        strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                    } catch (NoSuchAlgorithmException unused) {
                        strEncodeToString = "";
                    }
                    if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strEncodeToString)) {
                        String str2 = Build.TAGS;
                        if ((!str2.contains("dev-keys") && !str2.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strEncodeToString)) {
                        }
                    }
                    Context applicationContext = context.getApplicationContext();
                    this.f46348b = new com.google.android.play.core.splitinstall.internal.f(applicationContext != null ? applicationContext : context, f46345c, f46346d);
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }

    public static Bundle a(t0 t0Var) {
        Bundle bundleC = c();
        ArrayList arrayList = new ArrayList();
        for (v0 v0Var : t0Var.f46304a) {
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", v0Var.a());
            bundle.putLong("event_timestamp", v0Var.b());
            arrayList.add(bundle);
        }
        bundleC.putParcelableArrayList("event_timestamps", new ArrayList<>(arrayList));
        return bundleC;
    }

    public static /* bridge */ /* synthetic */ ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 11004);
        return bundle;
    }

    public static xi1.b0 d() {
        f46345c.b("onError(%d)", -14);
        return xi1.j.d(new SplitInstallException(-14));
    }
}
