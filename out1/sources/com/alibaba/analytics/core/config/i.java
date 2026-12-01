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
    public static i f8907d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8910c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f8908a = h0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<b>> f8909b = h0.a();

    public class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: com.alibaba.analytics.core.config.i$a$a, reason: collision with other inner class name */
        public class RunnableC0078a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Context f8912a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Intent f8913b;

            public RunnableC0078a(Context context, Intent intent) {
                this.f8912a = context;
                this.f8913b = intent;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Intent intent = this.f8913b;
                try {
                    String packageName = this.f8912a.getPackageName();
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
            RunnableC0078a runnableC0078a = new RunnableC0078a(context, intent);
            oVarB.getClass();
            ph.o.d(runnableC0078a);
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
            iVar.f8908a.put(str, str2);
            List<b> list = iVar.f8909b.get(str);
            if (list != null) {
                for (int i10 = 0; i10 < list.size(); i10++) {
                    list.get(i10).onChange(str2);
                }
            }
        }
    }

    public static i c() {
        if (f8907d == null) {
            synchronized (i.class) {
                try {
                    if (f8907d == null) {
                        f8907d = new i();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f8907d;
    }

    public final synchronized String b() {
        return this.f8908a.get("tpk_md5");
    }

    public final synchronized void d() {
        if (this.f8910c) {
            return;
        }
        try {
            Context context = fh.a.a().f13349a;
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
            this.f8910c = true;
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
            if (this.f8908a.containsKey(key)) {
                bVar.onChange(this.f8908a.get(key));
            }
            List<b> arrayList = this.f8909b.get(key) == null ? new ArrayList<>() : this.f8909b.get(key);
            if (!arrayList.contains(bVar)) {
                arrayList.add(bVar);
            }
            this.f8909b.put(key, arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
