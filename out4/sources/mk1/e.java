package mk1;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.a0;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.h;
import com.google.firebase.components.l;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import ei1.j;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static final Object j = new Object();

    @GuardedBy("LOCK")
    public static final androidx.collection.a k = new androidx.collection.a();
    public final Context a;
    public final String b;
    public final f c;
    public final h d;
    public final l<cl1.a> g;
    public final wk1.a<com.google.firebase.heartbeatinfo.a> h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();

    @KeepForSdk
    public interface a {
        @KeepForSdk
        void a(boolean z);
    }

    @TargetApi(14)
    public static class b implements com.google.android.gms.common.api.internal.c.a {
        public static final AtomicReference<b> a = new AtomicReference<>();

        @Override // com.google.android.gms.common.api.internal.c.a
        public final void a(boolean z) {
            synchronized (e.j) {
                try {
                    for (e eVar : new ArrayList(e.k.values())) {
                        if (eVar.e.get()) {
                            Iterator it = eVar.i.iterator();
                            while (it.hasNext()) {
                                ((a) it.next()).a(z);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @TargetApi(24)
    public static class c extends BroadcastReceiver {
        public static final AtomicReference<c> b = new AtomicReference<>();
        public final Context a;

        public c(Context context) {
            this.a = context;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (e.j) {
                try {
                    Iterator it = e.k.values().iterator();
                    while (it.hasNext()) {
                        ((e) it.next()).e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.a.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    public e(final Context context, String str, f fVar) {
        ?? arrayList;
        new CopyOnWriteArrayList();
        this.a = context;
        com.google.android.gms.common.internal.g.e(str);
        this.b = str;
        this.c = fVar;
        g startupTime = FirebaseInitProvider.getStartupTime();
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Objects.toString(ComponentDiscoveryService.class);
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        for (final String str3 : arrayList) {
            arrayList2.add(new wk1.a() { // from class: com.google.firebase.components.c
                @Override // wk1.a
                public final Object get() {
                    String str4 = str3;
                    try {
                        Class<?> cls = Class.forName(str4);
                        if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                            return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        }
                        throw new InvalidRegistrarException("Class " + str4 + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                    } catch (ClassNotFoundException unused2) {
                        return null;
                    } catch (IllegalAccessException e) {
                        throw new InvalidRegistrarException(android.taobao.windvane.extra.uc.i.b("Could not instantiate ", str4, "."), e);
                    } catch (InstantiationException e2) {
                        throw new InvalidRegistrarException(android.taobao.windvane.extra.uc.i.b("Could not instantiate ", str4, "."), e2);
                    } catch (NoSuchMethodException e3) {
                        throw new InvalidRegistrarException(android.taobao.windvane.embed.a.c("Could not instantiate ", str4), e3);
                    } catch (InvocationTargetException e4) {
                        throw new InvalidRegistrarException(android.taobao.windvane.embed.a.c("Could not instantiate ", str4), e4);
                    }
                }
            });
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        UiExecutor uiExecutor = UiExecutor.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        final FirebaseCommonRegistrar firebaseCommonRegistrar = new FirebaseCommonRegistrar();
        arrayList3.add(new wk1.a() { // from class: com.google.firebase.components.g
            @Override // wk1.a
            public final Object get() {
                return firebaseCommonRegistrar;
            }
        });
        final ExecutorsRegistrar executorsRegistrar = new ExecutorsRegistrar();
        arrayList3.add(new wk1.a() { // from class: com.google.firebase.components.g
            @Override // wk1.a
            public final Object get() {
                return executorsRegistrar;
            }
        });
        arrayList4.add(com.google.firebase.components.a.b(context, Context.class, new Class[0]));
        arrayList4.add(com.google.firebase.components.a.b(this, e.class, new Class[0]));
        arrayList4.add(com.google.firebase.components.a.b(fVar, f.class, new Class[0]));
        el1.b bVar = new el1.b();
        if ((Build.VERSION.SDK_INT >= 24 ? a0.a(context) : true) && FirebaseInitProvider.isCurrentlyInitializing()) {
            arrayList4.add(com.google.firebase.components.a.b(startupTime, g.class, new Class[0]));
        }
        h hVar = new h(uiExecutor, arrayList3, arrayList4, bVar);
        this.d = hVar;
        Trace.endSection();
        this.g = new l<>(new wk1.a() { // from class: mk1.c
            @Override // wk1.a
            public final Object get() {
                e eVar = this.a;
                return new cl1.a(context, eVar.d(), (sk1.c) eVar.d.a(sk1.c.class));
            }
        });
        this.h = hVar.e(com.google.firebase.heartbeatinfo.a.class);
        a aVar = new a() { // from class: mk1.d
            @Override // mk1.e.a
            public final void a(boolean z) {
                e eVar = this.a;
                if (z) {
                    eVar.getClass();
                } else {
                    eVar.h.get().c();
                }
            }
        };
        a();
        if (this.e.get() && com.google.android.gms.common.api.internal.c.e.a.get()) {
            aVar.a(true);
        }
        this.i.add(aVar);
        Trace.endSection();
    }

    @NonNull
    public static e c() {
        e eVar;
        synchronized (j) {
            try {
                eVar = (e) k.get("[DEFAULT]");
                if (eVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + j.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                eVar.h.get().c();
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @NonNull
    public static e f(@NonNull Context context, @NonNull f fVar) {
        e eVar;
        AtomicReference<b> atomicReference = b.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference<b> atomicReference2 = b.a;
            if (atomicReference2.get() == null) {
                b bVar = new b();
                do {
                    if (atomicReference2.compareAndSet(null, bVar)) {
                        com.google.android.gms.common.api.internal.c.b(application);
                        com.google.android.gms.common.api.internal.c.e.a(bVar);
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (j) {
            androidx.collection.a aVar = k;
            com.google.android.gms.common.internal.g.k("FirebaseApp name [DEFAULT] already exists!", !aVar.containsKey("[DEFAULT]"));
            com.google.android.gms.common.internal.g.j(context, "Application context cannot be null.");
            eVar = new e(context, "[DEFAULT]", fVar);
            aVar.put("[DEFAULT]", eVar);
        }
        eVar.e();
        return eVar;
    }

    @Nullable
    public static void g(@NonNull Context context) {
        synchronized (j) {
            try {
                if (k.containsKey("[DEFAULT]")) {
                    c();
                    return;
                }
                f fVarA = f.a(context);
                if (fVarA == null) {
                    return;
                }
                f(context, fVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        com.google.android.gms.common.internal.g.k("FirebaseApp was deleted", !this.f.get());
    }

    @KeepForSdk
    public final <T> T b(Class<T> cls) {
        a();
        return (T) this.d.a(cls);
    }

    @KeepForSdk
    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(ei1.a.a(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(ei1.a.a(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        HashMap map;
        if (!(Build.VERSION.SDK_INT >= 24 ? a0.a(this.a) : true)) {
            a();
            Context context = this.a;
            AtomicReference<c> atomicReference = c.b;
            if (atomicReference.get() == null) {
                c cVar = new c(context);
                while (!atomicReference.compareAndSet(null, cVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        a();
        h hVar = this.d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.b);
        AtomicReference<Boolean> atomicReference2 = hVar.e;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                this.h.get().c();
            }
        }
        synchronized (hVar) {
            map = new HashMap(hVar.a);
        }
        hVar.f(map, zEquals);
        this.h.get().c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        eVar.a();
        return this.b.equals(eVar.b);
    }

    @KeepForSdk
    public final boolean h() {
        boolean z;
        a();
        cl1.a aVar = this.g.get();
        synchronized (aVar) {
            z = aVar.b;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        com.google.android.gms.common.internal.f.a aVar = new com.google.android.gms.common.internal.f.a(this);
        aVar.a(AuthenticationTokenClaims.JSON_KEY_NAME, this.b);
        aVar.a("options", this.c);
        return aVar.toString();
    }
}
