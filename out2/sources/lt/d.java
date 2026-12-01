package lt;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0016\u0018\u0000 \"2\u00020\u0001:\u0001#B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006$"}, d2 = {"Llt/d;", "Lcom/aliexpress/anc/core/container/vm/n;", "Lcom/taobao/android/ultron/common/model/IDMComponent;", AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "floorType", "floorName", "floorVersion", "<init>", "(Lcom/taobao/android/ultron/common/model/IDMComponent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ldt/a;", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "sameItem", "(Ldt/a;)Z", "sameContent", InitSecurityBridge.BLANK_STRING, "getData", "()Ljava/lang/Object;", "getUiTokenId", "()Ljava/lang/String;", "Lcom/taobao/android/ultron/common/model/IDMComponent;", "()Lcom/taobao/android/ultron/common/model/IDMComponent;", "Ljava/lang/String;", "getFloorType", "setFloorType", "(Ljava/lang/String;)V", "getFloorName", "setFloorName", "getFloorVersion", "setFloorVersion", "isSnapShot", "Z", "()Z", "Companion", "a", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class d extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String TAG = "UltronFloorViewModel";

    @NotNull
    private final IDMComponent data;

    @NotNull
    private String floorName;

    @NotNull
    private String floorType;

    @NotNull
    private String floorVersion;
    private final boolean isSnapShot;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ d(IDMComponent iDMComponent, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        JSONObject containerInfo;
        if ((i & 2) != 0) {
            str = iDMComponent.getContainerType();
            i.e(str, "<init>");
        }
        str2 = (i & 4) != 0 ? f.b(iDMComponent) : str2;
        if ((i & 8) != 0 && ((containerInfo = iDMComponent.getContainerInfo()) == null || (str3 = containerInfo.getString("version")) == null)) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        this(iDMComponent, str, str2, str3);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public IDMComponent getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1974639439") ? (IDMComponent) iSurgeon.surgeon$dispatch("1974639439", new Object[]{this}) : this.data;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "93567042") ? (String) iSurgeon.surgeon$dispatch("93567042", new Object[]{this}) : this.floorName;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1976868721") ? (String) iSurgeon.surgeon$dispatch("1976868721", new Object[]{this}) : this.floorType;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "37301175") ? (String) iSurgeon.surgeon$dispatch("37301175", new Object[]{this}) : this.floorVersion;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1731301579")) {
            return (String) iSurgeon.surgeon$dispatch("1731301579", new Object[]{this});
        }
        String key = getData().getKey();
        return key == null ? InitSecurityBridge.BLANK_STRING : key;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1042970539") ? ((Boolean) iSurgeon.surgeon$dispatch("-1042970539", new Object[]{this})).booleanValue() : this.isSnapShot;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameContent(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936760666")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("936760666", new Object[]{this, other})).booleanValue();
        }
        i.f(other, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        if (sameFloor((IAncItemModel) other)) {
            d dVar = (d) other;
            if (i.a(getData().getFields(), dVar.getData().getFields()) && getData().getStatus() == dVar.getData().getStatus()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameItem(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1804444168")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1804444168", new Object[]{this, other})).booleanValue();
        }
        i.f(other, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return sameFloor((IAncItemModel) other) && i.a(getData().getId(), ((d) other).getData().getId());
    }

    public void setFloorName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935373428")) {
            iSurgeon.surgeon$dispatch("935373428", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.floorName = str;
        }
    }

    public void setFloorType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811816667")) {
            iSurgeon.surgeon$dispatch("-811816667", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.floorType = str;
        }
    }

    public void setFloorVersion(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1554217479")) {
            iSurgeon.surgeon$dispatch("1554217479", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.floorVersion = str;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1785616441") ? iSurgeon.surgeon$dispatch("-1785616441", new Object[]{this}) : getData();
    }

    public d(@NotNull IDMComponent iDMComponent, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        JSONObject containerInfo;
        Boolean bool;
        i.f(iDMComponent, AHEWrapperView.DATA);
        i.f(str, "floorType");
        i.f(str2, "floorName");
        i.f(str3, "floorVersion");
        this.data = iDMComponent;
        this.floorType = str;
        this.floorName = str2;
        this.floorVersion = str3;
        IDMComponent data = getData();
        boolean zBooleanValue = false;
        if (data != null && (containerInfo = data.getContainerInfo()) != null && (bool = containerInfo.getBoolean("isSnapShot")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.isSnapShot = zBooleanValue;
    }
}
