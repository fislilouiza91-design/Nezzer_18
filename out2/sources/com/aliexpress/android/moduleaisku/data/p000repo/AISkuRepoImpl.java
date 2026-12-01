package com.aliexpress.android.moduleaisku.data.p000repo;

import android.os.Handler;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.ui.h0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.p000repo.AISkuRepoImpl;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.task.task.BusinessResult;
import f70.b;
import f70.g;
import gg0.h;
import i70.d;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ug0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuRepoImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new a<com.aliexpress.service.task.task.async.a>() { // from class: com.aliexpress.android.moduleaisku.data.repo.AISkuRepoImpl$taskManager$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.aliexpress.service.task.task.async.a m779invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1724436601") ? (com.aliexpress.service.task.task.async.a) iSurgeon.surgeon$dispatch("-1724436601", new Object[]{this}) : new com.aliexpress.service.task.task.async.a();
        }
    });

    @NotNull
    public final Handler b = new Handler();
    public boolean c;
    public boolean d;

    public static void a(AISkuRepoImpl aISkuRepoImpl, com.aliexpress.w.library.page.bonus.source.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147692283")) {
            iSurgeon.surgeon$dispatch("-147692283", new Object[]{aISkuRepoImpl, aVar});
            return;
        }
        i.f(aISkuRepoImpl, "this$0");
        aISkuRepoImpl.c = true;
        if (aISkuRepoImpl.d) {
            return;
        }
        aVar.onBusinessResult(new BusinessResult(1));
    }

    public static void b(AISkuRepoImpl aISkuRepoImpl, com.aliexpress.w.library.page.bonus.source.a aVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-121084425")) {
            iSurgeon.surgeon$dispatch("-121084425", new Object[]{aISkuRepoImpl, aVar, businessResult});
            return;
        }
        i.f(aISkuRepoImpl, "this$0");
        aISkuRepoImpl.d = true;
        if (!aISkuRepoImpl.c) {
            aISkuRepoImpl.b.removeCallbacksAndMessages(null);
            aVar.onBusinessResult(businessResult);
        }
        ke.i.s((LinkedHashMap) null, businessResult);
    }

    public final void c(@Nullable Map map, @NotNull d dVar) {
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115913701")) {
            iSurgeon.surgeon$dispatch("115913701", new Object[]{this, map, dVar});
            return;
        }
        f70.f fVar = new f70.f("ultronSkuAdjust", "mtop.aliexpress.pdp.sku.adjust", "1.0", NetType.POST);
        fVar.putRequest("timeZone", j.f());
        String strN = ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING);
        if (!TextUtils.isEmpty(strN)) {
            fVar.putRequest("originalUrl", strN);
        }
        fVar.putRequest("isTrafficSessionValid", String.valueOf(h.c()));
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                if (entry.getValue() != null) {
                    fVar.putRequest((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        h(fVar, dVar);
    }

    public final void d(@NotNull String str, @NotNull final com.aliexpress.w.library.page.bonus.source.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247152155")) {
            iSurgeon.surgeon$dispatch("1247152155", new Object[]{this, str, 5000L, aVar});
            return;
        }
        i.f(str, "couponMetaList");
        b bVar = new b(str);
        this.c = false;
        this.d = false;
        h(bVar, new b61.b() { // from class: g70.a
            public final void onBusinessResult(BusinessResult businessResult) {
                AISkuRepoImpl.b(this.a, aVar, businessResult);
            }
        });
        Handler handler = this.b;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new h0(this, aVar, 2), 5000L);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103009035")) {
            iSurgeon.surgeon$dispatch("-1103009035", new Object[]{this});
        } else {
            this.b.removeCallbacksAndMessages(null);
        }
    }

    public final void f(@Nullable Map<String, String> map, @NotNull b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316000775")) {
            iSurgeon.surgeon$dispatch("-1316000775", new Object[]{this, map, bVar});
        } else {
            h(new g(map), bVar);
        }
    }

    public final void g(@Nullable Map map, @NotNull i70.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "474997981")) {
            iSurgeon.surgeon$dispatch("474997981", new Object[]{this, map, fVar});
        } else {
            h(new g(map), fVar);
        }
    }

    public final void h(va0.a<?> aVar, b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1198094239")) {
            iSurgeon.surgeon$dispatch("1198094239", new Object[]{this, aVar, bVar});
        } else {
            hc.f.d().k(aVar).j(true).h(bVar, true).f().u();
        }
    }
}
