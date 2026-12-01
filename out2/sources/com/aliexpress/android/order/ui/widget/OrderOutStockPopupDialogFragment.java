package com.aliexpress.android.order.ui.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/OrderOutStockPopupDialogFragment;", "Lcom/aliexpress/android/order/ui/widget/v;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderOutStockPopupDialogFragment extends v implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a g = new a();

    @Nullable
    public AHETemplateItem a;

    @Nullable
    public ViewGroup b;

    @Nullable
    public JSONObject c;

    @Nullable
    public JSONObject d;

    @Nullable
    public AHERootView e;

    @NotNull
    public final kotlin.e f = kotlin.f.b(new kv1.a<x0>() { // from class: com.aliexpress.android.order.ui.widget.OrderOutStockPopupDialogFragment$aheEngine$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x0 m859invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-806763645") ? (x0) iSurgeon.surgeon$dispatch("-806763645", new Object[]{this}) : new x0(com.lazada.msg.ui.component.translationpanel.i.a("order", true));
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final AHERootView a(a aVar, x0 x0Var, AHETemplateItem aHETemplateItem, ViewGroup viewGroup) {
            Object obj;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "763464956")) {
                return (AHERootView) iSurgeon.surgeon$dispatch("763464956", new Object[]{aVar, x0Var, aHETemplateItem, viewGroup});
            }
            if (viewGroup == null) {
                com.aliexpress.service.utils.l.c("OrderOutStockPopupDialogFragment", "Failed to create ahe view", new Object[0]);
                return null;
            }
            try {
                f0 f0VarD = x0Var.d(viewGroup.getContext(), viewGroup, aHETemplateItem);
                obj = Result.constructor-impl(!f0VarD.c() ? (AHERootView) f0VarD.a : null);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            AHERootView aHERootView = (AHERootView) (Result.isFailure-impl(obj) ? null : obj);
            if (aHERootView != null) {
                aHERootView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                viewGroup.addView(aHERootView);
            }
            return aHERootView;
        }

        public final boolean b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1943187762") ? ((Boolean) iSurgeon.surgeon$dispatch("1943187762", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "AEOrderMergePayOutOfStockPopupCloseAction");
        }

        @NotNull
        public final OrderOutStockPopupDialogFragment c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1993871950")) {
                return (OrderOutStockPopupDialogFragment) iSurgeon.surgeon$dispatch("-1993871950", new Object[]{this, str});
            }
            OrderOutStockPopupDialogFragment orderOutStockPopupDialogFragment = new OrderOutStockPopupDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("serverData", str);
            orderOutStockPopupDialogFragment.setArguments(bundle);
            return orderOutStockPopupDialogFragment;
        }

        @Nullable
        public final AHETemplateItem d(@Nullable JSONObject jSONObject) {
            JSONObject jSONObject2;
            JSONObject jSONObject3;
            JSONObject jSONObject4;
            JSONObject jSONObject5;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2128662120")) {
                return (AHETemplateItem) iSurgeon.surgeon$dispatch("2128662120", new Object[]{this, jSONObject});
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1190621071")) {
                jSONObject2 = (JSONObject) iSurgeon2.surgeon$dispatch("-1190621071", new Object[]{this, jSONObject});
            } else {
                jSONObject2 = (jSONObject == null || (jSONObject3 = jSONObject.getJSONObject("module")) == null || (jSONObject4 = jSONObject3.getJSONObject("field")) == null || (jSONObject5 = jSONObject4.getJSONObject(AHEWrapperView.TEMPLATE)) == null) ? null : jSONObject5.getJSONObject("extend");
            }
            if (jSONObject2 == null) {
                return null;
            }
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.templateUrl = jSONObject2.getString("aheUrl");
            aHETemplateItem.name = jSONObject2.getString("aheName");
            aHETemplateItem.version = z70.d.c(z70.d.a, jSONObject2, "aheVersion");
            return aHETemplateItem;
        }

        @Nullable
        public final JSONObject e(@Nullable JSONObject jSONObject) {
            JSONObject jSONObject2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1751697118")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("-1751697118", new Object[]{this, jSONObject});
            }
            if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("module")) == null) {
                return null;
            }
            return jSONObject2.getJSONObject("field");
        }

        public final boolean f(@Nullable ViewGroup viewGroup, @Nullable AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "394263046")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("394263046", new Object[]{this, jSONObject, aHETemplateItem, viewGroup})).booleanValue();
            }
            return jSONObject == null || aHETemplateItem == null || viewGroup == null;
        }

        public final boolean g(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1671788744")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1671788744", new Object[]{this, jSONObject})).booleanValue();
            }
            return jSONObject.getBooleanValue("refresh");
        }
    }

    public static void K2(OrderOutStockPopupDialogFragment orderOutStockPopupDialogFragment, d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242389322")) {
            iSurgeon.surgeon$dispatch("-1242389322", new Object[]{orderOutStockPopupDialogFragment, cVar});
            return;
        }
        ArrayList arrayList = cVar.a;
        if (arrayList != null) {
            Iterator it = kotlin.collections.y.E(arrayList).iterator();
            while (it.hasNext()) {
                orderOutStockPopupDialogFragment.M2((AHETemplateItem) it.next());
            }
        }
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @Nullable
    public final View H2(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338824284")) {
            return (View) iSurgeon.surgeon$dispatch("-338824284", new Object[]{this, context});
        }
        return null;
    }

    public final x0 L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049784485") ? (x0) iSurgeon.surgeon$dispatch("-2049784485", new Object[]{this}) : (x0) this.f.getValue();
    }

    public final void M2(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006621363")) {
            iSurgeon.surgeon$dispatch("2006621363", new Object[]{this, aHETemplateItem});
            return;
        }
        ViewGroup viewGroup = this.b;
        JSONObject jSONObject = this.c;
        a aVar = g;
        if (aVar.f(viewGroup, aHETemplateItem, jSONObject)) {
            com.aliexpress.service.utils.l.c("OrderOutStockPopupDialogFragment", "AHETemplateItem is null || renderData is " + this.c, new Object[0]);
            dismissAllowingStateLoss();
            return;
        }
        if (this.e == null) {
            kotlin.jvm.internal.i.c(viewGroup);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-837508509")) {
                iSurgeon2.surgeon$dispatch("-837508509", new Object[]{this, viewGroup});
            } else {
                viewGroup.setOutlineProvider(new x());
                viewGroup.setClipToOutline(true);
            }
            x0 x0VarL2 = L2();
            kotlin.jvm.internal.i.c(aHETemplateItem);
            AHERootView aHERootViewA = a.a(aVar, x0VarL2, aHETemplateItem, viewGroup);
            this.e = aHERootViewA;
            if (aHERootViewA == null) {
                com.aliexpress.service.utils.l.c("OrderOutStockPopupDialogFragment", "Failed to create ahe view", new Object[0]);
                return;
            }
        }
        if (L2().r(getContext(), this.c, this.e, o6.d.f(), o6.d.e(), (Object) null).c()) {
            com.aliexpress.service.utils.l.c("OrderOutStockPopupDialogFragment", "Failed to render dx view", new Object[0]);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37015977")) {
            iSurgeon.surgeon$dispatch("-37015977", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952240);
        try {
            Bundle arguments = getArguments();
            obj = Result.constructor-impl(JSON.parseObject(arguments != null ? arguments.getString("serverData") : null));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderOutStockPopupDialogFragment", i.a.a(th2, new StringBuilder("parseServerData failed: ")), new Object[0]);
            mapC.put("print", th2.toString());
            mapC.put("tag", "OutStock_parseServerData");
            ke.i.u("OrderJSONParseError", mapC);
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        this.d = jSONObject;
        a aVar = g;
        this.c = aVar.e(jSONObject);
        this.a = aVar.d(this.d);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "662866473")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("662866473", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = this.a != null;
        }
        if (zBooleanValue) {
            L2().o(new d5.g() { // from class: com.aliexpress.android.order.ui.widget.w
                public final void onNotificationListener(d5.c cVar) {
                    OrderOutStockPopupDialogFragment.K2(this.a, cVar);
                }
            });
            AHETemplateItem aHETemplateItem = this.a;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1904276239")) {
                iSurgeon3.surgeon$dispatch("1904276239", new Object[]{this, aHETemplateItem});
            } else {
                AHETemplateItem aHETemplateItemF = L2().f(aHETemplateItem);
                if (!kotlin.jvm.internal.i.a(aHETemplateItemF != null ? Long.valueOf(aHETemplateItemF.version) : null, aHETemplateItem != null ? Long.valueOf(aHETemplateItem.version) : null)) {
                    L2().e(kotlin.collections.q.b(aHETemplateItem));
                }
            }
        }
        EventCenter.b().e(this, new EventType[]{EventType.build("AEOrderMergePayOutOfStockPopupCloseAction", 0)});
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849606768")) {
            return (Dialog) iSurgeon.surgeon$dispatch("849606768", new Object[]{this, bundle});
        }
        Dialog dialog = new Dialog(requireContext(), getTheme());
        dialog.requestWindowFeature(1);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(2131952012);
        }
        return dialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149204173")) {
            return (View) iSurgeon.surgeon$dispatch("149204173", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131558614, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…dialog, container, false)");
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2030837929")) {
            iSurgeon.surgeon$dispatch("-2030837929", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        try {
            EventCenter.b().f(this);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public void onEventHandler(@Nullable EventBean event) {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330947127")) {
            iSurgeon.surgeon$dispatch("330947127", new Object[]{this, event});
            return;
        }
        String eventName = event != null ? event.getEventName() : null;
        a aVar = g;
        if (aVar.b(eventName)) {
            Object obj = event != null ? event.object : null;
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject == null) {
                return;
            }
            if (aVar.g(jSONObject) && (context = getContext()) != null) {
                l2.a.b(context).d(new Intent("refreshOrderList"));
            }
            dismissAllowingStateLoss();
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983024752")) {
            iSurgeon.surgeon$dispatch("983024752", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.b = (ViewGroup) view.findViewById(2131362007);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "662866473")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("662866473", new Object[]{this})).booleanValue();
        } else if (this.a == null) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            M2(this.a);
        }
    }

    public final void show(@NotNull FragmentManager fragmentManager, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29180666")) {
            iSurgeon.surgeon$dispatch("29180666", new Object[]{this, fragmentManager, str});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentManager, "manager");
        try {
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
            bVar.i(this);
            bVar.q();
            super.show(fragmentManager, str);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
