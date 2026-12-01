package com.aliexpress.android.order.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.AHEAdapterDelegate;
import com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.order.bridge.AEWVAIOrderItemInfo;
import com.aliexpress.android.order.types.CheckBoxState;
import com.aliexpress.android.order.usecase.OrderCheckBoxContext;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.monitor.procedure.ViewToken;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderAHEAdapterDelegate extends AHESnapShotAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b n = new b();

    @Nullable
    public final ke.f l;

    @NotNull
    public final WeakHashMap<AHERootView, com.aliexpress.android.order.viewmodel.m0> m;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderAHEAdapterDelegate$OrderAHEHolder;", "Lcom/aliexpress/anc/core/container/render/AHESnapShotAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/AHESnapShotAdapterDelegate;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class OrderAHEHolder extends AHESnapShotAdapterDelegate.Holder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final l0 o;
        public final /* synthetic */ OrderAHEAdapterDelegate p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderAHEHolder(@NotNull OrderAHEAdapterDelegate orderAHEAdapterDelegate, @NotNull FrameLayout frameLayout, @NotNull OrderAHEAdapterDelegate orderAHEAdapterDelegate2, WeakHashMap weakHashMap) {
            super(orderAHEAdapterDelegate, frameLayout, orderAHEAdapterDelegate, weakHashMap);
            kotlin.jvm.internal.i.f(weakHashMap, "boundViews");
            this.p = orderAHEAdapterDelegate;
            this.o = new l0();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.order.ui.OrderAHEAdapterDelegate$OrderAHEHolder$bindAHE$1] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate.Holder, com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        public final void S(@NotNull AHERootView aHERootView, @Nullable IAncItemModel iAncItemModel, int i, @Nullable List<? extends Object> list) {
            JSONObject jSONObjectO0;
            String strB;
            JSONObject jSONObjectA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "273363504")) {
                iSurgeon.surgeon$dispatch("273363504", new Object[]{this, aHERootView, iAncItemModel, Integer.valueOf(i), list});
                return;
            }
            kotlin.jvm.internal.i.f(aHERootView, "aheRootView");
            com.aliexpress.android.order.viewmodel.h hVar = iAncItemModel instanceof com.aliexpress.android.order.viewmodel.h ? (com.aliexpress.android.order.viewmodel.h) iAncItemModel : null;
            l0 l0Var = this.o;
            l0Var.j(hVar);
            final OrderAHEAdapterDelegate orderAHEAdapterDelegate = this.p;
            l0Var.i(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderAHEAdapterDelegate$OrderAHEHolder$bindAHE$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
                    m837invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m837invoke() throws NoWhenBranchMatchedException {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1010191610")) {
                        iSurgeon2.surgeon$dispatch("1010191610", new Object[]{this});
                    } else {
                        orderAHEAdapterDelegate.B();
                    }
                }
            });
            if (hVar instanceof com.aliexpress.android.order.viewmodel.m0) {
                orderAHEAdapterDelegate.m.put(aHERootView, hVar);
            } else {
                orderAHEAdapterDelegate.m.remove(aHERootView);
            }
            l0Var.e(orderAHEAdapterDelegate.l);
            if (hVar != null && (jSONObjectO0 = hVar.O0()) != null) {
                String floorName = hVar.getFloorName();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-597188758")) {
                    iSurgeon2.surgeon$dispatch("-597188758", new Object[]{this, floorName, jSONObjectO0});
                } else {
                    a aVarA = OrderAHEAdapterDelegate.n.a(jSONObjectO0, floorName);
                    if (aVarA != null && (strB = aVarA.b()) != null && (jSONObjectA = aVarA.a()) != null) {
                        AEWVAIOrderItemInfo.b bVar = AEWVAIOrderItemInfo.b.a;
                        View view = ((RecyclerView.ViewHolder) this).itemView;
                        kotlin.jvm.internal.i.e(view, "itemView");
                        bVar.a(e.a(view), strB, jSONObjectA);
                    }
                }
                String floorName2 = hVar.getFloorName();
                if (kotlin.jvm.internal.i.a(floorName2, "app_omd_smart_business")) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1884876275")) {
                        iSurgeon3.surgeon$dispatch("-1884876275", new Object[]{this, hVar, jSONObjectO0});
                    } else {
                        try {
                            String key = hVar.getData().getKey();
                            kotlin.jvm.internal.i.e(key, "floorVm.data.key");
                            JSONObject jSONObject = jSONObjectO0.getJSONObject("action");
                            String string = jSONObject != null ? jSONObject.getString(DialogData.ActionBtn.ACTION_URL) : null;
                            if (key.length() != 0 && string != null && string.length() != 0) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("scriptKey", key);
                                jSONObject2.put(DialogData.ActionBtn.ACTION_URL, string);
                                jSONObject2.put(AHEWrapperView.DATA, jSONObject.getJSONObject(AHEWrapperView.DATA));
                                EventCenter.b().d(EventBean.build(EventType.build("AEOrderAHEPopupRefresh", 0), jSONObject2));
                                Result.constructor-impl(kotlin.l.a);
                            }
                        } catch (Throwable th) {
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    }
                } else if (kotlin.jvm.internal.i.a(floorName2, "app_omd_order_info_v3_std")) {
                    AEWVAIOrderItemInfo.d dVar = AEWVAIOrderItemInfo.d.a;
                    View view2 = ((RecyclerView.ViewHolder) this).itemView;
                    kotlin.jvm.internal.i.e(view2, "itemView");
                    dVar.a(e.a(view2), jSONObjectO0.getString("orderId"), jSONObjectO0.getJSONObject("transactionRecord"));
                }
            }
            jt.b bVar2 = iAncItemModel instanceof jt.b ? (jt.b) iAncItemModel : null;
            if (bVar2 != null) {
                m mVar = m.a;
                View view3 = ((RecyclerView.ViewHolder) this).itemView;
                kotlin.jvm.internal.i.e(view3, "itemView");
                JSONObject fields = bVar2.getData().getFields();
                mVar.a(view3, fields != null ? fields.getString("cornerMode") : null);
            }
            super.S(aHERootView, iAncItemModel, i, list);
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        @Nullable
        public final r0 d0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1216643481") ? (r0) iSurgeon.surgeon$dispatch("-1216643481", new Object[]{this}) : this.o;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate.Holder
        public final void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) throws NoWhenBranchMatchedException {
            String page;
            AHEngine aHEngineH;
            AHEngine aHEngineH2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "43916398")) {
                iSurgeon.surgeon$dispatch("43916398", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            kotlin.jvm.internal.i.f(aHERootView, "aheRootView");
            aHERootView.setTag(ViewToken.APM_VIEW_TOKEN, "valid_view");
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-82733729");
            OrderAHEAdapterDelegate orderAHEAdapterDelegate = this.p;
            if (zSupport) {
                iSurgeon2.surgeon$dispatch("-82733729", new Object[]{this, jSONObject});
            } else {
                ke.f fVar = orderAHEAdapterDelegate.l;
                if (fVar != null && (page = fVar.getPage()) != null) {
                    if (page.length() <= 0) {
                        page = null;
                    }
                    if (page != null) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("local");
                        if (jSONObject2 == null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("pageName", page);
                            jSONObject.put("local", jSONObject3);
                        } else if (!jSONObject2.containsKey("pageName")) {
                            jSONObject2.put("pageName", page);
                        }
                    }
                }
            }
            AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(d0()).a();
            x0 x0VarM = Z().m();
            if (x0VarM != null && (aHEngineH2 = x0VarM.h()) != null) {
                aHEngineH2.c0();
            }
            x0 x0VarM2 = Z().m();
            if (x0VarM2 != null && (aHEngineH = x0VarM2.h()) != null) {
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                AHETemplateItem aHETemplateItem = aHERootView.getAHETemplateItem();
                Integer numW = W();
                aHEngineH.X(context, aHERootView, aHETemplateItem, jSONObject, numW != null ? numW.intValue() : -1, aHERenderOptionsA);
            }
            nt.e eVar = nt.e.a;
            AHETemplateItem aHETemplateItem2 = aHERootView.getAHETemplateItem();
            String str = aHETemplateItem2 != null ? aHETemplateItem2.name : null;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            eVar.j(0, str);
            r0(aHERootView);
            orderAHEAdapterDelegate.B();
        }

        public final void r0(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-374581663")) {
                iSurgeon.surgeon$dispatch("-374581663", new Object[]{this, viewGroup});
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AHENativeRecyclerView childAt = viewGroup.getChildAt(i);
                if (childAt instanceof AHENativeRecyclerView) {
                    childAt.setNestedScrollingEnabled(false);
                    return;
                } else {
                    if (childAt instanceof ViewGroup) {
                        r0((ViewGroup) childAt);
                    }
                }
            }
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final JSONObject b;

        public a(@Nullable String str, @Nullable JSONObject jSONObject) {
            this.a = str;
            this.b = jSONObject;
        }

        @Nullable
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "391668695") ? (JSONObject) iSurgeon.surgeon$dispatch("391668695", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1604843222") ? (String) iSurgeon.surgeon$dispatch("-1604843222", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1011792988")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1011792988", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2016864275")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2016864275", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            JSONObject jSONObject = this.b;
            return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1882479535")) {
                return (String) iSurgeon.surgeon$dispatch("-1882479535", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("CacheWrite(subId=");
            sb.append(this.a);
            sb.append(", orderItemFields=");
            return android.taobao.windvane.webview.c.b(sb, this.b, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @Nullable
        public final a a(@Nullable JSONObject jSONObject, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "851788890")) {
                return (a) iSurgeon.surgeon$dispatch("851788890", new Object[]{this, str, Boolean.FALSE, jSONObject});
            }
            if (str == null || str.length() == 0) {
                return null;
            }
            if (!str.equals("app_reverse_list_reverse_items_info_new")) {
                str.equals("app_oml_order_item");
                return null;
            }
            String string = jSONObject.getString("reverseOrderLineId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("reverseOrderLineData");
            if (string == null || jSONObject2 == null) {
                return null;
            }
            return new a(string, jSONObject2);
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CheckBoxState.values().length];
            iArr[CheckBoxState.CHECKED.ordinal()] = 1;
            iArr[CheckBoxState.UNCHECKED.ordinal()] = 2;
            iArr[CheckBoxState.DISABLED.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderAHEAdapterDelegate(x0 x0Var, ke.f fVar) {
        super(x0Var);
        kotlin.jvm.internal.i.f(x0Var, "router");
        this.l = fVar;
        this.m = new WeakHashMap<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:62:0x015d A[PHI: r9
      0x015d: PHI (r9v18 android.view.View) = (r9v12 android.view.View), (r9v14 android.view.View), (r9v17 android.view.View) binds: [B:61:0x015b, B:75:0x0181, B:71:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    public final void B() throws NoWhenBranchMatchedException {
        OrderCheckBoxContext orderCheckBoxContextW0;
        WeakReference wRView;
        View view;
        WeakReference wRView2;
        AHERuntimeContext aHERuntimeContext;
        AHERuntimeContext aHERuntimeContext2;
        View viewK;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133975094")) {
            iSurgeon.surgeon$dispatch("1133975094", new Object[]{this});
            return;
        }
        Set<Map.Entry<AHERootView, com.aliexpress.android.order.viewmodel.m0>> setEntrySet = this.m.entrySet();
        kotlin.jvm.internal.i.e(setEntrySet, "orderStatusBindings.entries");
        List listI0 = kotlin.collections.y.i0(setEntrySet);
        if (listI0.isEmpty()) {
            return;
        }
        List<Map.Entry> list = listI0;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((com.aliexpress.android.order.viewmodel.m0) ((Map.Entry) it.next()).getValue());
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                orderCheckBoxContextW0 = null;
                break;
            }
            orderCheckBoxContextW0 = ((com.aliexpress.android.order.viewmodel.m0) it2.next()).W0();
        } while (orderCheckBoxContextW0 == null);
        if (orderCheckBoxContextW0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((com.aliexpress.android.order.viewmodel.m0) it3.next()).Z0());
        }
        List listB = orderCheckBoxContextW0.b(arrayList2);
        int iA = kotlin.collections.h0.a(kotlin.collections.s.m(listB));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : listB) {
            linkedHashMap.put(((x70.b) obj).a(), obj);
        }
        for (Map.Entry entry : list) {
            kotlin.jvm.internal.i.e(entry, "(rootView, viewModel)");
            AHERootView aHERootView = (AHERootView) entry.getKey();
            x70.b bVar = (x70.b) linkedHashMap.get(((com.aliexpress.android.order.viewmodel.m0) entry.getValue()).Z0().a());
            if (bVar != null) {
                kotlin.jvm.internal.i.e(aHERootView, "rootView");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2061688419")) {
                    iSurgeon2.surgeon$dispatch("-2061688419", new Object[]{this, aHERootView, bVar});
                } else {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-786066369")) {
                        view = (View) iSurgeon3.surgeon$dispatch("-786066369", new Object[]{this, aHERootView, "orderStatusCheckboxIcon"});
                    } else {
                        AHEWidgetNode expandWidgetNode = aHERootView.getExpandWidgetNode();
                        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode != null ? expandWidgetNode.queryWidgetNodeByUserId("orderStatusCheckboxIcon") : null;
                        View nativeView = (aHEWidgetNodeQueryWidgetNodeByUserId == null || (aHERuntimeContext2 = aHEWidgetNodeQueryWidgetNodeByUserId.getAHERuntimeContext()) == null || (viewK = aHERuntimeContext2.K()) == null) ? (aHEWidgetNodeQueryWidgetNodeByUserId == null || (wRView = aHEWidgetNodeQueryWidgetNodeByUserId.getWRView()) == null) ? null : (View) wRView.get() : viewK;
                        if (nativeView == null) {
                            AHEWidgetNode flattenWidgetNode = aHERootView.getFlattenWidgetNode();
                            AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId2 = flattenWidgetNode != null ? flattenWidgetNode.queryWidgetNodeByUserId("orderStatusCheckboxIcon") : null;
                            if (aHEWidgetNodeQueryWidgetNodeByUserId2 == null || (aHERuntimeContext = aHEWidgetNodeQueryWidgetNodeByUserId2.getAHERuntimeContext()) == null || (nativeView = aHERuntimeContext.K()) == null) {
                                nativeView = aHEWidgetNodeQueryWidgetNodeByUserId2 != null ? aHEWidgetNodeQueryWidgetNodeByUserId2.getNativeView() : null;
                                if (nativeView == null) {
                                    view = (aHEWidgetNodeQueryWidgetNodeByUserId2 == null || (wRView2 = aHEWidgetNodeQueryWidgetNodeByUserId2.getWRView()) == null) ? null : (View) wRView2.get();
                                } else {
                                    view = nativeView;
                                }
                            } else {
                                view = nativeView;
                            }
                        } else {
                            view = nativeView;
                        }
                    }
                    int i2 = c.a[bVar.b().ordinal()];
                    if (i2 == 1) {
                        i = 2131233568;
                    } else if (i2 == 2) {
                        i = 2131233569;
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i = 2131233482;
                    }
                    if (view != null) {
                        view.setBackgroundColor(0);
                    }
                    if (view != null) {
                        view.setBackgroundResource(i);
                    }
                    if (view != null) {
                        view.setEnabled(bVar.b() != CheckBoxState.DISABLED);
                    }
                }
            }
        }
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    public final boolean v(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152316919")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1152316919", new Object[]{this, iAncItemModel})).booleanValue();
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "viewModel");
        com.aliexpress.android.order.viewmodel.h hVar = iAncItemModel instanceof com.aliexpress.android.order.viewmodel.h ? (com.aliexpress.android.order.viewmodel.h) iAncItemModel : null;
        return hVar == null ? super.v(iAncItemModel) : kotlin.jvm.internal.i.a(hVar.getFloorType(), IGlobalHouyiService.Constant.TYPE_AHE);
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    public final AHEAdapterDelegate.AHEHolder w(FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-796391225") ? (AHESnapShotAdapterDelegate.Holder) iSurgeon.surgeon$dispatch("-796391225", new Object[]{this, frameLayout}) : new OrderAHEHolder(this, frameLayout, this, A());
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    @NotNull
    public final String y(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625938940")) {
            return (String) iSurgeon.surgeon$dispatch("625938940", new Object[]{this, iAncItemModel});
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "viewModel");
        com.aliexpress.android.order.viewmodel.h hVar = iAncItemModel instanceof com.aliexpress.android.order.viewmodel.h ? (com.aliexpress.android.order.viewmodel.h) iAncItemModel : null;
        String strP0 = hVar != null ? hVar.P0() : null;
        return (strP0 == null || strP0.length() == 0) ? super.y(iAncItemModel) : strP0;
    }
}
