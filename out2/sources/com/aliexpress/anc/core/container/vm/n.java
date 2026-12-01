package com.aliexpress.anc.core.container.vm;

import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012R\u001a\u0010\"\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0012R\u001a\u0010$\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0012R\u001a\u0010&\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b&\u0010\u0014¨\u0006)"}, d2 = {"Lcom/aliexpress/anc/core/container/vm/n;", "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "Landroidx/lifecycle/v0;", "<init>", "()V", "Ldt/a;", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "sameItem", "(Ldt/a;)Z", "sameContent", "Lkotlin/l;", "onCleared", InitSecurityBridge.BLANK_STRING, "getData", "()Ljava/lang/Object;", InitSecurityBridge.BLANK_STRING, "getUiTokenId", "()Ljava/lang/String;", "needRender", "()Z", "isFloating", "Z", "isScrollable", "Ldt/d;", "stickyInfo", "Ldt/d;", "getStickyInfo", "()Ldt/d;", "setStickyInfo", "(Ldt/d;)V", "floorName", "Ljava/lang/String;", "getFloorName", "floorType", "getFloorType", "floorVersion", "getFloorVersion", "isSnapShot", "Companion", "a", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class n extends v0 implements IAncItemModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String TAG = "AbstractANCViewModel";

    @NotNull
    private final String floorName = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private final String floorType = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private final String floorVersion = InitSecurityBridge.BLANK_STRING;
    private final boolean isFloating;
    private final boolean isScrollable;
    private final boolean isSnapShot;

    @Nullable
    private dt.d stickyInfo;

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public Object getChangePayload(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1176817177") ? iSurgeon.surgeon$dispatch("1176817177", new Object[]{this, aVar}) : IAncItemModel.DefaultImpls.getChangePayload(this, aVar);
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390890315")) {
            return iSurgeon.surgeon$dispatch("390890315", new Object[]{this});
        }
        return null;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "514420542") ? (String) iSurgeon.surgeon$dispatch("514420542", new Object[]{this}) : this.floorName;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1897245075") ? (String) iSurgeon.surgeon$dispatch("-1897245075", new Object[]{this}) : this.floorType;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getFloorVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "674382651") ? (String) iSurgeon.surgeon$dispatch("674382651", new Object[]{this}) : this.floorVersion;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "869498782") ? (dt.d) iSurgeon.surgeon$dispatch("869498782", new Object[]{this}) : this.stickyInfo;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2142812217") ? (String) iSurgeon.surgeon$dispatch("-2142812217", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
    }

    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1178013943") ? (String) iSurgeon.surgeon$dispatch("-1178013943", new Object[]{this}) : IAncItemModel.DefaultImpls.getViewTypeId(this);
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean isFloating() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "113250679") ? ((Boolean) iSurgeon.surgeon$dispatch("113250679", new Object[]{this})).booleanValue() : this.isFloating;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "708574006") ? ((Boolean) iSurgeon.surgeon$dispatch("708574006", new Object[]{this})).booleanValue() : this.isScrollable;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1508566311") ? ((Boolean) iSurgeon.surgeon$dispatch("-1508566311", new Object[]{this})).booleanValue() : this.isSnapShot;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean isSticky() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1871681972") ? ((Boolean) iSurgeon.surgeon$dispatch("1871681972", new Object[]{this})).booleanValue() : IAncItemModel.DefaultImpls.isSticky(this);
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911929723")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("911929723", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486695302")) {
            iSurgeon.surgeon$dispatch("-486695302", new Object[]{this});
        } else {
            super.onCleared();
        }
    }

    public boolean sameContent(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2120255830")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2120255830", new Object[]{this, other})).booleanValue();
        }
        kotlin.jvm.internal.i.f(other, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return equals(other);
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    public boolean sameFloor(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1055032832") ? ((Boolean) iSurgeon.surgeon$dispatch("1055032832", new Object[]{this, iAncItemModel})).booleanValue() : IAncItemModel.DefaultImpls.sameFloor(this, iAncItemModel);
    }

    public boolean sameItem(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "401854348")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("401854348", new Object[]{this, other})).booleanValue();
        }
        kotlin.jvm.internal.i.f(other, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return this == other;
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    public void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760576912")) {
            iSurgeon.surgeon$dispatch("-1760576912", new Object[]{this, dVar});
        } else {
            this.stickyInfo = dVar;
        }
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    public int stickyOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1890195930") ? ((Integer) iSurgeon.surgeon$dispatch("1890195930", new Object[]{this})).intValue() : IAncItemModel.DefaultImpls.stickyOffset(this);
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    public int stickyPriority() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1251460631") ? ((Integer) iSurgeon.surgeon$dispatch("-1251460631", new Object[]{this})).intValue() : IAncItemModel.DefaultImpls.stickyPriority(this);
    }

    @Override // com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public String stickyType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "615696768") ? (String) iSurgeon.surgeon$dispatch("615696768", new Object[]{this}) : IAncItemModel.DefaultImpls.stickyType(this);
    }
}
