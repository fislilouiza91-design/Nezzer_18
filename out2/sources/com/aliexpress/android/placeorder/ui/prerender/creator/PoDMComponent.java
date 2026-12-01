package com.aliexpress.android.placeorder.ui.prerender.creator;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyEvent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002R\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\f\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/prerender/creator/PoDMComponent;", "Lcom/aliexpress/android/galaxy/datamodel/imp/GalaxyComponent;", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "Lcom/alibaba/fastjson/JSONObject;", "containerType", InitSecurityBridge.BLANK_STRING, "containerInfo", "eventMap", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/galaxy/common/model/IGalaxyEvent;", "isPreRender", InitSecurityBridge.BLANK_STRING, "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;Ljava/util/Map;Z)V", "floorIndex", InitSecurityBridge.BLANK_STRING, "getFloorIndex", "()I", "setFloorIndex", "(I)V", "()Z", "setPreRender", "(Z)V", "compareTo", CyPrCtPickerV2ResultParams.TYPE_OTHER, "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PoDMComponent extends GalaxyComponent implements Comparable<PoDMComponent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int floorIndex;
    private boolean isPreRender;

    public /* synthetic */ PoDMComponent(JSONObject jSONObject, String str, JSONObject jSONObject2, Map map, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject, str, jSONObject2, map, (i & 16) != 0 ? false : z);
    }

    @NotNull
    public Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1567127028") ? iSurgeon.surgeon$dispatch("-1567127028", new Object[]{this}) : super.clone();
    }

    public int getFloorIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1552417978") ? ((Integer) iSurgeon.surgeon$dispatch("1552417978", new Object[]{this})).intValue() : this.floorIndex;
    }

    public boolean isPreRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "239146872") ? ((Boolean) iSurgeon.surgeon$dispatch("239146872", new Object[]{this})).booleanValue() : this.isPreRender;
    }

    public void setFloorIndex(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-59805912")) {
            iSurgeon.surgeon$dispatch("-59805912", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.floorIndex = i;
        }
    }

    public void setPreRender(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589752132")) {
            iSurgeon.surgeon$dispatch("1589752132", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isPreRender = z;
        }
    }

    public PoDMComponent(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable JSONObject jSONObject2, @Nullable Map<String, List<IGalaxyEvent>> map, boolean z) {
        super(jSONObject, str, jSONObject2, map);
        this.isPreRender = z;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull PoDMComponent other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1006425963")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1006425963", new Object[]{this, other})).intValue();
        }
        i.f(other, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return Integer.compare(getFloorIndex(), other.getFloorIndex());
    }
}
