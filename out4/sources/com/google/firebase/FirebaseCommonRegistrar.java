package com.google.firebase;

import android.content.Context;
import android.os.Build;
import android.taobao.windvane.jsbridge.api.b;
import android.taobao.windvane.jsbridge.api.c;
import com.aliexpress.app.init.tasks.m;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Qualified;
import com.google.firebase.components.a;
import com.google.firebase.components.j;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import dl1.d;
import dl1.f;
import dl1.g;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import mk1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<a<?>> getComponents() {
        String string;
        ArrayList arrayList = new ArrayList();
        a.C0038a c0038aA = a.a(g.class);
        c0038aA.a(new j(2, 0, d.class));
        c0038aA.f = new androidx.room.j();
        arrayList.add(c0038aA.b());
        Qualified qualified = new Qualified(Background.class, Executor.class);
        a.C0038a c0038a = new a.C0038a(com.google.firebase.heartbeatinfo.a.class, new Class[]{tk1.g.class, HeartBeatInfo.class});
        c0038a.a(j.a(Context.class));
        c0038a.a(j.a(e.class));
        c0038a.a(new j(2, 0, tk1.e.class));
        c0038a.a(new j(1, 1, g.class));
        c0038a.a(new j((Qualified<?>) qualified, 1, 0));
        c0038a.f = new m(qualified);
        arrayList.add(c0038a.b());
        arrayList.add(f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(f.a("fire-core", "20.3.3"));
        arrayList.add(f.a("device-name", a(Build.PRODUCT)));
        arrayList.add(f.a("device-model", a(Build.DEVICE)));
        arrayList.add(f.a("device-brand", a(Build.BRAND)));
        arrayList.add(f.b("android-target-sdk", new android.taobao.windvane.jsbridge.api.a()));
        arrayList.add(f.b("android-min-sdk", new b()));
        arrayList.add(f.b("android-platform", new c()));
        arrayList.add(f.b("android-installer", new android.taobao.windvane.jsbridge.api.d()));
        try {
            string = kotlin.d.e.toString();
        } catch (NoClassDefFoundError unused) {
            string = null;
        }
        if (string != null) {
            arrayList.add(f.a("kotlin", string));
        }
        return arrayList;
    }
}
