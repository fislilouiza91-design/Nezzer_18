package com.alibaba.aliexpress.featuremanager;

import com.aliexpress.app.AEApp;
import com.google.android.play.core.splitinstall.internal.i0;
import com.google.android.play.core.splitinstall.internal.zzbl;
import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t implements com.google.android.play.core.splitinstall.internal.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f7700a = 10;

    public static void a() {
        String strG = tg0.e.q().g();
        p.a aVar = p.f7672n;
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        kotlin.jvm.internal.i.e(aEApp, "getContext()");
        Set setE = aVar.a(aEApp).g().e();
        kotlin.jvm.internal.i.e(setE, "installManager.installedModules");
        if (kotlin.jvm.internal.i.a(strG, "KR") && !setE.contains("koreaOnly")) {
            s.b bVar = new s.b();
            bVar.a("koreaOnly");
            s sVar = new s(bVar);
            AEApp aEApp2 = com.aidc.immortal.a.f6247a;
            kotlin.jvm.internal.i.e(aEApp2, "getContext()");
            aVar.a(aEApp2).d(sVar);
        }
        if (kotlin.jvm.internal.i.a(strG, "JP") && !setE.contains("japanOnly")) {
            s.b bVar2 = new s.b();
            bVar2.a("japanOnly");
            s sVar2 = new s(bVar2);
            AEApp aEApp3 = com.aidc.immortal.a.f6247a;
            kotlin.jvm.internal.i.e(aEApp3, "getContext()");
            aVar.a(aEApp3).d(sVar2);
        }
        if ((kotlin.jvm.internal.i.a(strG, "GB") || kotlin.jvm.internal.i.a(strG, "UK")) && !setE.contains("oidcOnly")) {
            s.b bVar3 = new s.b();
            bVar3.a("oidcOnly");
            s sVar3 = new s(bVar3);
            AEApp aEApp4 = com.aidc.immortal.a.f6247a;
            kotlin.jvm.internal.i.e(aEApp4, "getContext()");
            aVar.a(aEApp4).d(sVar3);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.android.play.core.splitinstall.internal.zzbl */
    public boolean b(Object obj, File file, File file2) throws zzbl {
        try {
            Class<?> cls = Class.forName("dalvik.system.DexFile");
            try {
                return !((Boolean) Boolean.class.cast(i0.i(cls, "isDexOptNeeded", new Class[]{String.class}).invoke(null, file.getPath()))).booleanValue();
            } catch (Exception e10) {
                throw new zzbl("Failed to invoke static method isDexOptNeeded on type " + cls, e10);
            }
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
