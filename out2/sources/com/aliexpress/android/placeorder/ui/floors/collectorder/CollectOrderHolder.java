package com.aliexpress.android.placeorder.ui.floors.collectorder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.collectorder.CollectOrderData;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/placeorder/viewmodel/b;", "Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter$c;", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CollectOrderHolder extends ANCHolder<com.aliexpress.android.placeorder.viewmodel.b> implements CollectOrderItemAdapter.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;

    @NotNull
    public final ImageView b;

    @NotNull
    public final TextView c;

    @NotNull
    public final TextView d;

    @NotNull
    public final RecyclerView e;

    @NotNull
    public final View f;

    @Nullable
    public CollectOrderItemAdapter g;

    @Nullable
    public g80.a h;

    @NotNull
    public final a i;
    public int j;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public JSONArray a;

        @Nullable
        public JSONObject b;

        @Nullable
        public CollectOrderData.ProductFusion c;

        public final void a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1587167767")) {
                iSurgeon.surgeon$dispatch("1587167767", new Object[]{this, jSONObject});
                return;
            }
            JSONArray jSONArray = this.a;
            if (jSONArray != null) {
                jSONArray.remove(jSONObject);
            }
        }

        public final void b(@Nullable CollectOrderData.ProductFusion productFusion) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-950138627")) {
                iSurgeon.surgeon$dispatch("-950138627", new Object[]{this, productFusion});
            } else {
                this.c = productFusion;
                this.a = productFusion != null ? productFusion.fusionItems : null;
            }
        }

        @Nullable
        public final CollectOrderData.ProductFusion c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1382679215") ? (CollectOrderData.ProductFusion) iSurgeon.surgeon$dispatch("-1382679215", new Object[]{this}) : this.c;
        }

        @Nullable
        public final JSONArray d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1441504663") ? (JSONArray) iSurgeon.surgeon$dispatch("1441504663", new Object[]{this}) : this.a;
        }

        @Nullable
        public final JSONObject e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "133602640") ? (JSONObject) iSurgeon.surgeon$dispatch("133602640", new Object[]{this}) : this.b;
        }

        public final void f(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1433703342")) {
                iSurgeon.surgeon$dispatch("1433703342", new Object[]{this, jSONObject});
            } else {
                this.b = jSONObject;
            }
        }
    }

    public CollectOrderHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131366105);
        i.e(viewFindViewById, "itemView.findViewById(R.id.root_container)");
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131364110);
        i.e(viewFindViewById2, "itemView.findViewById(R.id.iv_background)");
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131368062);
        i.e(viewFindViewById3, "itemView.findViewById(R.id.tv_title)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131368026);
        i.e(viewFindViewById4, "itemView.findViewById(R.id.tv_subtitle)");
        this.d = (TextView) viewFindViewById4;
        RecyclerView recyclerViewFindViewById = view.findViewById(2131366155);
        i.e(recyclerViewFindViewById, "itemView.findViewById(R.id.rv_items)");
        this.e = recyclerViewFindViewById;
        View viewFindViewById5 = view.findViewById(2131362370);
        i.e(viewFindViewById5, "itemView.findViewById(R.id.bottom_divider)");
        this.f = viewFindViewById5;
        this.i = new a();
        this.j = -1;
    }

    @Override // com.aliexpress.android.placeorder.ui.floors.collectorder.CollectOrderItemAdapter.c
    public final void B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129984330")) {
            iSurgeon.surgeon$dispatch("129984330", new Object[]{this});
        } else {
            T(false);
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.floors.collectorder.CollectOrderItemAdapter.c
    public final void N(int i, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952213985")) {
            iSurgeon.surgeon$dispatch("-952213985", new Object[]{this, jSONObject, Integer.valueOf(i)});
        } else {
            this.i.a(jSONObject);
        }
    }

    public final void S(boolean z, com.aliexpress.android.placeorder.viewmodel.b bVar) {
        JSONObject fields;
        JSONObject jSONObject;
        int length;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1160533379")) {
            iSurgeon.surgeon$dispatch("-1160533379", new Object[]{this, Boolean.valueOf(z), bVar});
            return;
        }
        a aVar = this.i;
        JSONArray jSONArrayD = aVar.d();
        CollectOrderData.ProductFusion productFusionC = aVar.c();
        JSONObject jSONObjectE = aVar.e();
        int size = jSONArrayD != null ? jSONArrayD.size() : 0;
        if (size < (z ? bVar.c1().showMinLimit : 1)) {
            T(false);
            return;
        }
        T(true);
        int iMin = Math.min(size, bVar.c1().showMaxLimit);
        i.c(jSONArrayD);
        List listSubList = jSONArrayD.subList(0, iMin);
        i.e(listSubList, "data!!.subList(0, endIndex)");
        JSONArray jSONArray = new JSONArray(y.j0(listSubList));
        LinkedHashMap linkedHashMap = null;
        if (jSONObjectE != null && !jSONObjectE.isEmpty()) {
            for (Object obj : jSONArray) {
                JSONObject jSONObject4 = obj instanceof JSONObject ? (JSONObject) obj : null;
                String string = (jSONObject4 == null || (jSONObject3 = jSONObject4.getJSONObject("productBaseView")) == null) ? null : jSONObject3.getString("skuId");
                JSONObject jSONObject5 = jSONObjectE.getJSONObject(((jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("productBaseView")) == null) ? null : jSONObject2.getString("itemId")) + '_' + string);
                if (jSONObject4 != null) {
                    jSONObject4.put("available", jSONObject5 != null ? jSONObject5.get("available") : null);
                }
                if (jSONObject4 != null) {
                    jSONObject4.put("selected", jSONObject5 != null ? jSONObject5.get("selected") : null);
                }
            }
        }
        if (this.j < 0) {
            int i = -1;
            for (Object obj2 : jSONArray) {
                JSONObject jSONObject6 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                JSONArray jSONArray2 = jSONObject6 != null ? jSONObject6.getJSONArray("priceViews") : null;
                if (jSONArray2 != null && jSONArray2.size() >= 2) {
                    JSONObject jSONObject7 = jSONArray2.getJSONObject(0);
                    String string2 = jSONObject7 != null ? jSONObject7.getString("formattedAmount") : null;
                    JSONObject jSONObject8 = jSONArray2.getJSONObject(1);
                    String string3 = jSONObject8 != null ? jSONObject8.getString("formattedAmount") : null;
                    if (string2 != null && string3 != null && (length = string3.length() + string2.length()) > i) {
                        i = length;
                    }
                }
            }
            this.j = i > 12 ? 2 : 1;
        }
        if (this.g == null) {
            g80.a aVar2 = this.h;
            i.c(aVar2);
            this.g = new CollectOrderItemAdapter(bVar, aVar2, this);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.ViewHolder) this).itemView.getContext(), 0, false);
            RecyclerView recyclerView = this.e;
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(this.g);
        }
        CollectOrderItemAdapter collectOrderItemAdapter = this.g;
        if (collectOrderItemAdapter != null) {
            JSONObject jSONObject9 = productFusionC != null ? productFusionC.recommendGlobalData : null;
            JSONObject jSONObject10 = productFusionC != null ? productFusionC.trace : null;
            collectOrderItemAdapter.refresh(jSONArray, jSONObject9, jSONObject10 != null ? jSONObject10 : null, productFusionC != null ? productFusionC.dxTemplate : null, bVar.c1().allItemDisable, Integer.valueOf(this.j));
        }
        int size2 = jSONArray.size();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "250970323")) {
            iSurgeon2.surgeon$dispatch("250970323", new Object[]{this, bVar, Integer.valueOf(size2)});
            return;
        }
        g gVarT0 = bVar.T0();
        f fVarE = gVarT0 != null ? gVarT0.e() : null;
        if (fVarE == null) {
            fVarE = null;
        }
        if (fVarE == null) {
            return;
        }
        IGalaxyComponent data = bVar.getData();
        JSONObject jSONObject11 = (data == null || (fields = data.getFields()) == null || (jSONObject = fields.getJSONObject("utParams")) == null) ? null : jSONObject.getJSONObject("args");
        if (jSONObject11 != null) {
            linkedHashMap = new LinkedHashMap(h0.a(jSONObject11.size()));
            for (Map.Entry entry : jSONObject11.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue().toString());
            }
        }
        String page = fVarE.getPage();
        String strJ = ke.i.j(fVarE, fVarE.getSPM_B(), "collect_order_expose", InitSecurityBridge.BLANK_STRING);
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("item_size", String.valueOf(size2))});
        if (linkedHashMap != null) {
            linkedHashMapK.putAll(linkedHashMap);
        }
        l lVar = l.a;
        ke.i.e(page, "collect_order_expose", strJ, linkedHashMapK);
    }

    public final void T(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693050052")) {
            iSurgeon.surgeon$dispatch("-1693050052", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        View view = this.f;
        if (z) {
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = -2;
            view.setVisibility(0);
        } else {
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = 0;
            view.setVisibility(8);
        }
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        com.aliexpress.android.placeorder.viewmodel.b bVar = (com.aliexpress.android.placeorder.viewmodel.b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583062737")) {
            iSurgeon.surgeon$dispatch("583062737", new Object[]{this, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        g80.a aVar2 = new g80.a();
        aVar2.b(bVar);
        this.h = aVar2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "97038112")) {
            iSurgeon2.surgeon$dispatch("97038112", new Object[]{this, bVar});
        } else {
            String strB1 = bVar.b1();
            RemoteImageView remoteImageView = this.b;
            if (strB1 == null || w.E(strB1)) {
                remoteImageView.setVisibility(8);
            } else {
                if (remoteImageView instanceof RemoteImageView) {
                    i.d(remoteImageView, "null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
                    RemoteImageView remoteImageView2 = remoteImageView;
                    remoteImageView2.load(strB1);
                    remoteImageView2.setMaxHeight(d.b(210.0f, remoteImageView2.getContext()));
                }
                remoteImageView.setVisibility(0);
            }
        }
        CollectOrderData collectOrderDataC1 = bVar.c1();
        if (collectOrderDataC1 == null) {
            T(false);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1149116858")) {
            iSurgeon3.surgeon$dispatch("-1149116858", new Object[]{this, bVar});
        } else {
            String strD1 = bVar.d1();
            TextView textView = this.c;
            if (strD1 == null || w.E(strD1)) {
                textView.setVisibility(8);
            } else {
                textView.setText(com.aliexpress.htmlspannable.a.a(textView, strD1));
                textView.setVisibility(0);
            }
            String strE1 = bVar.e1();
            TextView textView2 = this.d;
            if (strE1 == null || w.E(strE1)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(com.aliexpress.htmlspannable.a.a(textView2, strE1));
                textView2.setVisibility(0);
            }
        }
        JSONObject jSONObject = collectOrderDataC1.itemUpdateInfo;
        a aVar3 = this.i;
        aVar3.f(jSONObject);
        if (!collectOrderDataC1.flush) {
            S(false, bVar);
            return;
        }
        CollectOrderData.ProductFusion productFusion = collectOrderDataC1.getProductFusion();
        JSONArray jSONArray = productFusion != null ? productFusion.fusionItems : null;
        aVar3.b(productFusion);
        if (jSONArray == null || jSONArray.isEmpty()) {
            T(false);
        } else {
            S(true, bVar);
        }
        collectOrderDataC1.flush = false;
    }
}
