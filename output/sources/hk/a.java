package hk;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends lt.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(IDMComponent iDMComponent) {
        String containerType = iDMComponent.getContainerType();
        kotlin.jvm.internal.i.e(containerType, "data.containerType");
        String strB = lt.f.b(iDMComponent);
        JSONObject containerInfo = iDMComponent.getContainerInfo();
        String string = containerInfo != null ? containerInfo.getString("version") : null;
        this(iDMComponent, containerType, strB, string == null ? "" : string);
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "181691874") ? iSurgeon.surgeon$dispatch("181691874", new Object[]{this}) : getData();
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107788747")) {
            return (dt.d) iSurgeon.surgeon$dispatch("-107788747", new Object[]{this});
        }
        return null;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1376283536") ? (String) iSurgeon.surgeon$dispatch("1376283536", new Object[]{this}) : "";
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "539772000") ? (String) iSurgeon.surgeon$dispatch("539772000", new Object[]{this}) : super.getViewTypeId();
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502691760")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1502691760", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371779502")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-371779502", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameContent(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959310881")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-959310881", new Object[]{this, other})).booleanValue();
        }
        kotlin.jvm.internal.i.f(other, "other");
        if (sameFloor((IAncItemModel) other)) {
            lt.d dVar = (lt.d) other;
            if (kotlin.jvm.internal.i.a(getData().getFields(), dVar.getData().getFields()) && getData().getStatus() == dVar.getData().getStatus()) {
                return true;
            }
        }
        return false;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameItem(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-254510685")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-254510685", new Object[]{this, other})).booleanValue();
        }
        kotlin.jvm.internal.i.f(other, "other");
        return sameFloor((IAncItemModel) other) && kotlin.jvm.internal.i.a(getData().getId(), ((lt.d) other).getData().getId());
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991719239")) {
            iSurgeon.surgeon$dispatch("-1991719239", new Object[]{this, dVar});
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent data, @NotNull String str, @NotNull String floorName, @NotNull String str2) {
        super(data, str, floorName, str2);
        kotlin.jvm.internal.i.f(data, "data");
        kotlin.jvm.internal.i.f(floorName, "floorName");
    }
}
