package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPPriceVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/j;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuNPPriceVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.j> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public androidx.lifecycle.x b;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.b c;

    public static final class a<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1683772592")) {
                iSurgeon.surgeon$dispatch("1683772592", new Object[]{this, t});
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuNPPriceVH(@NotNull View view, @NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(x0Var, "aheEngine");
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        this.c = new com.aliexpress.android.moduleaisku.util.b(x0Var);
    }

    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.j jVar) {
        androidx.lifecycle.x owner;
        boolean z;
        String aheUrl;
        String aheName;
        String aheName2;
        Object objD;
        String aheUrl2;
        String aheName3;
        String aheName4;
        JSONObject fields;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746215705")) {
            iSurgeon.surgeon$dispatch("-1746215705", new Object[]{this, jVar});
            return;
        }
        if ((jVar != null ? jVar.O0() : null) == null || (owner = getOwner()) == null) {
            return;
        }
        this.b = owner;
        IGalaxyComponent data = jVar.getData();
        jVar.N0().K3((data == null || (fields = data.getFields()) == null || (jSONObject = fields.getJSONObject("price")) == null) ? null : jSONObject.getString("couponPriceString"));
        Object objD2 = jVar.N0().j2().d();
        Boolean bool = Boolean.TRUE;
        if (!kotlin.jvm.internal.i.a(objD2, bool)) {
            JSONObject jSONObjectO0 = jVar.O0();
            com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
            String strG1 = zVar.g1();
            z = strG1.length() > 0 && (aheName2 = jVar.getAheName()) != null && aheName2.length() > 0 && kotlin.text.w.u(strG1, jVar.getAheName(), false);
            if (!zVar.m1() || (aheUrl = jVar.getAheUrl()) == null || aheUrl.length() <= 0 || (aheName = jVar.getAheName()) == null || aheName.length() <= 0) {
                return;
            }
            String aheVersion = jVar.getAheVersion();
            if ((aheVersion != null ? kotlin.text.s.i(aheVersion) : null) == null || kotlin.jvm.internal.i.a(jVar.getAheDegrade(), bool) || z) {
                return;
            }
            U(jVar, jSONObjectO0);
            return;
        }
        LiveData<GalaxySKUInfo> liveDataQ2 = jVar.N0().Q2();
        if (!(liveDataQ2 instanceof androidx.lifecycle.d0) || liveDataQ2.e()) {
            objD = liveDataQ2.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUInfo.class);
            if (obj == null) {
                obj = a.a;
                linkedHashMap.put(GalaxySKUInfo.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = bc0.c.a(liveDataQ2, f0Var, f0Var);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
        String strB = galaxySKUInfo != null ? t.b(galaxySKUInfo) : null;
        com.aliexpress.android.moduleaisku.util.z zVar2 = com.aliexpress.android.moduleaisku.util.z.a;
        if (zVar2.s1((JSONObject) jVar.N0().o2().d())) {
            strB = jVar.N0().r2();
        }
        JSONObject jSONObjectP0 = jVar.P0();
        JSONObject jSONObject2 = jSONObjectP0 != null ? jSONObjectP0.getJSONObject(strB) : null;
        if (jSONObject2 != null) {
            String strG2 = zVar2.g1();
            z = strG2.length() > 0 && (aheName4 = jVar.getAheName()) != null && aheName4.length() > 0 && kotlin.text.w.u(strG2, jVar.getAheName(), false);
            if (!zVar2.m1() || (aheUrl2 = jVar.getAheUrl()) == null || aheUrl2.length() <= 0 || (aheName3 = jVar.getAheName()) == null || aheName3.length() <= 0) {
                return;
            }
            String aheVersion2 = jVar.getAheVersion();
            if ((aheVersion2 != null ? kotlin.text.s.i(aheVersion2) : null) == null || kotlin.jvm.internal.i.a(jVar.getAheDegrade(), bool) || z) {
                return;
            }
            U(jVar, jSONObject2);
        }
    }

    public final void U(com.aliexpress.android.moduleaisku.viewmodel.j jVar, JSONObject jSONObject) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744393300")) {
            iSurgeon.surgeon$dispatch("-1744393300", new Object[]{this, jVar, jSONObject});
            return;
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        String aheName = jVar.getAheName();
        String str = InitSecurityBridge.BLANK_STRING;
        if (aheName == null) {
            aheName = InitSecurityBridge.BLANK_STRING;
        }
        aHETemplateItem.name = aheName;
        String aheVersion = jVar.getAheVersion();
        aHETemplateItem.version = (aheVersion == null || (lI = kotlin.text.s.i(aheVersion)) == null) ? 1L : lI.longValue();
        String aheUrl = jVar.getAheUrl();
        if (aheUrl != null) {
            str = aheUrl;
        }
        aHETemplateItem.templateUrl = str;
        this.c.b(aHETemplateItem, jSONObject, (FrameLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365493), jVar.getComponent());
    }
}
