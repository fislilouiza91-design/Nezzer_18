package com.alibaba.analytics.core.config;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.h0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static i f11014d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11017c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f11015a = h0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<b>> f11016b = h0.a();

    public class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: com.alibaba.analytics.core.config.i$a$a, reason: collision with other inner class name */
        public class RunnableC0118a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Context f11019a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Intent f11020b;

            public RunnableC0118a(Context context, Intent intent) {
                this.f11019a = context;
                this.f11020b = intent;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Intent intent = this.f11020b;
                try {
                    String packageName = this.f11019a.getPackageName();
                    if (TextUtils.isEmpty(packageName)) {
                        return;
                    }
                    String str = intent.getPackage();
                    if (!TextUtils.isEmpty(str) && packageName.equalsIgnoreCase(str)) {
                        i.a(i.this, intent.getStringExtra("key"), intent.getStringExtra("value"));
                    }
                } catch (Throwable th2) {
                    ph.e.h("UTClientConfigMgr", th2, new Object[0]);
                }
            }
        }

        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            ph.o oVarB = ph.o.b();
            RunnableC0118a runnableC0118a = new RunnableC0118a(context, intent);
            oVarB.getClass();
            ph.o.d(runnableC0118a);
        }
    }

    public interface b {
        String getKey();

        void onChange(String str);
    }

    public static void a(i iVar, String str, String str2) {
        synchronized (iVar) {
            ph.e.f("UTClientConfigMgr", "dispatchConfig key", str, "value", str2);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            iVar.f11015a.put(str, str2);
            List<b> list = iVar.f11016b.get(str);
            if (list != null) {
                for (int i12 = 0; i12 < list.size(); i12++) {
                    list.get(i12).onChange(str2);
                }
            }
        }
    }

    public static i c() {
        if (f11014d == null) {
            synchronized (i.class) {
                try {
                    if (f11014d == null) {
                        f11014d = new i();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f11014d;
    }

    public final synchronized String b() {
        return this.f11015a.get("tpk_md5");
    }

    public final synchronized void d() {
        if (this.f11017c) {
            return;
        }
        try {
            Context context = fh.a.a().f52801a;
            if (context == null) {
                return;
            }
            a aVar = new a();
            IntentFilter intentFilter = new IntentFilter("com.alibaba.analytics.config.change");
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(aVar, intentFilter, 4);
            } else {
                context.registerReceiver(aVar, intentFilter);
            }
            this.f11017c = true;
            ph.e.f("UTClientConfigMgr", "registerReceiver");
        } catch (Throwable th2) {
            ph.e.l("UTClientConfigMgr", th2, new Object[0]);
        }
    }

    public final synchronized void e(b bVar) {
        try {
            if (ph.m.e(bVar.getKey())) {
                return;
            }
            String key = bVar.getKey();
            if (this.f11015a.containsKey(key)) {
                bVar.onChange(this.f11015a.get(key));
            }
            List<b> arrayList = this.f11016b.get(key) == null ? new ArrayList<>() : this.f11016b.get(key);
            if (!arrayList.contains(bVar)) {
                arrayList.add(bVar);
            }
            this.f11016b.put(key, arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
