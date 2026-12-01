package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import fz.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DaiCacheDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Set<b> f19291a;

    public DaiCacheDataSource() {
        Set<b> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        i.e(setSynchronizedSet, "synchronizedSet(LinkedHashSet())");
        this.f19291a = setSynchronizedSet;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467113477")) {
            iSurgeon.surgeon$dispatch("-1467113477", new Object[]{this});
            return;
        }
        synchronized (this.f19291a) {
            this.f19291a.clear();
            l lVar = l.f58020a;
        }
    }

    public final void b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902556653")) {
            iSurgeon.surgeon$dispatch("-902556653", new Object[]{this});
            return;
        }
        Set<b> set = this.f19291a;
        if (set.size() < 40) {
            return;
        }
        Iterator<T> it = set.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                b bVar = (b) next;
                int iB = bVar.b() + (bVar.a() * 10000);
                do {
                    Object next2 = it.next();
                    b bVar2 = (b) next2;
                    int iB2 = bVar2.b() + (bVar2.a() * 10000);
                    if (iB > iB2) {
                        next = next2;
                        iB = iB2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        b bVar3 = (b) obj;
        if (bVar3 != null) {
            set.remove(bVar3);
        }
    }

    @NotNull
    public final List<b> c() {
        List<b> listI0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156413235")) {
            return (List) iSurgeon.surgeon$dispatch("1156413235", new Object[]{this});
        }
        synchronized (this.f19291a) {
            listI0 = y.i0(this.f19291a);
        }
        return listI0;
    }

    public final void d(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572742214")) {
            iSurgeon.surgeon$dispatch("-1572742214", new Object[]{this, arrayList});
            return;
        }
        synchronized (this.f19291a) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    if (bVar.c().length() != 0) {
                        e(bVar.c());
                        b();
                        this.f19291a.add(bVar);
                    }
                }
                l lVar = l.f58020a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(@NotNull final String productId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125448035")) {
            iSurgeon.surgeon$dispatch("2125448035", new Object[]{this, productId});
            return;
        }
        i.f(productId, "productId");
        synchronized (this.f19291a) {
            Set<b> set = this.f19291a;
            kv1.l<b, Boolean> lVar = new kv1.l<b, Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.DaiCacheDataSource$removeByProductId$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kv1.l
                @NotNull
                public final Boolean invoke(@NotNull b it) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "688352707")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("688352707", new Object[]{this, it});
                    }
                    i.f(it, "it");
                    return Boolean.valueOf(i.a(it.c(), productId));
                }
            };
            i.f(set, "<this>");
            v.s(set, lVar, true);
        }
    }
}
