package com.aliexpress.android.placeorder.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.tao.log.TLog;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class i extends jt.b implements e80.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final LinkedHashSet c = new LinkedHashSet();

    @Nullable
    public g a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@Nullable Throwable th) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-581191812")) {
                iSurgeon.surgeon$dispatch("-581191812", new Object[]{this, th});
                return;
            }
            try {
                TLog.loge("placeOrder", "bindError", th);
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            HashMap map = new HashMap();
            map.put("print", String.valueOf(th));
            ke.i.u("OrderBaseComponent_bindError", map);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent, null, null, null, 14, null);
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
    }

    public boolean G0(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887342318")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("887342318", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        return false;
    }

    @NotNull
    public Map<String, Object> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1445231127") ? (Map) iSurgeon.surgeon$dispatch("-1445231127", new Object[]{this}) : i0.e();
    }

    public final void O0(@NotNull e80.c cVar) {
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070577948")) {
            iSurgeon.surgeon$dispatch("-2070577948", new Object[]{this, cVar});
            return;
        }
        g gVar = this.a;
        if (gVar == null || (gVarB = gVar.b()) == null) {
            return;
        }
        gVarB.d(cVar);
    }

    public final void P0(@NotNull String str, @Nullable kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1197319398")) {
            iSurgeon.surgeon$dispatch("-1197319398", new Object[]{this, str, aVar});
            return;
        }
        getData().record();
        if (aVar != null) {
            aVar.invoke();
        }
        O0(new e80.c.a(new f90.a(getData(), str)));
    }

    public final void S0(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787108171")) {
            iSurgeon.surgeon$dispatch("1787108171", new Object[]{this, str, "Page_PlaceOrder", str3, null, map});
            return;
        }
        kotlin.jvm.internal.i.f(str3, "expName");
        LinkedHashSet linkedHashSet = c;
        if (linkedHashSet.contains(str)) {
            return;
        }
        ke.i.e("Page_PlaceOrder", str3, (String) null, map);
        linkedHashSet.add(str);
    }

    @Nullable
    public final g T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1501449415") ? (g) iSurgeon.surgeon$dispatch("-1501449415", new Object[]{this}) : this.a;
    }

    @Nullable
    public final d80.h U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778361927")) {
            return (d80.h) iSurgeon.surgeon$dispatch("1778361927", new Object[]{this});
        }
        g gVar = this.a;
        if (gVar != null) {
            return gVar.a();
        }
        return null;
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253291351")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1253291351", new Object[]{this})).booleanValue();
        }
        int iE = gt.a.e(getData().getData());
        return iE == 0 || iE == 3;
    }

    public void W0(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284401445")) {
            iSurgeon.surgeon$dispatch("-284401445", new Object[]{this, gVar});
        }
    }

    public final void X0(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-413678879")) {
            iSurgeon.surgeon$dispatch("-413678879", new Object[]{this, gVar});
        } else {
            this.a = gVar;
            W0(gVar);
        }
    }

    @NotNull
    public d80.c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1618317101") ? (d80.c) iSurgeon.surgeon$dispatch("1618317101", new Object[]{this}) : d80.c.b.a;
    }

    @NotNull
    public d80.c Z0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "384309737") ? (d80.c) iSurgeon.surgeon$dispatch("384309737", new Object[]{this, Boolean.valueOf(z)}) : Y0();
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963256041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-963256041", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return false;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "365852523")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("365852523", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return sameFloor((IAncItemModel) aVar) && kotlin.jvm.internal.i.a(lt.f.b(getData()), lt.f.b(((jt.b) aVar).getData()));
    }
}
