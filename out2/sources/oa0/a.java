package oa0;

import androidx.lifecycle.e0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.channel.hybrid.model.HybridPageData;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import lt.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sa0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends BaseChannelGopPresenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<HybridPageData> m;

    @NotNull
    public final d n;
    public boolean o;
    public final String p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull com.aliexpress.component.ahe.ext.a aVar) {
        super(aVar);
        i.f(aVar, "extEngine");
        this.p = "HybridChannel";
        this.m = new e0<>();
        this.n = new d();
    }

    @NotNull
    public final qj0.d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1686533392") ? (qj0.d) iSurgeon.surgeon$dispatch("-1686533392", new Object[]{this}) : new b();
    }

    @NotNull
    public final List<e.c> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-851486258") ? (List) iSurgeon.surgeon$dispatch("-851486258", new Object[]{this}) : r.i(new c[]{new c()});
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1844093639") ? (String) iSurgeon.surgeon$dispatch("-1844093639", new Object[]{this}) : this.p;
    }

    @Nullable
    public final sb0.d f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1676169260") ? (sb0.d) iSurgeon.surgeon$dispatch("-1676169260", new Object[]{this}) : new c();
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1230391269") ? ((Boolean) iSurgeon.surgeon$dispatch("1230391269", new Object[]{this})).booleanValue() : this.o;
    }

    @Nullable
    public final JSONObject k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1729329896") ? (JSONObject) iSurgeon.surgeon$dispatch("1729329896", new Object[]{this}) : super.k();
    }

    public final void q(@NotNull lt.c cVar, boolean z) {
        Object next;
        AHETemplateItem aHETemplateItem;
        l lVar;
        AHETemplateItem aHETemplateItemPrevious;
        String str;
        Object next2;
        IDMComponent data;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899963443")) {
            iSurgeon.surgeon$dispatch("1899963443", new Object[]{this, cVar, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        l lVar2 = null;
        if (InstrumentAPI.support(iSurgeon2, "-690090402")) {
            iSurgeon2.surgeon$dispatch("-690090402", new Object[]{this, cVar});
        } else {
            try {
                Iterator<T> it = cVar.c().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((lt.d) next) instanceof sa0.c));
                lt.d dVar = (lt.d) next;
                List<AHETemplateItem> listA = cVar.a();
                if (listA != null) {
                    ListIterator<AHETemplateItem> listIterator = listA.listIterator(listA.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            aHETemplateItemPrevious = null;
                            break;
                        } else {
                            aHETemplateItemPrevious = listIterator.previous();
                            str = aHETemplateItemPrevious.name;
                            i.e(str, "it.name");
                        }
                    } while (!w.u(str, "ae_hybrid_nav_bar", false));
                    aHETemplateItem = aHETemplateItemPrevious;
                } else {
                    aHETemplateItem = null;
                }
                if (!this.o && dVar != null) {
                    this.o = true;
                }
                if (!(dVar instanceof sa0.c)) {
                    dVar = null;
                }
                sa0.c cVar2 = (sa0.c) dVar;
                if (cVar2 != null) {
                    this.n.b().m(new sa0.a.C0197a(cVar2, aHETemplateItem));
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1670398875")) {
            iSurgeon3.surgeon$dispatch("-1670398875", new Object[]{this, cVar, Boolean.valueOf(z)});
            return;
        }
        try {
            Iterator<T> it2 = cVar.c().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!(((lt.d) next2) instanceof la0.a));
            lt.d dVar2 = (lt.d) next2;
            String string = (dVar2 == null || (data = dVar2.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getString("adcUrl");
            com.aliexpress.service.utils.l.a("HybridChannelGopPresenter", "adcUrl = " + string, new Object[0]);
            if (string != null) {
                this.m.m(new HybridPageData(string, z));
                lVar2 = l.a;
            }
            Result.constructor-impl(lVar2);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @NotNull
    public final d v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1732944310") ? (d) iSurgeon.surgeon$dispatch("-1732944310", new Object[]{this}) : this.n;
    }

    @NotNull
    public final e0<HybridPageData> w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1555225140") ? (e0) iSurgeon.surgeon$dispatch("1555225140", new Object[]{this}) : this.m;
    }
}
