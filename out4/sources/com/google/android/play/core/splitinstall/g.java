package com.google.android.play.core.splitinstall;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import com.google.android.play.core.splitinstall.internal.t0;
import com.google.android.play.core.splitinstall.internal.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements b {
    public final q a;
    public final l0 b;
    public final g0 c;
    public final s d;
    public final Handler e = new Handler(Looper.getMainLooper());

    public g(q qVar, l0 l0Var, g0 g0Var, s sVar) {
        this.a = qVar;
        this.b = l0Var;
        this.c = g0Var;
        this.d = sVar;
    }

    public static ArrayList h(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Locale) it.next()).toLanguageTag());
        }
        return arrayList2;
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final xi1.g<Void> a(int i) {
        q qVar = this.a;
        com.google.android.play.core.splitinstall.internal.f fVar = qVar.b;
        if (fVar == null) {
            return q.d();
        }
        q.c.d("cancelInstall(%d)", Integer.valueOf(i));
        xi1.h hVar = new xi1.h();
        fVar.c(new p(qVar, hVar, i, hVar), hVar);
        return hVar.a;
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final boolean b(d dVar, FeatureLoadingActivity featureLoadingActivity, int i) throws IntentSender.SendIntentException {
        if (dVar.h() != 8 || dVar.f() == null) {
            return false;
        }
        featureLoadingActivity.startIntentSenderForResult(dVar.f().getIntentSender(), i, (Intent) null, 0, 0, 0);
        return true;
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final xi1.g<List<d>> c() {
        q qVar = this.a;
        com.google.android.play.core.splitinstall.internal.f fVar = qVar.b;
        if (fVar == null) {
            return q.d();
        }
        q.c.d("getSessionStates", new Object[0]);
        xi1.h hVar = new xi1.h();
        fVar.c(new o(qVar, hVar, hVar), hVar);
        return hVar.a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    @Override // com.google.android.play.core.splitinstall.b
    public final xi1.g<Integer> d(c cVar) {
        HashSet hashSetC;
        t0 t0Var = new t0();
        t0Var.a.add(new u0(1, System.currentTimeMillis()));
        cVar.b.isEmpty();
        ArrayList arrayList = cVar.b;
        if (!arrayList.isEmpty() && (hashSetC = this.c.c()) != null) {
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(((Locale) it.next()).getLanguage());
            }
            if (hashSetC.containsAll(hashSet)) {
                if (this.c.b().containsAll(cVar.a) && Collections.disjoint(cVar.a, this.d.a())) {
                    this.e.post(new m0(this, cVar));
                    return xi1.j.e(0);
                }
            }
        } else if (this.c.b().containsAll(cVar.a)) {
            this.e.post(new m0(this, cVar));
            return xi1.j.e(0);
        }
        s sVar = this.d;
        ArrayList arrayList2 = cVar.a;
        sVar.getClass();
        synchronized (s.class) {
            Set<String> setA = sVar.a();
            HashSet hashSet2 = new HashSet();
            boolean z = false;
            for (String str : setA) {
                if (arrayList2.contains(str)) {
                    z = true;
                } else {
                    hashSet2.add(str);
                }
            }
            if (z) {
                try {
                    sVar.a.getSharedPreferences("playcore_split_install_internal", 0).edit().putStringSet("modules_to_uninstall_if_emulated", hashSet2).apply();
                } catch (Exception unused) {
                }
            }
        }
        q qVar = this.a;
        ArrayList arrayList3 = cVar.a;
        ArrayList arrayListH = h(cVar.b);
        com.google.android.play.core.splitinstall.internal.f fVar = qVar.b;
        if (fVar == null) {
            return q.d();
        }
        q.c.d("startInstall(%s,%s)", arrayList3, arrayListH);
        xi1.h hVar = new xi1.h();
        fVar.c(new n(qVar, hVar, arrayList3, arrayListH, t0Var, hVar), hVar);
        return hVar.a;
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final Set<String> e() {
        return this.c.b();
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final synchronized void f(e eVar) {
        this.b.a(eVar);
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final Set<String> g() {
        HashSet hashSetC = this.c.c();
        return hashSetC == null ? Collections.EMPTY_SET : hashSetC;
    }
}
