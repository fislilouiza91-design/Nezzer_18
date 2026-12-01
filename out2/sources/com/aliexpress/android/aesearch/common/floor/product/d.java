package com.aliexpress.android.aesearch.common.floor.product;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.ABTestApi;
import com.aliexpress.android.aesearch.common.floor.base.LayoutAreaType;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/common/floor/product/d;", "Lwx/a;", "<init>", "()V", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class d extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public DMComponent g;
    public int j;

    @Nullable
    public JSONObject k;
    public float l;
    public boolean m;
    public boolean n;

    @Nullable
    public JSONObject o;

    @Nullable
    public JSONObject p;
    public boolean u;
    public int v;
    public boolean x;
    public boolean y;
    public boolean z;

    @NotNull
    public final String e = "itemList";

    @NotNull
    public final String f = IGlobalHouyiService.Constant.TYPE_AHE;

    @NotNull
    public String h = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String i = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String q = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String r = InitSecurityBridge.BLANK_STRING;
    public int s = 2;

    @NotNull
    public String t = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public final JSONObject w = new JSONObject();

    @NotNull
    public final HashMap A = new HashMap();

    public d() {
        new HashMap();
    }

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        boolean z;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527939489")) {
            iSurgeon.surgeon$dispatch("-527939489", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        String string = jSONObject.getString("tItemType");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        this.h = string;
        jSONObject.getString("itemType");
        String string2 = jSONObject.getString("productId");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        this.i = string2;
        this.k = jSONObject.getJSONObject("p4p");
        jSONObject.getString("cardType");
        jSONObject.getString("originItemType");
        JSONObject jSONObject4 = jSONObject.getJSONObject("extraInfo");
        this.l = jSONObject4 != null ? jSONObject4.getFloatValue("cardHeightRatio") : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        this.m = "true".equals(jSONObject.getString("fullSpan"));
        JSONObject jSONObject5 = jSONObject.getJSONObject("moreAction");
        String string3 = null;
        if (i.a(jSONObject5 != null ? jSONObject5.getString("type") : null, "addCart")) {
            z = true;
        } else {
            if (jSONObject5 != null && (jSONArray = jSONObject5.getJSONArray("actions")) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : jSONArray) {
                    if (obj instanceof JSONObject) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (i.a(((JSONObject) it.next()).getString("actionType"), "shopCart")) {
                                z = true;
                            }
                        }
                    }
                }
            }
            z = false;
        }
        this.n = z;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "83599942")) {
            iSurgeon2.surgeon$dispatch("83599942", new Object[]{this});
        } else {
            fy.a aVarO0 = O0();
            if (aVarO0 != null) {
                JSONObject jSONObjectE = aVarO0.e();
                this.o = jSONObjectE;
                this.p = (jSONObjectE == null || (jSONObject3 = jSONObjectE.getJSONObject("trace")) == null) ? null : jSONObject3.getJSONObject("utLogMap");
                String string4 = jSONObjectE != null ? jSONObjectE.getString("RN") : null;
                if (string4 == null) {
                    string4 = InitSecurityBridge.BLANK_STRING;
                }
                this.q = string4;
                String string5 = jSONObjectE != null ? jSONObjectE.getString("displayStyle") : null;
                if (string5 == null) {
                    string5 = InitSecurityBridge.BLANK_STRING;
                }
                this.r = string5;
                if (jSONObjectE != null) {
                    jSONObjectE.getString(ABTestApi.NAME);
                }
                int intValue = jSONObjectE != null ? jSONObjectE.getIntValue("column") : 2;
                this.s = intValue > 0 ? intValue : 2;
                String string6 = jSONObjectE != null ? jSONObjectE.getString("q") : null;
                if (string6 != null) {
                    str = string6;
                }
                this.t = str;
                if (jSONObjectE != null && (jSONObject2 = jSONObjectE.getJSONObject("modsStyle")) != null) {
                    string3 = jSONObject2.getString("enableSversionMatch");
                }
                this.u = i.a(string3, "true");
            }
        }
        String string7 = jSONObject.getString("displayStyle");
        if (string7 == null || string7.length() == 0) {
            return;
        }
        i.e(string7, "rawDisplayStyle");
        this.r = string7;
    }

    @Nullable
    public final AHETemplateItem T0() {
        fy.a aVarO0;
        Map<String, AHETemplateItem> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019665782")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-2019665782", new Object[]{this});
        }
        if (this.h.length() == 0 || (aVarO0 = O0()) == null || (mapA = aVarO0.a()) == null) {
            return null;
        }
        return mapA.get(this.h);
    }

    public final float U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1275642419") ? ((Float) iSurgeon.surgeon$dispatch("-1275642419", new Object[]{this})).floatValue() : this.l;
    }

    @Nullable
    public final JSONObject V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248830594") ? (JSONObject) iSurgeon.surgeon$dispatch("-248830594", new Object[]{this}) : this.p;
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-132240592") ? ((Boolean) iSurgeon.surgeon$dispatch("-132240592", new Object[]{this})).booleanValue() : this.y;
    }

    public final boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "616123959") ? ((Boolean) iSurgeon.surgeon$dispatch("616123959", new Object[]{this})).booleanValue() : this.n;
    }

    public final boolean Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1531649876") ? ((Boolean) iSurgeon.surgeon$dispatch("1531649876", new Object[]{this})).booleanValue() : this.u;
    }

    @NotNull
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1402146856") ? (String) iSurgeon.surgeon$dispatch("-1402146856", new Object[]{this}) : this.t;
    }

    public final int a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "95985725") ? ((Integer) iSurgeon.surgeon$dispatch("95985725", new Object[]{this})).intValue() : 1 ^ (p1() ? 1 : 0);
    }

    @NotNull
    public final Map<String, String> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1682680296") ? (Map) iSurgeon.surgeon$dispatch("-1682680296", new Object[]{this}) : this.A;
    }

    @Nullable
    public final JSONObject c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2120178363") ? (JSONObject) iSurgeon.surgeon$dispatch("2120178363", new Object[]{this}) : this.k;
    }

    public final int d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "257338407") ? ((Integer) iSurgeon.surgeon$dispatch("257338407", new Object[]{this})).intValue() : this.s;
    }

    @Nullable
    public final JSONObject e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-94780596") ? (JSONObject) iSurgeon.surgeon$dispatch("-94780596", new Object[]{this}) : this.o;
    }

    public final int f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-667433761") ? ((Integer) iSurgeon.surgeon$dispatch("-667433761", new Object[]{this})).intValue() : this.j;
    }

    public final int g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2088133565") ? ((Integer) iSurgeon.surgeon$dispatch("-2088133565", new Object[]{this})).intValue() : this.v;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190709475")) {
            return iSurgeon.surgeon$dispatch("190709475", new Object[]{this});
        }
        DMComponent dMComponent = this.g;
        return dMComponent == null ? y0() : dMComponent;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-189959514") ? (String) iSurgeon.surgeon$dispatch("-189959514", new Object[]{this}) : this.h;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1693342165") ? (String) iSurgeon.surgeon$dispatch("1693342165", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String getTItemType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "836725360") ? (String) iSurgeon.surgeon$dispatch("836725360", new Object[]{this}) : this.h;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1447775023")) {
            return (String) iSurgeon.surgeon$dispatch("1447775023", new Object[]{this});
        }
        String str = this.i;
        return str.length() == 0 ? getFloorName() : str;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1538959199") ? (String) iSurgeon.surgeon$dispatch("-1538959199", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-447429415") ? (String) iSurgeon.surgeon$dispatch("-447429415", new Object[]{this}) : this.i;
    }

    public final boolean i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1626489512") ? ((Boolean) iSurgeon.surgeon$dispatch("1626489512", new Object[]{this})).booleanValue() : this.x;
    }

    @NotNull
    public final String j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "724452579") ? (String) iSurgeon.surgeon$dispatch("724452579", new Object[]{this}) : this.q;
    }

    @NotNull
    public final JSONObject m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1428118294") ? (JSONObject) iSurgeon.surgeon$dispatch("1428118294", new Object[]{this}) : this.w;
    }

    public final boolean n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1531680987") ? ((Boolean) iSurgeon.surgeon$dispatch("1531680987", new Object[]{this})).booleanValue() : this.z;
    }

    public final boolean o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837885508")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1837885508", new Object[]{this})).booleanValue();
        }
        return p1() || N0() == LayoutAreaType.LIST_HEADER || this.m;
    }

    public final boolean p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1009954058") ? ((Boolean) iSurgeon.surgeon$dispatch("1009954058", new Object[]{this})).booleanValue() : i.a(this.r, PhotoPickerActivity.PHOTO_PICKER_LIST);
    }

    public final void q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903776921")) {
            iSurgeon.surgeon$dispatch("1903776921", new Object[]{this, Boolean.TRUE});
        } else {
            this.z = true;
        }
    }

    public final void r1(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1728468671")) {
            iSurgeon.surgeon$dispatch("1728468671", new Object[]{this, obj});
        } else {
            this.g = (DMComponent) obj;
        }
    }

    public final void s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348173260")) {
            iSurgeon.surgeon$dispatch("-1348173260", new Object[]{this, Boolean.TRUE});
        } else {
            this.y = true;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401264830")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1401264830", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof d) && aVar.equals(this);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "582907684")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("582907684", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        if (aVar instanceof d) {
            d dVar = (d) aVar;
            if (i.a(dVar.i, this.i) && i.a(dVar.h, this.h)) {
                return true;
            }
        }
        return false;
    }

    public final void setTItemType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796522490")) {
            iSurgeon.surgeon$dispatch("-1796522490", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void t1(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987316469")) {
            iSurgeon.surgeon$dispatch("-987316469", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.j = i;
        }
    }

    public final void u1(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "603151295")) {
            iSurgeon.surgeon$dispatch("603151295", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.v = i;
        }
    }

    public final void v1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1344352445")) {
            iSurgeon.surgeon$dispatch("1344352445", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.i = str;
        }
    }

    public final void x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729310428")) {
            iSurgeon.surgeon$dispatch("-1729310428", new Object[]{this, Boolean.TRUE});
        } else {
            this.x = true;
        }
    }
}
