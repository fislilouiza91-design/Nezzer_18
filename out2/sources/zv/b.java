package zv;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lzv/b;", "Lcom/aliexpress/anc/core/container/vm/n;", "<init>", "()V", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject e;
    public boolean f;
    public boolean g;

    @Nullable
    public JSONObject i;

    @Nullable
    public IDMComponent j;

    @NotNull
    public String a = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String b = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String c = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String d = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String h = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public final String k = IGlobalHouyiService.Constant.TYPE_AHE;

    public final void C(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137929773")) {
            iSurgeon.surgeon$dispatch("1137929773", new Object[]{this, jSONObject});
            return;
        }
        this.i = jSONObject;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1484865961")) {
            iSurgeon2.surgeon$dispatch("-1484865961", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.TEMPLATE);
        String str = InitSecurityBridge.BLANK_STRING;
        if (jSONObject2 != null) {
            String string = jSONObject2.getString("name");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            this.a = string;
            String string2 = jSONObject2.getString("version");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            this.b = string2;
            String string3 = jSONObject2.getString(DialogData.ActionBtn.ACTION_URL);
            if (string3 == null) {
                string3 = InitSecurityBridge.BLANK_STRING;
            }
            this.c = string3;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject(AHEWrapperView.DATA);
        if (jSONObject3 != null) {
            String string4 = jSONObject3.getString("cellId");
            if (string4 == null) {
                string4 = InitSecurityBridge.BLANK_STRING;
            }
            this.d = string4;
            this.e = jSONObject3;
            JSONObject jSONObject4 = jSONObject3.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            this.f = g.a(jSONObject4, "isFromCache");
            String string5 = jSONObject4 != null ? jSONObject4.getString("renderFlow") : null;
            if (string5 != null) {
                str = string5;
            }
            this.h = str;
            this.g = str.equals("snapShot") && g.a(jSONObject4, "isSnapShot");
            g.a(jSONObject4, "needNotifyDataChange");
        }
    }

    @Nullable
    public final JSONObject N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-693507947") ? (JSONObject) iSurgeon.surgeon$dispatch("-693507947", new Object[]{this}) : this.e;
    }

    @Nullable
    public final IDMComponent O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-277613776") ? (IDMComponent) iSurgeon.surgeon$dispatch("-277613776", new Object[]{this}) : this.j;
    }

    @NotNull
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-64882045") ? (String) iSurgeon.surgeon$dispatch("-64882045", new Object[]{this}) : this.h;
    }

    @NotNull
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "341826884") ? (String) iSurgeon.surgeon$dispatch("341826884", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1250656372") ? (String) iSurgeon.surgeon$dispatch("-1250656372", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "12570485") ? (String) iSurgeon.surgeon$dispatch("12570485", new Object[]{this}) : this.b;
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "808919981") ? ((Boolean) iSurgeon.surgeon$dispatch("808919981", new Object[]{this})).booleanValue() : this.f;
    }

    public final void W0(@Nullable IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359808028")) {
            iSurgeon.surgeon$dispatch("1359808028", new Object[]{this, iDMComponent});
        } else {
            this.j = iDMComponent;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1778310949") ? iSurgeon.surgeon$dispatch("-1778310949", new Object[]{this}) : this.j;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1895248978") ? (String) iSurgeon.surgeon$dispatch("-1895248978", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-11947299") ? (String) iSurgeon.surgeon$dispatch("-11947299", new Object[]{this}) : this.k;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "293097675") ? (String) iSurgeon.surgeon$dispatch("293097675", new Object[]{this}) : this.b;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-257514441") ? (String) iSurgeon.surgeon$dispatch("-257514441", new Object[]{this}) : this.d;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-186796951") ? ((Boolean) iSurgeon.surgeon$dispatch("-186796951", new Object[]{this})).booleanValue() : this.g;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061268213")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2061268213", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534867910")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1534867910", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            if (i.a(bVar.a, this.a) && i.a(bVar.b, this.b)) {
                JSONObject jSONObject = bVar.e;
                String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
                JSONObject jSONObject2 = this.e;
                if (i.a(jSONString, jSONObject2 != null ? jSONObject2.toJSONString() : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092659996")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2092659996", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof b) && i.a(((b) aVar).d, this.d);
    }

    @Nullable
    public final JSONObject y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "581860919") ? (JSONObject) iSurgeon.surgeon$dispatch("581860919", new Object[]{this}) : this.i;
    }
}
