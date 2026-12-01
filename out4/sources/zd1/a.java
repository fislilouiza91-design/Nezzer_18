package zd1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.base.c;
import com.aliexpress.w.library.page.base.d;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.common.model.IDMComponent;
import eg0.e;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a extends hk.a implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IDMComponent a;

    @Nullable
    public d b;

    @NotNull
    public final c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        i.f(iDMComponent, Constants.KEY_MODEL);
        this.a = iDMComponent;
        this.c = new c();
    }

    @Nullable
    public final d N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1257119640") ? (d) iSurgeon.surgeon$dispatch("-1257119640", new Object[]{this}) : this.b;
    }

    public final void O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531083841")) {
            iSurgeon.surgeon$dispatch("531083841", new Object[]{this});
        }
    }

    public final void P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232994553")) {
            iSurgeon.surgeon$dispatch("-1232994553", new Object[]{this});
        }
    }

    public final void S0(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "571188884")) {
            iSurgeon.surgeon$dispatch("571188884", new Object[]{this, dVar});
        } else {
            this.b = dVar;
        }
    }

    public final boolean dispatch(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921116959")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1921116959", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        return this.c.dispatch(aVar);
    }

    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "12988035") ? iSurgeon.surgeon$dispatch("12988035", new Object[]{this}) : getData();
    }

    @Nullable
    public final dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693300010")) {
            return (dt.d) iSurgeon.surgeon$dispatch("-1693300010", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-961552497") ? (String) iSurgeon.surgeon$dispatch("-961552497", new Object[]{this}) : "";
    }

    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1081299009") ? (String) iSurgeon.surgeon$dispatch("1081299009", new Object[]{this}) : super.getViewTypeId();
    }

    public final boolean handleEvent(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286015805")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("286015805", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        return this.c.handleEvent(aVar);
    }

    public final boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352812561")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1352812561", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521658701")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-521658701", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1426098402")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1426098402", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        return false;
    }

    public final void setDispatchHandler(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059205818")) {
            iSurgeon.surgeon$dispatch("2059205818", new Object[]{this, eVar});
        } else {
            i.f(eVar, "node");
            this.c.setDispatchHandler(eVar);
        }
    }

    public final void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397039160")) {
            iSurgeon.surgeon$dispatch("397039160", new Object[]{this, dVar});
        }
    }
}
