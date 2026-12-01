package com.aliexpress.android.moduleaidetail.ui.shipping;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.component.ship.service.IShippingService;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.service.nav.Nav;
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
public final class AIShippingProvider extends st.a<f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final j50.a a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/shipping/AIShippingProvider$AIShippingHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/shipping/f;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AIShippingHolder extends AIDetailBaseHolder<f> {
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

        public AIShippingHolder(@NotNull final View view, @Nullable j50.a aVar) {
            super(view, aVar);
            this.e = kotlin.f.b(new kv1.a<IShippingService>() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.AIShippingProvider$AIShippingHolder$shippingService$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final IShippingService m749invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-62931042") ? (IShippingService) iSurgeon.surgeon$dispatch("-62931042", new Object[]{this}) : (IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class);
                }
            });
            this.g = kotlin.f.b(new kv1.a<he0.b>() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.AIShippingProvider$AIShippingHolder$shippingEngine$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public static final class a implements he0.a {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    public final /* synthetic */ AIShippingProvider.AIShippingHolder a;
                    public final /* synthetic */ View b;

                    public a(AIShippingProvider.AIShippingHolder aIShippingHolder, View view) {
                        this.a = aIShippingHolder;
                        this.b = view;
                    }

                    @Override // he0.a
                    public final void a(@NotNull SelectedShippingInfo selectedShippingInfo) {
                        e0<SelectedShippingInfo> e0VarX0;
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1200302550")) {
                            iSurgeon.surgeon$dispatch("1200302550", new Object[]{this, selectedShippingInfo});
                            return;
                        }
                        i.f(selectedShippingInfo, "selectedShippingInfo");
                        AIShippingProvider.AIShippingHolder aIShippingHolder = this.a;
                        f fVar = aIShippingHolder.f;
                        if (fVar == null) {
                            return;
                        }
                        AIProductDetailViewModel aIProductDetailViewModelN0 = fVar.N0();
                        String strV0 = fVar.V0();
                        SelectedShippingInfo selectedShippingInfo2 = (SelectedShippingInfo) fVar.X0().d();
                        SelectedShippingInfo selectedShippingInfo3 = null;
                        Nav.d(this.b.getContext()).C(aIProductDetailViewModelN0.A1(strV0, selectedShippingInfo2 != null ? selectedShippingInfo2.getSelectedShippingCode() : null)).z("https://m.aliexpress.com/app/shipping.htm");
                        p50.b bVar = p50.b.a;
                        f fVar2 = aIShippingHolder.f;
                        if (fVar2 != null && (e0VarX0 = fVar2.X0()) != null) {
                            selectedShippingInfo3 = (SelectedShippingInfo) e0VarX0.d();
                        }
                        bVar.b(selectedShippingInfo3, "DetailShipping_clk_v2", 0, null, bVar.a(selectedShippingInfo));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final he0.b m748invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1628083947")) {
                        return (he0.b) iSurgeon.surgeon$dispatch("1628083947", new Object[]{this});
                    }
                    IShippingService iShippingServiceY = AIShippingProvider.AIShippingHolder.Y(this.this$0);
                    if (iShippingServiceY == null) {
                        return null;
                    }
                    Context context = view.getContext();
                    i.e(context, "itemView.context");
                    return iShippingServiceY.getShippingViewEngine(context, 2, new a(this.this$0, view));
                }
            });
            this.h = new ArrayList<>();
            this.i = true;
        }

        public static void X(f fVar, AIShippingHolder aIShippingHolder, FrameLayout frameLayout, SelectedShippingInfo selectedShippingInfo) {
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
            if (InstrumentAPI.support(iSurgeon, "1371188901")) {
                iSurgeon.surgeon$dispatch("1371188901", new Object[]{fVar, aIShippingHolder, frameLayout, selectedShippingInfo});
                return;
            }
            i.f(aIShippingHolder, "this$0");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject fields = fVar.getData().getFields();
            if (fields != null) {
                jSONObject2.putAll(fields);
            }
            jSONObject2.put("newVersion", "true");
            ISurgeon iSurgeon2 = $surgeonFlag;
            he0.b bVar = InstrumentAPI.support(iSurgeon2, "-1737980619") ? (he0.b) iSurgeon2.surgeon$dispatch("-1737980619", new Object[]{aIShippingHolder}) : (he0.b) aIShippingHolder.g.getValue();
            if (bVar != null) {
                bVar.c(selectedShippingInfo, jSONObject2);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            String string2 = null;
            if (InstrumentAPI.support(iSurgeon3, "-1812400953")) {
                iSurgeon3.surgeon$dispatch("-1812400953", new Object[]{aIShippingHolder, selectedShippingInfo});
            } else if (x50.a.a.b()) {
                String string3 = (selectedShippingInfo == null || (bizDataMap = selectedShippingInfo.getBizDataMap()) == null || (obj = bizDataMap.get("deliveryOptionCode")) == null) ? null : obj.toString();
                ArrayList<String> arrayList = aIShippingHolder.h;
                if (!arrayList.contains(string3)) {
                    arrayList.add(string3);
                    p50.b bVar2 = p50.b.a;
                    String str = bVar2.a(selectedShippingInfo) ? "logistics_empty_exp_v2" : "DetailShipping_v2";
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1691976111")) {
                        string = (String) iSurgeon4.surgeon$dispatch("1691976111", new Object[]{aIShippingHolder});
                    } else {
                        f fVar2 = aIShippingHolder.f;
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
            if (InstrumentAPI.support(iSurgeon5, "558511775")) {
                iSurgeon5.surgeon$dispatch("558511775", new Object[]{aIShippingHolder, fVar, selectedShippingInfo, context});
                return;
            }
            if (aIShippingHolder.i) {
                JSONObject dataRoot = fVar.getDataRoot();
                if (dataRoot != null && (jSONObject = dataRoot.getJSONObject("itemTagInfo")) != null) {
                    string2 = jSONObject.getString("xdays");
                }
                zBooleanValue = i.a(string2, "true");
            } else {
                zBooleanValue = (selectedShippingInfo == null || (xdays = selectedShippingInfo.getXdays()) == null) ? false : xdays.booleanValue();
            }
            if (!zBooleanValue || aIShippingHolder.j) {
                return;
            }
            aIShippingHolder.j = true;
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

        public static final IShippingService Y(AIShippingHolder aIShippingHolder) {
            aIShippingHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2138412486") ? (IShippingService) iSurgeon.surgeon$dispatch("2138412486", new Object[]{aIShippingHolder}) : (IShippingService) aIShippingHolder.e.getValue();
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            l lVar;
            Object obj;
            View viewE;
            final f fVar = (f) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "950451752")) {
                iSurgeon.surgeon$dispatch("950451752", new Object[]{this, fVar});
                return;
            }
            if (fVar == null) {
                return;
            }
            this.f = fVar;
            ViewGroup viewGroup = (ViewGroup) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363547);
            RemoteImageView remoteImageViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364402);
            final FrameLayout frameLayout = (FrameLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363548);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "565006005")) {
                iSurgeon2.surgeon$dispatch("565006005", new Object[]{this, fVar});
            } else {
                View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363353);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                JSONObject fields = fVar.getData().getFields();
                boolean zA = i.a(fields != null ? fields.getString("localFake") : null, "true");
                if (z.a.c1() && zA) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                    JSONObject fields2 = fVar.getData().getFields();
                    boolean zA2 = i.a(fields2 != null ? fields2.getString("needShipInfo") : null, "true");
                    View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363354);
                    if (zA2) {
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(0);
                        }
                        JSONObject fields3 = fVar.getData().getFields();
                        String string = fields3 != null ? fields3.getString("fakeIcon") : null;
                        RemoteImageView remoteImageViewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364220);
                        if (remoteImageViewFindViewById2 != null) {
                            remoteImageViewFindViewById2.load(string);
                        }
                        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131367361);
                        JSONObject fields4 = fVar.getData().getFields();
                        String string2 = fields4 != null ? fields4.getString("fakeTitleColor") : null;
                        if (textView != null) {
                            try {
                                textView.setTextColor(Color.parseColor(string2));
                                lVar = l.a;
                            } catch (Throwable th) {
                                obj = Result.constructor-impl(g.a(th));
                            }
                        } else {
                            lVar = null;
                        }
                        obj = Result.constructor-impl(lVar);
                        if (Result.exceptionOrNull-impl(obj) != null && textView != null) {
                            textView.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
                        }
                    } else if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                }
            }
            String strW0 = fVar.W0();
            if (strW0 != null) {
                remoteImageViewFindViewById.load(strW0);
            }
            ViewGroup.LayoutParams layoutParams = remoteImageViewFindViewById.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                if (z.a.d1()) {
                    layoutParams2.topMargin = (int) TypedValue.applyDimension(1, 15.0f, ((RecyclerView.ViewHolder) this).itemView.getResources().getDisplayMetrics());
                } else {
                    layoutParams2.topMargin = (int) TypedValue.applyDimension(1, 3.0f, ((RecyclerView.ViewHolder) this).itemView.getResources().getDisplayMetrics());
                }
                remoteImageViewFindViewById.setLayoutParams(layoutParams2);
            }
            String strU0 = fVar.U0();
            if (strU0 != null && strU0.length() != 0) {
                try {
                    viewGroup.setBackgroundColor(Color.parseColor(fVar.U0()));
                    Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
            }
            Boolean bool = (Boolean) fVar.N0().X2().m().d();
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                JSONObject fields5 = fVar.getData().getFields();
                if ((fields5 != null ? fields5.getJSONObject("freightInfo") : null) != null) {
                    fVar.Y0();
                }
            }
            if (frameLayout.getChildCount() == 0) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                he0.b bVar = InstrumentAPI.support(iSurgeon3, "-1737980619") ? (he0.b) iSurgeon3.surgeon$dispatch("-1737980619", new Object[]{this}) : (he0.b) this.g.getValue();
                if (bVar != null && (viewE = bVar.e()) != null) {
                    frameLayout.addView(viewE);
                }
            }
            x context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            x xVar = context instanceof x ? context : null;
            if (xVar == null) {
                return;
            }
            fVar.X0().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.d
                public final void onChanged(Object obj2) {
                    AIShippingProvider.AIShippingHolder.X(fVar, this, frameLayout, (SelectedShippingInfo) obj2);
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
                } catch (Throwable th3) {
                    Result.constructor-impl(g.a(th3));
                }
            }
            this.i = false;
        }
    }

    public AIShippingProvider(@Nullable j50.a aVar) {
        this.a = aVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1788688110")) {
            return (AIShippingHolder) iSurgeon.surgeon$dispatch("-1788688110", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558688, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new AIShippingHolder(viewB, this.a);
    }
}
