package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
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

    @NotNull
    public final Set<b> a;

    public DaiCacheDataSource() {
        Set<b> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        i.e(setSynchronizedSet, "synchronizedSet(LinkedHashSet())");
        this.a = setSynchronizedSet;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467113477")) {
            iSurgeon.surgeon$dispatch("-1467113477", new Object[]{this});
            return;
        }
        synchronized (this.a) {
            this.a.clear();
            l lVar = l.a;
        }
    }

    public final void b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902556653")) {
            iSurgeon.surgeon$dispatch("-902556653", new Object[]{this});
            return;
        }
        Set<b> set = this.a;
        if (set.size() < 40) {
            return;
        }
        Iterator<T> it = set.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                b bVar = (b) next;
                int iB = bVar.b() + (bVar.a() * SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL);
                do {
                    Object next2 = it.next();
                    b bVar2 = (b) next2;
                    int iB2 = bVar2.b() + (bVar2.a() * SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL);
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
        synchronized (this.a) {
            listI0 = y.i0(this.a);
        }
        return listI0;
    }

    public final void d(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572742214")) {
            iSurgeon.surgeon$dispatch("-1572742214", new Object[]{this, arrayList});
            return;
        }
        synchronized (this.a) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    if (bVar.c().length() != 0) {
                        e(bVar.c());
                        b();
                        this.a.add(bVar);
                    }
                }
                l lVar = l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(@NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125448035")) {
            iSurgeon.surgeon$dispatch("2125448035", new Object[]{this, str});
            return;
        }
        i.f(str, "productId");
        synchronized (this.a) {
            Set<b> set = this.a;
            kv1.l<b, Boolean> lVar = new kv1.l<b, Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.DaiCacheDataSource$removeByProductId$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                public final Boolean invoke(@NotNull b bVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "688352707")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("688352707", new Object[]{this, bVar});
                    }
                    i.f(bVar, "it");
                    return Boolean.valueOf(i.a(bVar.c(), str));
                }
            };
            i.f(set, "<this>");
            v.s(set, lVar, true);
        }
    }
}
