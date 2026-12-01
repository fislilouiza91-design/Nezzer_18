package b11;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingmethod.v2.data.RenderData;
import com.taobao.android.ultron.common.model.IDMComponent;
import eg0.e;
import kotlin.jvm.internal.i;
import lt.d;
import lt.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class b extends d implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public e f5555a;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(@NotNull IDMComponent data) {
        i.f(data, "data");
        String containerType = data.getContainerType();
        i.e(containerType, "data.containerType");
        super(data, containerType, f.b(data), null, 8, null);
    }

    public final void N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079636483")) {
            iSurgeon.surgeon$dispatch("-1079636483", new Object[]{this});
        }
    }

    public final void O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1347967939")) {
            iSurgeon.surgeon$dispatch("1347967939", new Object[]{this});
        }
    }

    public final void P0(@Nullable RenderData.PageConfig pageConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "595675757")) {
            iSurgeon.surgeon$dispatch("595675757", new Object[]{this, pageConfig});
        }
    }

    @Override // eg0.e
    public final boolean dispatch(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057069915")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2057069915", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        e eVar = this.f5555a;
        if (eVar != null) {
            i.c(eVar);
            if (eVar.dispatch(event)) {
                return true;
            }
        }
        return handleEvent(event);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "564363525") ? (String) iSurgeon.surgeon$dispatch("564363525", new Object[]{this}) : getFloorName();
    }

    @Override // eg0.e
    public final boolean handleEvent(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265663737")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("265663737", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        return false;
    }

    @Override // eg0.e
    public final void setDispatchHandler(@NotNull e node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742031242")) {
            iSurgeon.surgeon$dispatch("-1742031242", new Object[]{this, node});
        } else {
            i.f(node, "node");
            this.f5555a = node;
        }
    }
}
