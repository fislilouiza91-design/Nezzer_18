package jt;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0016\u0018\u0000 \"2\u00020\u0001:\u0001#B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006$"}, d2 = {"Ljt/b;", "Lcom/aliexpress/anc/core/container/vm/n;", "Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;", AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "floorType", "floorName", "floorVersion", "<init>", "(Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ldt/a;", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "sameItem", "(Ldt/a;)Z", "sameContent", InitSecurityBridge.BLANK_STRING, "getData", "()Ljava/lang/Object;", "getUiTokenId", "()Ljava/lang/String;", "Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;", "()Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;", "Ljava/lang/String;", "getFloorType", "setFloorType", "(Ljava/lang/String;)V", "getFloorName", "setFloorName", "getFloorVersion", "setFloorVersion", "isSnapShot", "Z", "()Z", "Companion", "a", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class b extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String TAG = "GalaxyFloorViewModel";

    @NotNull
    private final IGalaxyComponent data;

    @NotNull
    private String floorName;

    @NotNull
    private String floorType;

    @NotNull
    private String floorVersion;
    private final boolean isSnapShot;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ b(IGalaxyComponent iGalaxyComponent, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        JSONObject engineInfo;
        if ((i & 2) != 0 && (str = iGalaxyComponent.getEngineType()) == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        str2 = (i & 4) != 0 ? ht.d.b(iGalaxyComponent) : str2;
        if ((i & 8) != 0 && ((engineInfo = iGalaxyComponent.getEngineInfo()) == null || (str3 = engineInfo.getString("version")) == null)) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        this(iGalaxyComponent, str, str2, str3);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public IGalaxyComponent getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "697357182") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("697357182", new Object[]{this}) : this.data;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "519061698") ? (String) iSurgeon.surgeon$dispatch("519061698", new Object[]{this}) : this.floorName;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892603919") ? (String) iSurgeon.surgeon$dispatch("-1892603919", new Object[]{this}) : this.floorType;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1500107575") ? (String) iSurgeon.surgeon$dispatch("1500107575", new Object[]{this}) : this.floorVersion;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2138171061")) {
            return (String) iSurgeon.surgeon$dispatch("-2138171061", new Object[]{this});
        }
        String key = getData().getKey();
        return key == null ? InitSecurityBridge.BLANK_STRING : key;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "184078293") ? ((Boolean) iSurgeon.surgeon$dispatch("184078293", new Object[]{this})).booleanValue() : this.isSnapShot;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameContent(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811549222")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-811549222", new Object[]{this, other})).booleanValue();
        }
        i.f(other, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        if (sameFloor((IAncItemModel) other)) {
            b bVar = (b) other;
            if (i.a(getData().getFields(), bVar.getData().getFields()) && getData().getStatus() == bVar.getData().getStatus()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameItem(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600096648")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1600096648", new Object[]{this, other})).booleanValue();
        }
        i.f(other, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return sameFloor((IAncItemModel) other) && i.a(getData().getId(), ((b) other).getData().getId());
    }

    public void setFloorName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240805876")) {
            iSurgeon.surgeon$dispatch("1240805876", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.floorName = str;
        }
    }

    public void setFloorType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-506384219")) {
            iSurgeon.surgeon$dispatch("-506384219", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.floorType = str;
        }
    }

    public void setFloorVersion(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343424377")) {
            iSurgeon.surgeon$dispatch("-343424377", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.floorVersion = str;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1839320903") ? iSurgeon.surgeon$dispatch("1839320903", new Object[]{this}) : getData();
    }

    public b(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        JSONObject engineInfo;
        Boolean bool;
        i.f(iGalaxyComponent, AHEWrapperView.DATA);
        i.f(str, "floorType");
        i.f(str2, "floorName");
        i.f(str3, "floorVersion");
        this.data = iGalaxyComponent;
        this.floorType = str;
        this.floorName = str2;
        this.floorVersion = str3;
        IGalaxyComponent data = getData();
        boolean zBooleanValue = false;
        if (data != null && (engineInfo = data.getEngineInfo()) != null && (bool = engineInfo.getBoolean("isSnapShot")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.isSnapShot = zBooleanValue;
    }
}
