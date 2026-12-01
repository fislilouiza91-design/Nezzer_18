package wj1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.measurement.internal.d6;
import com.google.android.play.core.splitinstall.f0;
import com.google.android.play.core.splitinstall.g0;
import com.google.android.play.core.splitinstall.internal.z0;
import com.google.android.play.core.splitinstall.internal.zzbh;
import com.google.android.play.core.splitinstall.l0;
import com.google.android.play.core.splitinstall.s;
import com.google.android.play.core.splitinstall.zzo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final AtomicReference e = new AtomicReference(null);
    public final f a;
    public final s b;

    @GuardedBy("emulatedSplits")
    public final HashSet c = new HashSet();
    public final b d;

    public a(Context context) {
        try {
            f fVar = new f(context);
            this.a = fVar;
            this.d = new b(fVar);
            this.b = new s(context);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new zzbh("Failed to initialize FileStorage", e2);
        }
    }

    public static void a(@NonNull AppCompatActivity appCompatActivity) {
        StrictMode.ThreadPolicy threadPolicy;
        a aVar = (a) e.get();
        if (aVar == null) {
            if (appCompatActivity.getApplicationContext() != null) {
                e(appCompatActivity.getApplicationContext(), false);
            }
            e(appCompatActivity, false);
            return;
        }
        b bVar = aVar.d;
        HashSet<String> hashSetB = aVar.b();
        synchronized (bVar) {
            try {
                threadPolicy = StrictMode.getThreadPolicy();
                try {
                    StrictMode.allowThreadDiskReads();
                    StrictMode.allowThreadDiskWrites();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                threadPolicy = null;
            }
            try {
                HashSet hashSet = new HashSet();
                for (String str : hashSetB) {
                    File file = new File(bVar.a.g(), "verified-splits");
                    f.e(file);
                    hashSet.add(f.d(file, String.valueOf(str).concat(".apk")));
                }
                bVar.a(appCompatActivity, hashSet);
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            } catch (Exception unused3) {
                if (threadPolicy != null) {
                }
            } catch (Throwable th) {
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th;
            }
        }
    }

    public static boolean e(final Context context, boolean z) {
        boolean z2;
        AtomicReference atomicReference = e;
        a aVar = new a(context);
        while (true) {
            if (!atomicReference.compareAndSet(null, aVar)) {
                if (atomicReference.get() != null && atomicReference.get() != null) {
                    z2 = false;
                    break;
                }
            } else {
                z2 = true;
                break;
            }
        }
        a aVar2 = (a) atomicReference.get();
        if (z2) {
            zzo.INSTANCE.zzb(new com.google.android.play.core.splitinstall.internal.i(context, e.a(), new com.google.android.play.core.splitinstall.internal.l(context, aVar2.a), aVar2.a));
            p pVar = new p(aVar2);
            AtomicReference atomicReference2 = f0.a;
            while (!atomicReference2.compareAndSet(null, pVar) && (atomicReference2.get() == null || atomicReference2.get() == null)) {
            }
            e.a().execute(new Runnable() { // from class: wj1.o
                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    AtomicReference atomicReference3 = a.e;
                    try {
                        l0 l0VarD = l0.d(context2);
                        synchronized (l0VarD) {
                            l0VarD.f = true;
                            l0VarD.c();
                        }
                    } catch (SecurityException unused) {
                    }
                }
            });
        }
        try {
            aVar2.d(context, z);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final HashSet b() {
        HashSet hashSet;
        synchronized (this.c) {
            hashSet = new HashSet(this.c);
        }
        return hashSet;
    }

    public final void c(HashSet hashSet) throws IOException {
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            f fVar = this.a;
            fVar.getClass();
            File file = new File(fVar.g(), "verified-splits");
            f.e(file);
            f.c(f.d(file, String.valueOf(str).concat(".apk")));
        }
        s sVar = this.b;
        sVar.getClass();
        synchronized (s.class) {
            sVar.a.getSharedPreferences("playcore_split_install_internal", 0).edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();
        }
    }

    @RequiresApi(21)
    public final synchronized void d(Context context, boolean z) throws IOException {
        int i = 1;
        synchronized (this) {
            try {
                if (z) {
                    this.a.b();
                } else {
                    e.a().execute(new d6(this, i));
                }
                String packageName = context.getPackageName();
                try {
                    String[] strArr = context.getPackageManager().getPackageInfo(packageName, 0).splitNames;
                    List<String> arrayList = strArr == null ? new ArrayList() : Arrays.asList(strArr);
                    HashSet<r> hashSetA = this.a.a();
                    Set setA = this.b.a();
                    HashSet hashSet = new HashSet();
                    Iterator it = hashSetA.iterator();
                    while (it.hasNext()) {
                        String strB = ((r) it.next()).b();
                        if (!arrayList.contains(strB)) {
                            z0 z0Var = g0.c;
                            if (setA.contains(strB.startsWith("config.") ? "" : strB.split("\\.config\\.", 2)[0])) {
                            }
                        }
                        hashSet.add(strB);
                        it.remove();
                    }
                    if (z) {
                        c(hashSet);
                    } else if (!hashSet.isEmpty()) {
                        e.a().execute(new q(this, hashSet));
                    }
                    HashSet hashSet2 = new HashSet();
                    Iterator it2 = hashSetA.iterator();
                    while (it2.hasNext()) {
                        String strB2 = ((r) it2.next()).b();
                        if (!g0.d(strB2)) {
                            hashSet2.add(strB2);
                        }
                    }
                    for (String str : arrayList) {
                        if (!g0.d(str)) {
                            hashSet2.add(str);
                        }
                    }
                    HashSet<r> hashSet3 = new HashSet(hashSetA.size());
                    for (r rVar : hashSetA) {
                        String strB3 = rVar.b();
                        z0 z0Var2 = g0.c;
                        if (!strB3.startsWith("config.")) {
                            String strB4 = rVar.b();
                            if (hashSet2.contains(strB4.startsWith("config.") ? "" : strB4.split("\\.config\\.", 2)[0])) {
                            }
                        }
                        hashSet3.add(rVar);
                    }
                    n nVar = new n(this.a);
                    com.google.android.play.core.splitinstall.internal.m mVarA = com.google.android.play.core.splitinstall.internal.o.a();
                    ClassLoader classLoader = context.getClassLoader();
                    ZipFile zipFile = null;
                    if (z) {
                        mVarA.b(classLoader, nVar.a());
                    } else {
                        Iterator it3 = hashSet3.iterator();
                        while (it3.hasNext()) {
                            r rVar2 = (r) it3.next();
                            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                            HashSet hashSet4 = new HashSet();
                            n.b(rVar2, new h(nVar, rVar2, hashSet4, atomicBoolean));
                            if (!atomicBoolean.get()) {
                                hashSet4 = null;
                            }
                            if (hashSet4 == null) {
                                it3.remove();
                            } else {
                                mVarA.b(classLoader, hashSet4);
                            }
                        }
                    }
                    HashSet hashSet5 = new HashSet();
                    for (r rVar3 : hashSet3) {
                        try {
                            ZipFile zipFile2 = new ZipFile(rVar3.a());
                            try {
                                ZipEntry entry = zipFile2.getEntry("classes.dex");
                                zipFile2.close();
                                if (entry != null) {
                                    f fVar = this.a;
                                    String strB5 = rVar3.b();
                                    fVar.getClass();
                                    File file = new File(fVar.g(), "dex");
                                    f.e(file);
                                    File fileD = f.d(file, strB5);
                                    f.e(fileD);
                                    if (!mVarA.a(classLoader, fileD, rVar3.a(), z)) {
                                        "split was not installed ".concat(rVar3.a().toString());
                                    }
                                }
                                hashSet5.add(rVar3.a());
                            } catch (IOException e2) {
                                e = e2;
                                zipFile = zipFile2;
                                if (zipFile != null) {
                                    try {
                                        zipFile.close();
                                    } catch (IOException e3) {
                                        try {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e3);
                                        } catch (Exception unused) {
                                        }
                                    }
                                }
                                throw e;
                            }
                        } catch (IOException e4) {
                            e = e4;
                        }
                    }
                    this.d.a(context, hashSet5);
                    HashSet hashSet6 = new HashSet();
                    for (r rVar4 : hashSet3) {
                        if (hashSet5.contains(rVar4.a())) {
                            hashSet6.add(rVar4.b());
                        }
                    }
                    synchronized (this.c) {
                        this.c.addAll(hashSet6);
                    }
                } catch (PackageManager.NameNotFoundException e5) {
                    throw new IOException("Cannot load data for application '" + packageName + "'", e5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
