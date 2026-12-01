package com.aliexpress.android.moduleaidetail.ui.shipping;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ship.service.IShippingService;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AIMiniShippingProvider extends st.a<f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final j50.a a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/shipping/AIMiniShippingProvider$AIMiniShippingHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/shipping/f;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AIMiniShippingHolder extends AIDetailBaseHolder<f> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final kotlin.e e;

        @Nullable
        public f f;

        @NotNull
        public final kotlin.e g;

        @NotNull
        public final ArrayList<String> h;
        public boolean i;
        public boolean j;

        public AIMiniShippingHolder(@NotNull final View view, @Nullable j50.a aVar) {
            super(view, aVar);
            this.e = kotlin.f.b(new kv1.a<IShippingService>() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.AIMiniShippingProvider$AIMiniShippingHolder$shippingService$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final IShippingService m747invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1003899966") ? (IShippingService) iSurgeon.surgeon$dispatch("1003899966", new Object[]{this}) : (IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class);
                }
            });
            this.g = kotlin.f.b(new kv1.a<he0.b>() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.AIMiniShippingProvider$AIMiniShippingHolder$shippingEngine$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public static final class a implements he0.a {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // he0.a
                    public final void a(@NotNull SelectedShippingInfo selectedShippingInfo) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-857622218")) {
                            iSurgeon.surgeon$dispatch("-857622218", new Object[]{this, selectedShippingInfo});
                        } else {
                            i.f(selectedShippingInfo, "selectedShippingInfo");
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final he0.b m746invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1644521909")) {
                        return (he0.b) iSurgeon.surgeon$dispatch("-1644521909", new Object[]{this});
                    }
                    IShippingService iShippingServiceY = AIMiniShippingProvider.AIMiniShippingHolder.Y(this.this$0);
                    if (iShippingServiceY == null) {
                        return null;
                    }
                    Context context = view.getContext();
                    i.e(context, "itemView.context");
                    return iShippingServiceY.getShippingViewEngine(context, 2, new a());
                }
            });
            this.h = new ArrayList<>();
            this.i = true;
        }

        public static void X(f fVar, AIMiniShippingHolder aIMiniShippingHolder, AHETemplateItem aHETemplateItem, FrameLayout frameLayout, SelectedShippingInfo selectedShippingInfo) {
            String string;
            AIProductDetailViewModel aIProductDetailViewModelN0;
            SkuStateManager skuStateManagerX2;
            e0<c60.c> e0VarV;
            c60.c cVar;
            Map<String, Object> bizDataMap;
            Object obj;
            boolean zBooleanValue;
            Boolean xdays;
            SharedPreferences.Editor editorEdit;
            SharedPreferences.Editor editorPutInt;
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1404996157")) {
                iSurgeon.surgeon$dispatch("1404996157", new Object[]{fVar, aIMiniShippingHolder, aHETemplateItem, frameLayout, selectedShippingInfo});
                return;
            }
            i.f(aIMiniShippingHolder, "this$0");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject fields = fVar.getData().getFields();
            if (fields != null) {
                jSONObject2.putAll(fields);
            }
            jSONObject2.put("newVersion", "true");
            ISurgeon iSurgeon2 = $surgeonFlag;
            he0.b bVar = InstrumentAPI.support(iSurgeon2, "1269009557") ? (he0.b) iSurgeon2.surgeon$dispatch("1269009557", new Object[]{aIMiniShippingHolder}) : (he0.b) aIMiniShippingHolder.g.getValue();
            if (bVar != null) {
                bVar.b(selectedShippingInfo, jSONObject2, aHETemplateItem);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            String string2 = null;
            if (InstrumentAPI.support(iSurgeon3, "-790039513")) {
                iSurgeon3.surgeon$dispatch("-790039513", new Object[]{aIMiniShippingHolder, selectedShippingInfo});
            } else if (x50.a.a.b()) {
                String string3 = (selectedShippingInfo == null || (bizDataMap = selectedShippingInfo.getBizDataMap()) == null || (obj = bizDataMap.get("deliveryOptionCode")) == null) ? null : obj.toString();
                ArrayList<String> arrayList = aIMiniShippingHolder.h;
                if (!arrayList.contains(string3)) {
                    arrayList.add(string3);
                    p50.b bVar2 = p50.b.a;
                    String str = bVar2.a(selectedShippingInfo) ? "logistics_empty_exp_v2" : "DetailShipping_v2";
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1127954161")) {
                        string = (String) iSurgeon4.surgeon$dispatch("-1127954161", new Object[]{aIMiniShippingHolder});
                    } else {
                        f fVar2 = aIMiniShippingHolder.f;
                        if (fVar2 == null || (aIProductDetailViewModelN0 = fVar2.N0()) == null || (skuStateManagerX2 = aIProductDetailViewModelN0.X2()) == null || (e0VarV = skuStateManagerX2.v()) == null || (cVar = (c60.c) e0VarV.d()) == null || (string = Integer.valueOf(cVar.h()).toString()) == null) {
                            string = "null";
                        }
                    }
                    bVar2.b(selectedShippingInfo, str, 1, string, bVar2.a(selectedShippingInfo));
                }
            }
            Context context = frameLayout.getContext();
            i.e(context, "engineContainer.context");
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1842830847")) {
                iSurgeon5.surgeon$dispatch("1842830847", new Object[]{aIMiniShippingHolder, fVar, selectedShippingInfo, context});
                return;
            }
            if (aIMiniShippingHolder.i) {
                JSONObject dataRoot = fVar.getDataRoot();
                if (dataRoot != null && (jSONObject = dataRoot.getJSONObject("itemTagInfo")) != null) {
                    string2 = jSONObject.getString("xdays");
                }
                zBooleanValue = i.a(string2, "true");
            } else {
                zBooleanValue = (selectedShippingInfo == null || (xdays = selectedShippingInfo.getXdays()) == null) ? false : xdays.booleanValue();
            }
            if (!zBooleanValue || aIMiniShippingHolder.j) {
                return;
            }
            aIMiniShippingHolder.j = true;
            SharedPreferences sharedPreferences = context.getSharedPreferences("detail_working_day", 0);
            int i = sharedPreferences != null ? sharedPreferences.getInt("workingDayViewCount", 0) : 0;
            if (i < 10000) {
                i++;
            }
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutInt = editorEdit.putInt("workingDayViewCount", i)) == null) {
                return;
            }
            editorPutInt.apply();
        }

        public static final IShippingService Y(AIMiniShippingHolder aIMiniShippingHolder) {
            aIMiniShippingHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1550181786") ? (IShippingService) iSurgeon.surgeon$dispatch("-1550181786", new Object[]{aIMiniShippingHolder}) : (IShippingService) aIMiniShippingHolder.e.getValue();
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            final AHETemplateItem aHETemplateItem;
            View viewE;
            final f fVar = (f) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1045370248")) {
                iSurgeon.surgeon$dispatch("1045370248", new Object[]{this, fVar});
                return;
            }
            if (fVar == null) {
                return;
            }
            this.f = fVar;
            FrameLayout frameLayout = (FrameLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363521);
            RemoteImageView remoteImageViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364298);
            final FrameLayout frameLayout2 = (FrameLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363522);
            String strW0 = fVar.W0();
            if (strW0 != null) {
                remoteImageViewFindViewById.load(strW0);
            }
            String strU0 = fVar.U0();
            if (strU0 != null && strU0.length() != 0) {
                try {
                    frameLayout.setBackgroundColor(Color.parseColor(fVar.U0()));
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            Boolean bool = (Boolean) fVar.N0().X2().m().d();
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                JSONObject fields = fVar.getData().getFields();
                if ((fields != null ? fields.getJSONObject("freightInfo") : null) != null) {
                    fVar.Y0();
                }
            }
            if (frameLayout2.getChildCount() == 0) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                he0.b bVar = InstrumentAPI.support(iSurgeon2, "1269009557") ? (he0.b) iSurgeon2.surgeon$dispatch("1269009557", new Object[]{this}) : (he0.b) this.g.getValue();
                if (bVar != null && (viewE = bVar.e()) != null) {
                    frameLayout2.addView(viewE);
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2133864205")) {
                aHETemplateItem = (AHETemplateItem) iSurgeon3.surgeon$dispatch("2133864205", new Object[]{this, fVar});
            } else {
                String aheName = fVar.getAheName();
                String aheUrl = fVar.getAheUrl();
                if (aheName == null || aheName.length() == 0) {
                    aHETemplateItem = null;
                } else {
                    AHETemplateItem aHETemplateItem2 = new AHETemplateItem();
                    aHETemplateItem2.name = aheName;
                    aHETemplateItem2.version = fVar.T0();
                    if (aheUrl == null) {
                        aheUrl = InitSecurityBridge.BLANK_STRING;
                    }
                    aHETemplateItem2.templateUrl = aheUrl;
                    aHETemplateItem = aHETemplateItem2;
                }
            }
            x context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            x xVar = context instanceof x ? context : null;
            if (xVar == null) {
                return;
            }
            fVar.X0().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.c
                public final void onChanged(Object obj) {
                    AIMiniShippingProvider.AIMiniShippingHolder aIMiniShippingHolder = this;
                    AHETemplateItem aHETemplateItem3 = aHETemplateItem;
                    AIMiniShippingProvider.AIMiniShippingHolder.X(fVar, aIMiniShippingHolder, aHETemplateItem3, frameLayout2, (SelectedShippingInfo) obj);
                }
            });
            if (this.i) {
                try {
                    c60.c cVarU = fVar.N0().X2().u();
                    LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("skuId", cVarU != null ? cVarU.f() : null)});
                    HashMap map = (HashMap) fVar.N0().p2().d();
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.putAll(linkedHashMapK);
                    fVar.N0().p2().m(map);
                    Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
            }
            this.i = false;
        }
    }

    public AIMiniShippingProvider(@Nullable j50.a aVar) {
        this.a = aVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549960795")) {
            return (AIMiniShippingHolder) iSurgeon.surgeon$dispatch("549960795", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558686, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new AIMiniShippingHolder(viewB, this.a);
    }
}
