package xj1;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import com.google.android.gms.measurement.internal.h6;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.a0;
import com.google.android.play.core.splitinstall.g0;
import com.google.android.play.core.splitinstall.internal.j0;
import com.google.android.play.core.splitinstall.internal.l0;
import com.google.android.play.core.splitinstall.internal.y0;
import com.google.android.play.core.splitinstall.internal.zzbx;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.google.android.play.core.splitinstall.zzo;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements com.google.android.play.core.splitinstall.b {
    public static final long o = TimeUnit.SECONDS.toMillis(1);
    public static final /* synthetic */ int p = 0;
    public final Handler a;
    public final Context b;
    public final g0 c;
    public final l0 d;
    public final j0 e;
    public final y0 f;
    public final y0 g;
    public final ThreadPoolExecutor h;
    public final zzo i;
    public final File j;
    public final AtomicReference k;
    public final Set l;
    public final Set m;
    public final AtomicBoolean n;

    public a(Context context, @Nullable File file, g0 g0Var, l0 l0Var) {
        ThreadPoolExecutor threadPoolExecutorA = wj1.e.a();
        j0 j0Var = new j0(context);
        this.a = new Handler(Looper.getMainLooper());
        this.k = new AtomicReference();
        this.l = Collections.synchronizedSet(new HashSet());
        this.m = Collections.synchronizedSet(new HashSet());
        this.n = new AtomicBoolean(false);
        this.b = context;
        this.j = file;
        this.c = g0Var;
        this.d = l0Var;
        this.h = threadPoolExecutorA;
        this.e = j0Var;
        this.g = new y0();
        this.f = new y0();
        this.i = zzo.INSTANCE;
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final xi1.g<Void> a(final int i) {
        com.google.android.play.core.splitinstall.d dVar;
        boolean z;
        try {
            synchronized (this) {
                final com.google.android.play.core.splitinstall.d dVarJ = j();
                dVar = (com.google.android.play.core.splitinstall.d) zzbx.zzc(new Callable() { // from class: xj1.k
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws SplitInstallException {
                        int iH;
                        int i2 = a.p;
                        com.google.android.play.core.splitinstall.d dVar2 = dVarJ;
                        if (dVar2 != null) {
                            int iG = dVar2.g();
                            int i3 = i;
                            if (i3 == iG && ((iH = dVar2.h()) == 1 || iH == 2 || iH == 8 || iH == 9 || iH == 7)) {
                                return com.google.android.play.core.splitinstall.d.b(i3, 7, dVar2.c(), dVar2.a(), dVar2.i(), dVar2.e(), dVar2.d());
                            }
                        }
                        throw new SplitInstallException(-3);
                    }
                });
                AtomicReference atomicReference = this.k;
                while (true) {
                    if (atomicReference.compareAndSet(dVarJ, dVar)) {
                        z = true;
                    } else if (atomicReference.get() != dVarJ) {
                        z = false;
                    } else {
                        continue;
                    }
                    if (z) {
                        break;
                    }
                    if (atomicReference.get() != dVarJ) {
                        dVar = null;
                        break;
                    }
                }
            }
            if (dVar != null) {
                this.a.post(new e(this, dVar));
            }
            return xi1.j.e(null);
        } catch (zzbx e) {
            return xi1.j.d(e.zzb(SplitInstallException.class));
        }
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final boolean b(com.google.android.play.core.splitinstall.d dVar, FeatureLoadingActivity featureLoadingActivity, int i) throws IntentSender.SendIntentException {
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final xi1.g<List<com.google.android.play.core.splitinstall.d>> c() {
        com.google.android.play.core.splitinstall.d dVarJ = j();
        return xi1.j.e(dVarJ != null ? Collections.singletonList(dVarJ) : Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.util.ArrayList] */
    @Override // com.google.android.play.core.splitinstall.b
    public final xi1.g<Integer> d(final com.google.android.play.core.splitinstall.c cVar) {
        com.google.android.play.core.splitinstall.d dVar;
        Integer numA;
        int i;
        ?? SingletonList;
        try {
            synchronized (this) {
                final com.google.android.play.core.splitinstall.d dVarJ = j();
                dVar = (com.google.android.play.core.splitinstall.d) zzbx.zzc(new Callable() { // from class: xj1.j
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws SplitInstallException {
                        int iH;
                        int i2 = a.p;
                        com.google.android.play.core.splitinstall.d dVar2 = dVarJ;
                        if (dVar2 == null || (iH = dVar2.h()) == 0 || iH == 5 || iH == 6 || iH == 7) {
                            return com.google.android.play.core.splitinstall.d.b(dVar2 == null ? 1 : 1 + dVar2.g(), 1, 0, 0L, 0L, cVar.a, new ArrayList());
                        }
                        throw new SplitInstallException(-1);
                    }
                });
                AtomicReference atomicReference = this.k;
                while (true) {
                    if (atomicReference.compareAndSet(dVarJ, dVar)) {
                        break;
                    }
                    if (atomicReference.get() != dVarJ && atomicReference.get() != dVarJ) {
                        dVar = null;
                        break;
                    }
                }
            }
            if (dVar == null) {
                return h(-100);
            }
            int iG = dVar.g();
            final ArrayList arrayList = new ArrayList();
            Iterator it = cVar.b.iterator();
            while (it.hasNext()) {
                arrayList.add(((Locale) it.next()).getLanguage());
            }
            HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            File[] fileArrListFiles = this.j.listFiles(h.a);
            if (fileArrListFiles == null) {
                return h(-5);
            }
            char c = 0;
            int i2 = 0;
            long length = 0;
            while (i2 < fileArrListFiles.length) {
                File file = fileArrListFiles[i2];
                String strB = com.bumptech.glide.manager.f.b(file);
                String str = strB.split("\\.config\\.", 2)[c];
                hashSet.add(strB);
                if (cVar.a.contains(str)) {
                    String str2 = strB.split("\\.config\\.", 2)[c];
                    Configuration configuration = this.e.a.getResources().getConfiguration();
                    i = iG;
                    if (Build.VERSION.SDK_INT >= 24) {
                        LocaleList localeListA = androidx.appcompat.app.b.a(configuration);
                        SingletonList = new ArrayList(androidx.core.os.o.a(localeListA));
                        for (int i3 = 0; i3 < androidx.core.os.o.a(localeListA); i3++) {
                            SingletonList.add(j0.a(androidx.core.os.q.b(localeListA, i3)));
                        }
                    } else {
                        SingletonList = Collections.singletonList(j0.a(configuration.locale));
                    }
                    HashSet<String> hashSet2 = new HashSet((Collection) SingletonList);
                    HashMap mapA = i().a(Arrays.asList(str2));
                    HashSet hashSet3 = new HashSet();
                    Iterator it2 = mapA.values().iterator();
                    while (it2.hasNext()) {
                        hashSet3.addAll((Set) it2.next());
                    }
                    HashSet hashSet4 = new HashSet();
                    for (String str3 : hashSet2) {
                        if (str3.contains("_")) {
                            str3 = str3.split("_", -1)[0];
                        }
                        hashSet4.add(str3);
                        mapA = mapA;
                    }
                    HashMap map = mapA;
                    hashSet4.addAll(this.m);
                    hashSet4.addAll(arrayList);
                    HashSet hashSet5 = new HashSet();
                    for (Map.Entry entry : map.entrySet()) {
                        if (hashSet4.contains(entry.getKey())) {
                            hashSet5.addAll((Collection) entry.getValue());
                        }
                    }
                    if (!hashSet3.contains(strB) || hashSet5.contains(strB)) {
                        length += file.length();
                        arrayList2.add(file);
                        break;
                    }
                    i2++;
                    iG = i;
                    fileArrListFiles = fileArrListFiles;
                    c = 0;
                } else {
                    i = iG;
                    fileArrListFiles = fileArrListFiles;
                }
                ArrayList<Locale> arrayList3 = cVar.b;
                ArrayList arrayList4 = new ArrayList(this.l);
                arrayList4.addAll(Arrays.asList("", "base"));
                HashMap mapA2 = i().a(arrayList4);
                for (Locale locale : arrayList3) {
                    if (mapA2.containsKey(locale.getLanguage()) && ((Set) mapA2.get(locale.getLanguage())).contains(strB)) {
                        length += file.length();
                        arrayList2.add(file);
                        break;
                        break;
                    }
                }
                i2++;
                iG = i;
                fileArrListFiles = fileArrListFiles;
                c = 0;
            }
            int i4 = iG;
            hashSet.toString();
            String.valueOf(cVar.a);
            if (cVar.a.size() != 1 || (numA = (Integer) ((p) this.d.zza()).b().get(cVar.a.get(0))) == null) {
                numA = ((p) this.d.zza()).a();
            }
            if (numA != null) {
                return h(numA.intValue());
            }
            if (!hashSet.containsAll(new HashSet(cVar.a))) {
                return h(-2);
            }
            Long lValueOf = Long.valueOf(length);
            ArrayList arrayList5 = cVar.a;
            Integer numValueOf = Integer.valueOf(i4);
            l(1, 0, numValueOf, 0L, lValueOf, arrayList5, arrayList);
            this.h.execute(new Runnable() { // from class: xj1.i
                @Override // java.lang.Runnable
                public final void run() {
                    final a aVar = this.a;
                    aVar.getClass();
                    final ArrayList arrayList6 = new ArrayList();
                    final ArrayList arrayList7 = new ArrayList();
                    for (File file2 : arrayList2) {
                        String strB2 = com.bumptech.glide.manager.f.b(file2);
                        Uri uriFromFile = Uri.fromFile(file2);
                        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                        intent.setDataAndType(uriFromFile, aVar.b.getContentResolver().getType(uriFromFile));
                        intent.addFlags(1);
                        intent.putExtra("module_name", strB2.split("\\.config\\.", 2)[0]);
                        intent.putExtra("split_id", strB2);
                        arrayList6.add(intent);
                        arrayList7.add(com.bumptech.glide.manager.f.b(file2).split("\\.config\\.", 2)[0]);
                    }
                    com.google.android.play.core.splitinstall.d dVarJ2 = aVar.j();
                    if (dVarJ2 == null) {
                        return;
                    }
                    final long jI = dVarJ2.i();
                    final ArrayList arrayList8 = arrayList;
                    aVar.h.execute(new Runnable() { // from class: xj1.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = 0;
                            long jMin = 0;
                            while (true) {
                                a aVar2 = aVar;
                                long j = jI;
                                if (i5 >= 3) {
                                    aVar2.h.execute(new h6(j, arrayList6, arrayList7, arrayList8, aVar2));
                                    return;
                                }
                                aVar2.getClass();
                                jMin = Math.min(j, (j / 3) + jMin);
                                aVar2.l(2, 0, null, Long.valueOf(jMin), Long.valueOf(j), null, null);
                                SystemClock.sleep(a.o);
                                com.google.android.play.core.splitinstall.d dVarJ3 = aVar2.j();
                                if (dVarJ3.h() == 9 || dVarJ3.h() == 7 || dVarJ3.h() == 6) {
                                    return;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    });
                }
            });
            return xi1.j.e(numValueOf);
        } catch (zzbx e) {
            return h(((SplitInstallException) e.zzb(SplitInstallException.class)).getErrorCode());
        }
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final Set<String> e() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.c.b());
        hashSet.addAll(this.l);
        return hashSet;
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final void f(com.google.android.play.core.splitinstall.e eVar) {
        y0 y0Var = this.g;
        synchronized (y0Var) {
            y0Var.a.add(eVar);
        }
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final Set<String> g() {
        HashSet hashSet = new HashSet();
        g0 g0Var = this.c;
        if (g0Var.c() != null) {
            hashSet.addAll(g0Var.c());
        }
        hashSet.addAll(this.m);
        return hashSet;
    }

    public final b0 h(@SplitInstallErrorCode final int i) {
        k(new n() { // from class: xj1.l
            @Override // xj1.n
            public final com.google.android.play.core.splitinstall.d a(com.google.android.play.core.splitinstall.d dVar) {
                int i2 = a.p;
                if (dVar == null) {
                    return null;
                }
                return com.google.android.play.core.splitinstall.d.b(dVar.g(), 6, i, dVar.a(), dVar.i(), dVar.e(), dVar.d());
            }
        });
        return xi1.j.d(new SplitInstallException(i));
    }

    public final a0 i() {
        Context context = this.b;
        try {
            a0 a0VarA = this.c.a(context.getPackageManager().getPackageInfo(context.getPackageName(), 128).applicationInfo.metaData);
            if (a0VarA != null) {
                return a0VarA;
            }
            throw new IllegalStateException("Language information could not be found. Make sure you are using the target application context, not the tests context, and the app is built as a bundle.");
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalStateException("App is not found in PackageManager", e);
        }
    }

    @Nullable
    public final com.google.android.play.core.splitinstall.d j() {
        return (com.google.android.play.core.splitinstall.d) this.k.get();
    }

    @Nullable
    public final synchronized com.google.android.play.core.splitinstall.d k(n nVar) {
        com.google.android.play.core.splitinstall.d dVarJ = j();
        com.google.android.play.core.splitinstall.d dVarA = nVar.a(dVarJ);
        AtomicReference atomicReference = this.k;
        while (!atomicReference.compareAndSet(dVarJ, dVarA)) {
            if (atomicReference.get() != dVarJ && atomicReference.get() != dVarJ) {
                return null;
            }
        }
        return dVarA;
    }

    public final boolean l(final int i, final int i2, @Nullable final Integer num, @Nullable final Long l, @Nullable final Long l2, @Nullable final ArrayList arrayList, @Nullable final ArrayList arrayList2) {
        com.google.android.play.core.splitinstall.d dVarK = k(new n() { // from class: xj1.f
            @Override // xj1.n
            public final com.google.android.play.core.splitinstall.d a(com.google.android.play.core.splitinstall.d dVar) {
                int i3 = a.p;
                if (dVar == null) {
                    dVar = com.google.android.play.core.splitinstall.d.b(0, 0, 0, 0L, 0L, new ArrayList(), new ArrayList());
                }
                Integer num2 = num;
                int iG = num2 == null ? dVar.g() : num2.intValue();
                Long l3 = l;
                long jA = l3 == null ? dVar.a() : l3.longValue();
                Long l4 = l2;
                long jI = l4 == null ? dVar.i() : l4.longValue();
                ArrayList arrayListE = arrayList;
                if (arrayListE == null) {
                    arrayListE = dVar.e();
                }
                ArrayList arrayList3 = arrayListE;
                ArrayList arrayListD = arrayList2;
                if (arrayListD == null) {
                    arrayListD = dVar.d();
                }
                return com.google.android.play.core.splitinstall.d.b(iG, i, i2, jA, jI, arrayList3, arrayListD);
            }
        });
        if (dVarK == null) {
            return false;
        }
        this.a.post(new e(this, dVarK));
        return true;
    }
}
