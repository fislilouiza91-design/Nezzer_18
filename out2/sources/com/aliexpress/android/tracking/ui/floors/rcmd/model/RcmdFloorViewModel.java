package com.aliexpress.android.tracking.ui.floors.rcmd.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import lt.d;
import lt.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/tracking/ui/floors/rcmd/model/RcmdFloorViewModel;", "Llt/d;", "Lcom/taobao/android/ultron/common/model/IDMComponent;", AHEWrapperView.DATA, "<init>", "(Lcom/taobao/android/ultron/common/model/IDMComponent;)V", InitSecurityBridge.BLANK_STRING, "getViewTypeId", "()Ljava/lang/String;", "viewTypeId", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RcmdFloorViewModel extends d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Illegal instructions before constructor call */
    public RcmdFloorViewModel(@NotNull IDMComponent iDMComponent) {
        i.f(iDMComponent, AHEWrapperView.DATA);
        String containerType = iDMComponent.getContainerType();
        i.e(containerType, "data.containerType");
        super(iDMComponent, containerType, f.b(iDMComponent), null, 8, null);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1305591115") ? (String) iSurgeon.surgeon$dispatch("-1305591115", new Object[]{this}) : getFloorName();
    }
}
