package wl0;

import androidx.p004lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.module.cart.engine.n;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Map;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class c extends lt.d implements lt.a, eg0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RenderData.PageConfig f72191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public e0<Integer> f72192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f72193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f72194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public eg0.e f72195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public i f72196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public dt.d f72197g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull IDMComponent component) {
        super(component, null, null, null, 14, null);
        kotlin.jvm.internal.i.f(component, "component");
    }

    @Nullable
    public final e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1689163158") ? (e0) iSurgeon.surgeon$dispatch("1689163158", new Object[]{this}) : this.f72192b;
    }

    @Nullable
    public final String N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1897707154") ? (String) iSurgeon.surgeon$dispatch("-1897707154", new Object[]{this}) : this.f72194d;
    }

    @NotNull
    public final String O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817653351")) {
            return (String) iSurgeon.surgeon$dispatch("1817653351", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getFloorName());
        sb2.append('_');
        JSONObject fields = getData().getFields();
        sb2.append(fields != null ? fields.getString("id") : null);
        return sb2.toString();
    }

    public final boolean P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1599289771") ? ((Boolean) iSurgeon.surgeon$dispatch("1599289771", new Object[]{this})).booleanValue() : this.f72193c;
    }

    @Nullable
    public final i S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1794564118") ? (i) iSurgeon.surgeon$dispatch("-1794564118", new Object[]{this}) : this.f72196f;
    }

    @Nullable
    public final RenderData.PageConfig T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1772302067") ? (RenderData.PageConfig) iSurgeon.surgeon$dispatch("-1772302067", new Object[]{this}) : this.f72191a;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585655802")) {
            return (String) iSurgeon.surgeon$dispatch("585655802", new Object[]{this});
        }
        JSONObject data = getData().getData();
        if (data != null) {
            return data.getString("scriptKey");
        }
        return null;
    }

    @Override // lt.a
    public final void V(@NotNull p<? super Boolean, Object, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1311230055")) {
            iSurgeon.surgeon$dispatch("-1311230055", new Object[]{this, pVar});
        } else {
            pVar.mo0invoke(Boolean.TRUE, null);
        }
    }

    public void V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422824046")) {
            iSurgeon.surgeon$dispatch("-422824046", new Object[]{this});
        }
    }

    public void W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184527384")) {
            iSurgeon.surgeon$dispatch("1184527384", new Object[]{this});
        }
    }

    @Override // lt.a
    public final void X(@NotNull p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475163599")) {
            iSurgeon.surgeon$dispatch("-1475163599", new Object[]{this, pVar});
        } else {
            pVar.mo0invoke(Boolean.TRUE, null);
        }
    }

    public final void X0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809263056")) {
            iSurgeon.surgeon$dispatch("-809263056", new Object[]{this, str});
        } else {
            this.f72194d = str;
        }
    }

    public final void Y0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648450687")) {
            iSurgeon.surgeon$dispatch("-648450687", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f72193c = z12;
        }
    }

    public final void Z0(@Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218305418")) {
            iSurgeon.surgeon$dispatch("-1218305418", new Object[]{this, iVar});
        } else {
            this.f72196f = iVar;
        }
    }

    public final void a1(@Nullable RenderData.PageConfig pageConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884229335")) {
            iSurgeon.surgeon$dispatch("1884229335", new Object[]{this, pageConfig});
        } else {
            this.f72191a = pageConfig;
        }
    }

    public final void b1(@Nullable e0<Integer> e0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428824376")) {
            iSurgeon.surgeon$dispatch("-1428824376", new Object[]{this, e0Var});
        } else {
            this.f72192b = e0Var;
        }
    }

    public final void c1(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661254139")) {
            iSurgeon.surgeon$dispatch("661254139", new Object[]{this, arrayList});
        }
    }

    public void d1(@Nullable n nVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780656482")) {
            iSurgeon.surgeon$dispatch("-780656482", new Object[]{this, nVar, Boolean.valueOf(z12)});
        }
    }

    @Override // eg0.e
    public final boolean dispatch(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-599687376")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-599687376", new Object[]{this, event})).booleanValue();
        }
        kotlin.jvm.internal.i.f(event, "event");
        eg0.e eVar = this.f72195e;
        if (eVar != null) {
            kotlin.jvm.internal.i.c(eVar);
            if (eVar.dispatch(event)) {
                return true;
            }
        }
        return handleEvent(event);
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-490416814") ? iSurgeon.surgeon$dispatch("-490416814", new Object[]{this}) : getData();
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1435896411") ? (dt.d) iSurgeon.surgeon$dispatch("-1435896411", new Object[]{this}) : this.f72197g;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "421798432") ? (String) iSurgeon.surgeon$dispatch("421798432", new Object[]{this}) : "";
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015504848")) {
            return (String) iSurgeon.surgeon$dispatch("1015504848", new Object[]{this});
        }
        return getFloorType() + ':' + getFloorName() + ':' + getFloorVersion();
    }

    public boolean handleEvent(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675512178")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-675512178", new Object[]{this, event})).booleanValue();
        }
        kotlin.jvm.internal.i.f(event, "event");
        return false;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013418720")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1013418720", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407077314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1407077314", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void record() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074653799")) {
            iSurgeon.surgeon$dispatch("-1074653799", new Object[]{this});
        } else {
            getData().record();
        }
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907340911")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1907340911", new Object[]{this, other})).booleanValue();
        }
        kotlin.jvm.internal.i.f(other, "other");
        return false;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameItem(@NotNull dt.a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936141075")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("936141075", new Object[]{this, other})).booleanValue();
        }
        kotlin.jvm.internal.i.f(other, "other");
        return sameFloor((IAncItemModel) other) && kotlin.jvm.internal.i.a(getData().getId(), ((lt.d) other).getData().getId());
    }

    @Override // eg0.e
    public final void setDispatchHandler(@Nullable eg0.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1870383755")) {
            iSurgeon.surgeon$dispatch("1870383755", new Object[]{this, eVar});
        } else {
            this.f72195e = eVar;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213383863")) {
            iSurgeon.surgeon$dispatch("-213383863", new Object[]{this, dVar});
        } else {
            this.f72197g = dVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull IDMComponent component, @NotNull String str, @NotNull String floorName, @NotNull String str2) {
        super(component, str, floorName, str2);
        kotlin.jvm.internal.i.f(component, "component");
        kotlin.jvm.internal.i.f(floorName, "floorName");
    }
}
