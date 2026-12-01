package wp0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class a extends d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent component) {
        super(component, null, null, null, 14, null);
        i.f(component, "component");
    }

    public void N0(boolean z12) {
        throw null;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "807787467") ? iSurgeon.surgeon$dispatch("807787467", new Object[]{this}) : getData();
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public final dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121265634")) {
            return (dt.d) iSurgeon.surgeon$dispatch("-1121265634", new Object[]{this});
        }
        return null;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "200359751") ? (String) iSurgeon.surgeon$dispatch("200359751", new Object[]{this}) : "";
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554126967")) {
            return (String) iSurgeon.surgeon$dispatch("-1554126967", new Object[]{this});
        }
        return getFloorType() + ':' + getFloorName() + ':' + getFloorVersion();
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-59026599")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-59026599", new Object[]{this})).booleanValue();
        }
        JSONObject containerInfo = getData().getContainerInfo();
        if (containerInfo == null) {
            return false;
        }
        return i.a(containerInfo.getBoolean("isSnapShot"), Boolean.TRUE);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933497861")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1933497861", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947658966")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("947658966", new Object[]{this, other})).booleanValue();
        }
        i.f(other, "other");
        if (sameFloor((IAncItemModel) other)) {
            d dVar = (d) other;
            if (i.a(getData().getData(), dVar.getData().getData()) && getData().getStatus() == dVar.getData().getStatus()) {
                return true;
            }
        }
        return false;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameItem(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-3446772")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-3446772", new Object[]{this, other})).booleanValue();
        }
        i.f(other, "other");
        return sameFloor((IAncItemModel) other) && i.a(getData().getId(), ((d) other).getData().getId());
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950235632")) {
            iSurgeon.surgeon$dispatch("950235632", new Object[]{this, dVar});
        }
    }
}
