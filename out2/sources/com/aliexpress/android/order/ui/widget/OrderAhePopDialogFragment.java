package com.aliexpress.android.order.ui.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import androidx.fragment.app.FragmentManager;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/OrderAhePopDialogFragment;", "Lcom/aliexpress/android/order/ui/widget/v;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderAhePopDialogFragment extends v implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();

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

    @Nullable
    public String f;

    @Nullable
    public String g;

    @NotNull
    public final kotlin.e h = kotlin.f.b(new kv1.a<x0>() { // from class: com.aliexpress.android.order.ui.widget.OrderAhePopDialogFragment$aheEngine$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x0 m857invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1036830100") ? (x0) iSurgeon.surgeon$dispatch("1036830100", new Object[]{this}) : new x0(com.lazada.msg.ui.component.translationpanel.i.a("order", true));
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final AHERootView a(a aVar, x0 x0Var, AHETemplateItem aHETemplateItem, ViewGroup viewGroup) {
            Object obj;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "605621901")) {
                return (AHERootView) iSurgeon.surgeon$dispatch("605621901", new Object[]{aVar, x0Var, aHETemplateItem, viewGroup});
            }
            if (viewGroup == null) {
                com.aliexpress.service.utils.l.c("OrderAhePopDialogFragment", "Failed to create ahe view", new Object[0]);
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

        @NotNull
        public final OrderAhePopDialogFragment b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1982134546")) {
                return (OrderAhePopDialogFragment) iSurgeon.surgeon$dispatch("-1982134546", new Object[]{this, str});
            }
            OrderAhePopDialogFragment orderAhePopDialogFragment = new OrderAhePopDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("popData", str);
            orderAhePopDialogFragment.setArguments(bundle);
            return orderAhePopDialogFragment;
        }
    }

    public static void K2(OrderAhePopDialogFragment orderAhePopDialogFragment, d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327162668")) {
            iSurgeon.surgeon$dispatch("1327162668", new Object[]{orderAhePopDialogFragment, cVar});
            return;
        }
        ArrayList arrayList = cVar.a;
        if (arrayList != null) {
            Iterator it = kotlin.collections.y.E(arrayList).iterator();
            while (it.hasNext()) {
                orderAhePopDialogFragment.O2((AHETemplateItem) it.next());
            }
        }
    }

    public static WindowInsetsCompat L2(int i2, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1770939749")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("1770939749", new Object[]{Integer.valueOf(i2), view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "v");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i2 + windowInsetsCompat.a.f(2).d);
        return windowInsetsCompat;
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @Nullable
    public final View H2(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201924491")) {
            return (View) iSurgeon.surgeon$dispatch("-1201924491", new Object[]{this, context});
        }
        return null;
    }

    public final x0 M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1382082604") ? (x0) iSurgeon.surgeon$dispatch("1382082604", new Object[]{this}) : (x0) this.h.getValue();
    }

    public final boolean N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1808284536")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1808284536", new Object[]{this})).booleanValue();
        }
        return this.a != null;
    }

    public final void O2(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2030803074")) {
            iSurgeon.surgeon$dispatch("2030803074", new Object[]{this, aHETemplateItem});
            return;
        }
        ViewGroup viewGroup = this.b;
        if (OrderOutStockPopupDialogFragment.g.f(viewGroup, aHETemplateItem, this.c)) {
            com.aliexpress.service.utils.l.c("OrderAhePopDialogFragment", "AHETemplateItem is null || renderData is " + this.c, new Object[0]);
            dismissAllowingStateLoss();
            return;
        }
        if (this.e == null) {
            kotlin.jvm.internal.i.c(viewGroup);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1177118988")) {
                iSurgeon2.surgeon$dispatch("-1177118988", new Object[]{this, viewGroup});
            } else {
                viewGroup.setOutlineProvider(new n());
                viewGroup.setClipToOutline(true);
            }
            x0 x0VarM2 = M2();
            kotlin.jvm.internal.i.c(aHETemplateItem);
            AHERootView aHERootViewA = a.a(i, x0VarM2, aHETemplateItem, viewGroup);
            this.e = aHERootViewA;
            if (aHERootViewA == null) {
                com.aliexpress.service.utils.l.c("OrderAhePopDialogFragment", "Failed to create ahe view", new Object[0]);
                return;
            }
        }
        if (M2().r(getContext(), this.c, this.e, o6.d.f(), o6.d.e(), (Object) null).c()) {
            com.aliexpress.service.utils.l.c("OrderAhePopDialogFragment", "Failed to render ahe view", new Object[0]);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537212442")) {
            iSurgeon.surgeon$dispatch("-537212442", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952240);
        try {
            Bundle arguments = getArguments();
            obj = Result.constructor-impl(JSON.parseObject(arguments != null ? arguments.getString("popData") : null));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderAhePopDialogFragment", i.a.a(th2, new StringBuilder("parsePopData failed: ")), new Object[0]);
            mapC.put("print", th2.toString());
            mapC.put("tag", "AhePop_parsePopData");
            ke.i.u("OrderJSONParseError", mapC);
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        this.d = jSONObject;
        OrderOutStockPopupDialogFragment.a aVar = OrderOutStockPopupDialogFragment.g;
        this.c = aVar.e(jSONObject);
        this.a = aVar.d(this.d);
        JSONObject jSONObject2 = this.d;
        this.f = jSONObject2 != null ? jSONObject2.getString("__scriptKey") : null;
        JSONObject jSONObject3 = this.d;
        this.g = jSONObject3 != null ? jSONObject3.getString("__url") : null;
        if (N2()) {
            M2().o(new d5.g() { // from class: com.aliexpress.android.order.ui.widget.m
                public final void onNotificationListener(d5.c cVar) {
                    OrderAhePopDialogFragment.K2(this.a, cVar);
                }
            });
            AHETemplateItem aHETemplateItem = this.a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "402080416")) {
                iSurgeon2.surgeon$dispatch("402080416", new Object[]{this, aHETemplateItem});
            } else {
                AHETemplateItem aHETemplateItemF = M2().f(aHETemplateItem);
                if (!kotlin.jvm.internal.i.a(aHETemplateItemF != null ? Long.valueOf(aHETemplateItemF.version) : null, aHETemplateItem != null ? Long.valueOf(aHETemplateItem.version) : null)) {
                    M2().e(kotlin.collections.q.b(aHETemplateItem));
                }
            }
        }
        EventCenter.b().e(this, new EventType[]{EventType.build("AEOrderMergePayOutOfStockPopupCloseAction", 0)});
        EventCenter.b().e(this, new EventType[]{EventType.build("AEOrderAHEPopupRefresh", 0)});
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896754113")) {
            return (Dialog) iSurgeon.surgeon$dispatch("1896754113", new Object[]{this, bundle});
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
        if (InstrumentAPI.support(iSurgeon, "784370142")) {
            return (View) iSurgeon.surgeon$dispatch("784370142", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131558614, viewGroup, false);
        if (Build.VERSION.SDK_INT >= 35) {
            final int paddingBottom = viewInflate.getPaddingBottom();
            g0 g0Var = new g0() { // from class: com.aliexpress.android.order.ui.widget.l
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return OrderAhePopDialogFragment.L2(paddingBottom, view, windowInsetsCompat);
                }
            };
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(viewInflate, g0Var);
            ViewCompat.h.c(viewInflate);
        }
        kotlin.jvm.internal.i.e(viewInflate, "rootView");
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885419866")) {
            iSurgeon.surgeon$dispatch("-885419866", new Object[]{this});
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
        String string;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739758968")) {
            iSurgeon.surgeon$dispatch("-739758968", new Object[]{this, event});
            return;
        }
        JSONObject jSONObject2 = null;
        if (kotlin.jvm.internal.i.a(event != null ? event.getEventName() : null, "AEOrderMergePayOutOfStockPopupCloseAction")) {
            dismissAllowingStateLoss();
            return;
        }
        if (kotlin.jvm.internal.i.a(event != null ? event.getEventName() : null, "AEOrderAHEPopupRefresh")) {
            Object obj = event.object;
            JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject3 == null || (string = jSONObject3.getString("scriptKey")) == null || string.length() == 0 || !kotlin.jvm.internal.i.a(string, this.f) || !kotlin.jvm.internal.i.a(jSONObject3.getString(DialogData.ActionBtn.ACTION_URL), this.g)) {
                return;
            }
            JSONObject jSONObject4 = jSONObject3.getJSONObject(AHEWrapperView.DATA);
            if (jSONObject4 != null && (jSONObject = jSONObject4.getJSONObject("module")) != null) {
                jSONObject2 = jSONObject.getJSONObject("field");
            }
            if (jSONObject2 == null) {
                return;
            }
            this.c = jSONObject2;
            if (N2()) {
                O2(this.a);
            }
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432445695")) {
            iSurgeon.surgeon$dispatch("1432445695", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.b = (ViewGroup) view.findViewById(2131362007);
        if (N2()) {
            O2(this.a);
        }
    }

    public final void show(@NotNull FragmentManager fragmentManager, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197030089")) {
            iSurgeon.surgeon$dispatch("1197030089", new Object[]{this, fragmentManager, str});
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
