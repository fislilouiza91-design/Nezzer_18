package com.aliexpress.android.aeaicart.viewmodel;

import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends jt.b implements lt.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final WeakReference<lu.b> b;
    public boolean c;

    @Nullable
    public dt.d d;

    @NotNull
    public final HashSet<String> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(iGalaxyComponent, null, null, null, 14, null);
        i.f(iGalaxyComponent, "component");
        i.f(bVar, "sharedData");
        this.a = iGalaxyComponent;
        this.b = new WeakReference<>(bVar);
        this.e = new HashSet<>(30);
    }

    public final void N0(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1341595746")) {
            iSurgeon.surgeon$dispatch("-1341595746", new Object[]{this, str, str2, str3, map});
            return;
        }
        i.f(str, "uniFloorKey");
        i.f(map, "args");
        ke.f fVarV0 = V0();
        ke.f fVar = fVarV0 != null ? fVarV0 : null;
        StringBuilder sbB = v.b(str, str2);
        sbB.append(fVar != null ? Integer.valueOf(fVar.hashCode()) : null);
        String string = sbB.toString();
        HashSet<String> hashSet = this.e;
        if (hashSet.contains(string)) {
            return;
        }
        hashSet.add(string);
        wu.d.h(wu.d.a, fVar, str2, map, str3, 16);
    }

    @Nullable
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262678465")) {
            return (String) iSurgeon.surgeon$dispatch("1262678465", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final lu.a P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046175789")) {
            return (lu.a) iSurgeon.surgeon$dispatch("1046175789", new Object[]{this});
        }
        lu.b bVarU0 = U0();
        if (bVarU0 != null) {
            return bVarU0.c();
        }
        return null;
    }

    public final boolean S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1950779006") ? ((Boolean) iSurgeon.surgeon$dispatch("1950779006", new Object[]{this})).booleanValue() : this.c;
    }

    @Nullable
    public final Object T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125061393")) {
            return iSurgeon.surgeon$dispatch("-2125061393", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final lu.b U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2138079227") ? (lu.b) iSurgeon.surgeon$dispatch("-2138079227", new Object[]{this}) : this.b.get();
    }

    @Override // lt.a
    public final void V(@NotNull p<? super Boolean, Object, l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "518771756")) {
            iSurgeon.surgeon$dispatch("518771756", new Object[]{this, pVar});
        } else {
            pVar.invoke(Boolean.TRUE, (Object) null);
        }
    }

    @Nullable
    public final ke.f V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027820634")) {
            return (ke.f) iSurgeon.surgeon$dispatch("-1027820634", new Object[]{this});
        }
        lu.b bVarU0 = U0();
        if (bVarU0 != null) {
            return bVarU0.h();
        }
        return null;
    }

    @Nullable
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607802163")) {
            return (String) iSurgeon.surgeon$dispatch("-607802163", new Object[]{this});
        }
        JSONObject data = getData().getData();
        if (data != null) {
            return data.getString("scriptKey");
        }
        return null;
    }

    @Override // lt.a
    public final void X(@NotNull p<? super Boolean, ? super Map<String, ? extends Object>, l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88899774")) {
            iSurgeon.surgeon$dispatch("88899774", new Object[]{this, pVar});
        } else {
            pVar.invoke(Boolean.TRUE, (Object) null);
        }
    }

    @Nullable
    public JSONObject X0(@Nullable Context context, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1102951255") ? (JSONObject) iSurgeon.surgeon$dispatch("-1102951255", new Object[]{this, context, jSONObject}) : jSONObject;
    }

    public void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1618431841")) {
            iSurgeon.surgeon$dispatch("-1618431841", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1613907793")) {
            iSurgeon2.surgeon$dispatch("-1613907793", new Object[]{this});
        } else {
            this.e.clear();
        }
    }

    public void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038295579")) {
            iSurgeon.surgeon$dispatch("-1038295579", new Object[]{this});
        }
    }

    public final void a1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657781006")) {
            iSurgeon.surgeon$dispatch("1657781006", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-360354583") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-360354583", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1716522040") ? (dt.d) iSurgeon.surgeon$dispatch("1716522040", new Object[]{this}) : this.d;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1831558291") ? (String) iSurgeon.surgeon$dispatch("-1831558291", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-119076829")) {
            return (String) iSurgeon.surgeon$dispatch("-119076829", new Object[]{this});
        }
        return getFloorType() + ':' + getFloorName() + ':' + getFloorVersion();
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219042197")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1219042197", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177747836")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1177747836", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return false;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838332198")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1838332198", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        jt.b bVar = aVar instanceof jt.b ? (jt.b) aVar : null;
        return (aVar instanceof IAncItemModel) && sameFloor((IAncItemModel) aVar) && bVar != null && i.a(getData().getId(), bVar.getData().getId());
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272659690")) {
            iSurgeon.surgeon$dispatch("-1272659690", new Object[]{this, dVar});
        } else {
            this.d = dVar;
        }
    }
}
