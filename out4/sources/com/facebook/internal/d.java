package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    @NotNull
    public static final String[] a;

    static {
        new d();
        a = new String[]{"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};
    }

    @JvmStatic
    @Nullable
    public static final String a() {
        if (!dh1.a.b(d.class)) {
            try {
                Context contextA = com.facebook.p.a();
                List<ResolveInfo> listQueryIntentServices = contextA.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                kotlin.jvm.internal.i.e(listQueryIntentServices, "context.packageManager.queryIntentServices(serviceIntent, 0)");
                String[] strArr = a;
                kotlin.jvm.internal.i.f(strArr, "<this>");
                HashSet hashSet = new HashSet(kotlin.collections.h0.a(strArr.length));
                kotlin.collections.o.y(strArr, hashSet);
                Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                while (it.hasNext()) {
                    ServiceInfo serviceInfo = it.next().serviceInfo;
                    if (serviceInfo != null && hashSet.contains(serviceInfo.packageName)) {
                        return serviceInfo.packageName;
                    }
                }
            } catch (Throwable th) {
                dh1.a.a(d.class, th);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            return kotlin.jvm.internal.i.l(com.facebook.p.a().getPackageName(), "fbconnect://cct.");
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final String c(@NotNull String str) {
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(str, "developerDefinedRedirectURI");
            int i = q0.a;
            if (q0.a(com.facebook.p.a(), str)) {
                return str;
            }
            return q0.a(com.facebook.p.a(), b()) ? b() : "";
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }
}
