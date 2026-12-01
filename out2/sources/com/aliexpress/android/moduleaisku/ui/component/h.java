package com.aliexpress.android.moduleaisku.ui.component;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.GalaxySkuPropertyBO;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.util.o;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.SkuImage;
import com.aliexpress.android.moduleaisku.viewmodel.h2;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.service.nav.Nav;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final List<SkuImage> b;

    @Nullable
    public final h2 c;

    @NotNull
    public final GalaxySkuPropertyBO d;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final RemoteImageView a;

        public a(@NotNull View view) {
            super(view);
            this.a = view.findViewById(2131365849);
        }

        public final RemoteImageView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2083462152") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-2083462152", new Object[]{this}) : this.a;
        }
    }

    public h(@NotNull Context context, @NotNull List<SkuImage> list, @Nullable h2 h2Var) {
        kotlin.jvm.internal.i.f(list, "imgPathList");
        this.a = context;
        this.b = list;
        this.c = h2Var;
        this.d = new GalaxySkuPropertyBO();
    }

    public static void p(h hVar, String str, int i, View view) {
        List<GalaxySKUPropertyValue> list;
        LiveData<String> liveDataV0;
        Map map;
        AISkuPanelViewModel aISkuPanelViewModelN0;
        d0<String> d0VarF2;
        LiveData<List<GalaxySKUPropertyValue>> liveDataU0;
        Object objD;
        AISkuPanelViewModel aISkuPanelViewModelN1;
        AISkuPanelViewModel aISkuPanelViewModelN2;
        e0<JSONObject> e0VarO2;
        LiveData<String> liveDataV1;
        Object objD2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517307263")) {
            iSurgeon.surgeon$dispatch("-1517307263", new Object[]{hVar, str, Integer.valueOf(i), view});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$imgUrl");
        h2 h2Var = hVar.c;
        if (h2Var != null && (liveDataV1 = h2Var.V0()) != null) {
            if (!(liveDataV1 instanceof d0) || liveDataV1.e()) {
                objD2 = liveDataV1.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(String.class);
                if (obj == null) {
                    obj = i.a;
                    linkedHashMap.put(String.class, obj);
                }
                f0 f0Var = (f0) obj;
                objD2 = bc0.c.a(liveDataV1, f0Var, f0Var);
            }
            String str2 = (String) objD2;
            if (str2 != null && t.t(str2, "#", false)) {
                return;
            }
        }
        String str3 = null;
        if (z.a.e0((h2Var == null || (aISkuPanelViewModelN2 = h2Var.N0()) == null || (e0VarO2 = aISkuPanelViewModelN2.o2()) == null) ? null : (JSONObject) e0VarO2.d())) {
            if (h2Var == null || (aISkuPanelViewModelN1 = h2Var.N0()) == null) {
                return;
            }
            AISkuPanelViewModel.w3(aISkuPanelViewModelN1, hVar.a, str, i, null, 8);
            return;
        }
        if (h2Var == null || (liveDataU0 = h2Var.U0()) == null) {
            list = null;
        } else {
            if (!(liveDataU0 instanceof d0) || liveDataU0.e()) {
                objD = liveDataU0.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(List.class);
                if (obj2 == null) {
                    obj2 = j.a;
                    linkedHashMap2.put(List.class, obj2);
                }
                f0 f0Var2 = (f0) obj2;
                objD = bc0.c.a(liveDataU0, f0Var2, f0Var2);
            }
            list = (List) objD;
        }
        GalaxySkuPropertyBO galaxySkuPropertyBO = hVar.d;
        if (list == null) {
            ArrayList<GalaxyProductDetail.GalaxySkuPropertyValue> arrayList = new ArrayList<>();
            hVar.q(arrayList);
            galaxySkuPropertyBO.skuPropertyValues = arrayList;
            galaxySkuPropertyBO.supportTabImgSelect = 0;
        } else {
            galaxySkuPropertyBO.skuPropertyValues.clear();
            galaxySkuPropertyBO.supportTabImgSelect = 1;
            boolean z = true;
            for (GalaxySKUPropertyValue galaxySKUPropertyValue : list) {
                GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValue = new GalaxyProductDetail.GalaxySkuPropertyValue();
                galaxySkuPropertyValue.imageSummPath = galaxySKUPropertyValue.getImgPath();
                galaxySkuPropertyValue.imagePath = galaxySKUPropertyValue.getImgPath();
                galaxySkuPropertyValue.propertyValueId = Long.parseLong(galaxySKUPropertyValue.getPropertyValueId());
                if (t.m(galaxySKUPropertyValue.getImgPath(), (h2Var == null || (liveDataV0 = h2Var.V0()) == null) ? null : (String) liveDataV0.d(), false)) {
                    galaxySkuPropertyBO.selectPropertyValueId = galaxySkuPropertyValue.propertyValueId;
                    z = false;
                }
                galaxySkuPropertyBO.skuPropertyValues.add(galaxySkuPropertyValue);
            }
            if (z) {
                hVar.q(galaxySkuPropertyBO.skuPropertyValues);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("imgUrls", galaxySkuPropertyBO);
        bundle.putBoolean("needTrack", true);
        bundle.putString("page", "ProductFullImg");
        if (h2Var != null && (aISkuPanelViewModelN0 = h2Var.N0()) != null && (d0VarF2 = aISkuPanelViewModelN0.F2()) != null) {
            str3 = (String) d0VarF2.d();
        }
        bundle.putString("productId", str3);
        Nav.d(hVar.a).C(bundle).c(290).z("https://m.aliexpress.com/app/sku_pic_view.html");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "270397121")) {
            iSurgeon2.surgeon$dispatch("270397121", new Object[]{hVar});
            return;
        }
        try {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1872917831")) {
                map = (Map) iSurgeon3.surgeon$dispatch("-1872917831", new Object[]{hVar});
            } else {
                HashMap map2 = new HashMap();
                String appLanguage = LanguageUtil.getAppLanguage();
                kotlin.jvm.internal.i.e(appLanguage, "getAppLanguage()");
                map2.put("_lang", appLanguage);
                map = map2;
            }
            ke.i.F("Page_SKUSelecting", "Sku_ProductImage", map);
            kotlin.jvm.internal.i.c(h2Var);
            ke.i.E("Page_SKUSelecting", "BDG_Enter_Browser_Click", "a1z65.skuselecting.skuboard.bigpicture", o.a.e(h2Var.N0(), false));
        } catch (Exception unused) {
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1031016908") ? ((Integer) iSurgeon.surgeon$dispatch("1031016908", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        String str;
        AISkuPanelViewModel aISkuPanelViewModelN0;
        d0<String> d0VarF2;
        IGalaxyComponent component;
        Object obj;
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183225667")) {
            iSurgeon.surgeon$dispatch("-1183225667", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "holder");
        ((RecyclerView.ViewHolder) aVar).itemView.setTag(Integer.valueOf(i));
        ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) aVar).itemView.getLayoutParams();
        Context context = this.a;
        layoutParams.width = (int) (((double) com.aliexpress.service.utils.a.i(context)) * 0.7d);
        String compName = null;
        if (getItemCount() == 1) {
            if (com.aliexpress.service.utils.a.p(context)) {
                ViewGroup.LayoutParams layoutParams2 = ((RecyclerView.ViewHolder) aVar).itemView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = (int) (((double) com.aliexpress.service.utils.a.i(context)) * 0.15d);
                }
            } else {
                ViewGroup.LayoutParams layoutParams3 = ((RecyclerView.ViewHolder) aVar).itemView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.leftMargin = (int) (((double) com.aliexpress.service.utils.a.i(context)) * 0.15d);
                }
            }
        } else if (i != getItemCount() - 1) {
            ViewGroup.LayoutParams layoutParams4 = ((RecyclerView.ViewHolder) aVar).itemView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.rightMargin = com.aliexpress.service.utils.a.a(context, 8.0f);
            }
        }
        List<SkuImage> list = this.b;
        SkuImage skuImage = list.get(i);
        String url = skuImage.getUrl();
        if (url == null || !t.t(url, "#", false)) {
            RemoteImageView remoteImageViewS = aVar.S();
            h2 h2Var = this.c;
            if (remoteImageViewS != null) {
                if (h2Var != null && (component = h2Var.getComponent()) != null) {
                    compName = component.getCompName();
                }
                remoteImageViewS.addtrackInfo("floor_spm", compName);
            }
            RemoteImageView remoteImageViewS2 = aVar.S();
            if (remoteImageViewS2 != null) {
                if (h2Var == null || (aISkuPanelViewModelN0 = h2Var.N0()) == null || (d0VarF2 = aISkuPanelViewModelN0.F2()) == null || (str = (String) d0VarF2.d()) == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                remoteImageViewS2.addtrackInfo("productId", str);
            }
            if (z.a.X()) {
                int iD = wa0.c.d();
                aVar.S().overide(iD, iD);
            }
            aVar.S().load(skuImage.getUrl());
        } else {
            try {
                aVar.S().setImageDrawable(new ColorDrawable(Color.parseColor(skuImage.getUrl())));
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
        RemoteImageView remoteImageViewS3 = aVar.S();
        kotlin.jvm.internal.i.e(remoteImageViewS3, "holder.riv_image");
        final String url2 = list.get(i).getUrl();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "750046082")) {
            iSurgeon2.surgeon$dispatch("750046082", new Object[]{this, remoteImageViewS3, url2, Integer.valueOf(i)});
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("detail_floor_sku", "enable_preview_click", "true");
        if (config == null || Boolean.parseBoolean(config)) {
            remoteImageViewS3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    h.p(this.a, url2, i, view);
                }
            });
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593320935")) {
            return (a) iSurgeon.surgeon$dispatch("-1593320935", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.a).inflate(2131558724, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate, "from(context).inflate(R.…header_ns, parent, false)");
        return new a(viewInflate);
    }

    public final void q(@NotNull ArrayList<GalaxyProductDetail.GalaxySkuPropertyValue> arrayList) {
        AISkuPanelViewModel aISkuPanelViewModelN0;
        e0<JSONObject> e0VarO2;
        JSONObject jSONObject;
        AISkuPanelViewModel aISkuPanelViewModelN1;
        e0<JSONObject> e0VarO3;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870952302")) {
            iSurgeon.surgeon$dispatch("-870952302", new Object[]{this, arrayList});
            return;
        }
        kotlin.jvm.internal.i.f(arrayList, "fakeSkuPropertyValues");
        GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValue = new GalaxyProductDetail.GalaxySkuPropertyValue();
        String string = null;
        h2 h2Var = this.c;
        galaxySkuPropertyValue.imageSummPath = (h2Var == null || (aISkuPanelViewModelN1 = h2Var.N0()) == null || (e0VarO3 = aISkuPanelViewModelN1.o2()) == null || (jSONObject2 = (JSONObject) e0VarO3.d()) == null) ? null : jSONObject2.getString("defaultImageUrl");
        if (h2Var != null && (aISkuPanelViewModelN0 = h2Var.N0()) != null && (e0VarO2 = aISkuPanelViewModelN0.o2()) != null && (jSONObject = (JSONObject) e0VarO2.d()) != null) {
            string = jSONObject.getString("defaultImageUrl");
        }
        galaxySkuPropertyValue.imagePath = string;
        galaxySkuPropertyValue.isFake = 1;
        arrayList.add(0, galaxySkuPropertyValue);
    }
}
