package com.aliexpress.android.aeaicart.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl;
import com.aliexpress.android.aeaicart.ui.dialog.base.CartBaseDialogFragment;
import com.aliexpress.android.aeaicart.usecase.CapacityLimitDialogUseCase$showErrorDialog$1$dialog$1$1;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u000bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/dialog/DXCartOutOfLimitDialogFragment;", "Lcom/aliexpress/android/aeaicart/ui/dialog/base/CartBaseDialogFragment;", "Lcom/aliexpress/service/eventcenter/a;", "Lcom/aliexpress/android/aeaicart/ui/dialog/h0;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DXCartOutOfLimitDialogFragment extends CartBaseDialogFragment implements com.aliexpress.service.eventcenter.a, h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a q = new a();

    @Nullable
    public AHETemplateItem g;

    @Nullable
    public x0 h;

    @Nullable
    public AHERootView i;

    @Nullable
    public JSONObject j;

    @Nullable
    public b61.b k;

    @Nullable
    public JSONObject l;
    public boolean m;

    @Nullable
    public String n = "ADD-CART-ERROR-OVER-LIMIT";

    @Nullable
    public CapacityLimitDialogUseCase$showErrorDialog$1$dialog$1$1 o;

    @Nullable
    public ViewGroup p;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final DXCartOutOfLimitDialogFragment a(@Nullable JSONObject jSONObject, @Nullable String str, long j, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-79215116")) {
                return (DXCartOutOfLimitDialogFragment) iSurgeon.surgeon$dispatch("-79215116", new Object[]{this, jSONObject, str, Long.valueOf(j), str2});
            }
            DXCartOutOfLimitDialogFragment dXCartOutOfLimitDialogFragment = new DXCartOutOfLimitDialogFragment();
            dXCartOutOfLimitDialogFragment.j = jSONObject;
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.templateUrl = str;
            aHETemplateItem.version = j;
            aHETemplateItem.name = str2;
            dXCartOutOfLimitDialogFragment.g = aHETemplateItem;
            return dXCartOutOfLimitDialogFragment;
        }
    }

    public static final class b implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onBusinessResult(@Nullable BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2129105794")) {
                iSurgeon.surgeon$dispatch("-2129105794", new Object[]{this, businessResult});
                return;
            }
            DXCartOutOfLimitDialogFragment dXCartOutOfLimitDialogFragment = DXCartOutOfLimitDialogFragment.this;
            b61.b bVarG2 = dXCartOutOfLimitDialogFragment.G2();
            if (bVarG2 != null) {
                bVarG2.onBusinessResult(businessResult);
            }
            try {
                dXCartOutOfLimitDialogFragment.dismissAllowingStateLoss();
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static void E2(DXCartOutOfLimitDialogFragment dXCartOutOfLimitDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247982033")) {
            iSurgeon.surgeon$dispatch("1247982033", new Object[]{dXCartOutOfLimitDialogFragment, view});
        } else {
            dXCartOutOfLimitDialogFragment.dismiss();
        }
    }

    public static void F2(DXCartOutOfLimitDialogFragment dXCartOutOfLimitDialogFragment, d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791614572")) {
            iSurgeon.surgeon$dispatch("791614572", new Object[]{dXCartOutOfLimitDialogFragment, cVar});
            return;
        }
        ArrayList arrayList = cVar.a;
        if (arrayList != null) {
            Iterator it = kotlin.collections.y.E(arrayList).iterator();
            while (it.hasNext()) {
                dXCartOutOfLimitDialogFragment.N2((AHETemplateItem) it.next());
            }
        }
    }

    @Nullable
    public final b61.b G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "258938512") ? (b61.b) iSurgeon.surgeon$dispatch("258938512", new Object[]{this}) : this.k;
    }

    @Nullable
    public final String H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "186995613") ? (String) iSurgeon.surgeon$dispatch("186995613", new Object[]{this}) : this.n;
    }

    public final boolean I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2061458043") ? ((Boolean) iSurgeon.surgeon$dispatch("2061458043", new Object[]{this})).booleanValue() : this.m;
    }

    public final void J2(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543599709")) {
            iSurgeon.surgeon$dispatch("543599709", new Object[]{this, jSONObject});
        }
    }

    public final void K2(@Nullable b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-68036110")) {
            iSurgeon.surgeon$dispatch("-68036110", new Object[]{this, bVar});
        } else {
            this.k = bVar;
        }
    }

    public final void L2(@Nullable kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402638331")) {
            iSurgeon.surgeon$dispatch("402638331", new Object[]{this, aVar});
        } else {
            this.o = (CapacityLimitDialogUseCase$showErrorDialog$1$dialog$1$1) aVar;
        }
    }

    public final void M2(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "166480784")) {
            iSurgeon.surgeon$dispatch("166480784", new Object[]{this, jSONObject});
        } else {
            this.l = jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    public final void N2(AHETemplateItem aHETemplateItem) {
        AHERootView aHERootView;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1004190647")) {
            iSurgeon.surgeon$dispatch("-1004190647", new Object[]{this, aHETemplateItem});
            return;
        }
        JSONObject jSONObject = this.j;
        if (jSONObject == null || aHETemplateItem == null) {
            Objects.toString(jSONObject);
            this.n = "ADD-CART-ERROR-OVER-LIMIT-NO-TEMPLATE";
            dismissAllowingStateLoss();
            return;
        }
        if (this.i == null) {
            ViewGroup viewGroup = this.p;
            if (viewGroup != null) {
                viewGroup.setOutlineProvider(new d0());
            }
            if (viewGroup != null) {
                viewGroup.setClipToOutline(true);
            }
            x0 x0Var = this.h;
            if (x0Var != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1158375150")) {
                    aHERootView = (AHERootView) iSurgeon2.surgeon$dispatch("1158375150", new Object[]{this, x0Var, aHETemplateItem, viewGroup});
                } else if (viewGroup == null) {
                    aHERootView = null;
                } else {
                    try {
                        com.ahe.android.hybridengine.f0 f0VarD = x0Var.d(viewGroup.getContext(), viewGroup, aHETemplateItem);
                        obj = Result.constructor-impl(!f0VarD.c() ? (AHERootView) f0VarD.a : null);
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    aHERootView = (AHERootView) obj;
                    if (aHERootView != null) {
                        aHERootView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                        viewGroup.addView(aHERootView);
                    }
                }
            } else {
                aHERootView = null;
            }
            this.i = aHERootView;
            if (aHERootView == null) {
                return;
            }
        }
        x0 x0Var2 = this.h;
        com.ahe.android.hybridengine.f0 f0VarR = x0Var2 != null ? x0Var2.r(getContext(), this.j, this.i, o6.d.f(), o6.d.e(), (Object) null) : null;
        if (f0VarR != null) {
            f0VarR.c();
        }
        O2(true);
    }

    public final void O2(boolean z) {
        AHEngine aHEngineH;
        AHEngine aHEngineH2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031467184")) {
            iSurgeon.surgeon$dispatch("2031467184", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            x0 x0Var = this.h;
            if (x0Var == null || (aHEngineH2 = x0Var.h()) == null) {
                return;
            }
            aHEngineH2.F(this.i);
            return;
        }
        x0 x0Var2 = this.h;
        if (x0Var2 == null || (aHEngineH = x0Var2.h()) == null) {
            return;
        }
        aHEngineH.H(this.i);
    }

    @Override // com.aliexpress.android.aeaicart.ui.dialog.h0
    public final void f(@Nullable Object[] objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432682247")) {
            iSurgeon.surgeon$dispatch("1432682247", new Object[]{this, objArr});
            return;
        }
        if (objArr == null || objArr.length == 0 || this.m) {
            return;
        }
        this.m = true;
        Object obj = objArr[0];
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        HashMap map = new HashMap();
        JSONObject jSONObject2 = this.l;
        if (jSONObject2 != null) {
            for (Map.Entry entry : jSONObject2.entrySet()) {
                Object key = entry.getKey();
                kotlin.jvm.internal.i.e(key, "it.key");
                map.put(key, entry.getValue().toString());
            }
        }
        if (jSONObject != null) {
            for (Map.Entry entry2 : jSONObject.entrySet()) {
                Object key2 = entry2.getKey();
                kotlin.jvm.internal.i.e(key2, "it.key");
                map.put(key2, entry2.getValue().toString());
            }
        }
        map.put("siteType", "islandPdp");
        map.put("ReAddCart", "ReAddCart");
        AiCartServiceImpl aiCartServiceImplA = AiCartServiceImpl.INSTANCE.a();
        if (aiCartServiceImplA != null) {
            aiCartServiceImplA.addToShopCart(map, new b());
            return;
        }
        BusinessResult businessResult = new BusinessResult(1);
        b61.b bVar = this.k;
        if (bVar != null) {
            bVar.onBusinessResult(businessResult);
        }
        try {
            dismissAllowingStateLoss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786795667")) {
            iSurgeon.surgeon$dispatch("-786795667", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setStyle(1, 2131952020);
        if (this.g == null) {
            dismissAllowingStateLoss();
            return;
        }
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("addCart", true));
        this.h = x0Var;
        x0Var.n(AHECartOverLimitReaddEventHandler.AHE_EVENT_AECARTOVERLIMITREADDEVENT, new AHECartOverLimitReaddEventHandler(this));
        x0 x0Var2 = this.h;
        if (x0Var2 != null) {
            x0Var2.n(AHEAeEventDispatcherEventHandler.DX_EVENT_AEEVENTDISPATCHER, new AHEAeEventDispatcherEventHandler());
        }
        x0 x0Var3 = this.h;
        if (x0Var3 != null) {
            x0Var3.o(new d5.g() { // from class: com.aliexpress.android.aeaicart.ui.dialog.c0
                public final void onNotificationListener(d5.c cVar) {
                    DXCartOutOfLimitDialogFragment.F2(this.a, cVar);
                }
            });
        }
        AHETemplateItem aHETemplateItem = this.g;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1873597127")) {
            iSurgeon2.surgeon$dispatch("-1873597127", new Object[]{this, aHETemplateItem});
        } else {
            x0 x0Var4 = this.h;
            if (x0Var4 != null) {
                AHETemplateItem aHETemplateItemF = x0Var4.f(aHETemplateItem);
                if (!kotlin.jvm.internal.i.a(aHETemplateItemF != null ? Long.valueOf(aHETemplateItemF.version) : null, aHETemplateItem != null ? Long.valueOf(aHETemplateItem.version) : null)) {
                    x0Var4.e(kotlin.collections.q.b(aHETemplateItem));
                }
            }
        }
        EventCenter.b().e(this, new EventType[]{EventType.build("AECartOutOfLimitReaddDialogCloseAction", 0)});
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575240218")) {
            return (Dialog) iSurgeon.surgeon$dispatch("575240218", new Object[]{this, bundle});
        }
        Dialog dialogOnCreateDialog = super/*androidx.fragment.app.n*/.onCreateDialog(bundle);
        kotlin.jvm.internal.i.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(2131952012);
        }
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1131294199")) {
            return (View) iSurgeon.surgeon$dispatch("1131294199", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559511, viewGroup, false);
        viewInflate.findViewById(2131365266).setOnClickListener(new b0(this, 0));
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1986961939")) {
            iSurgeon.surgeon$dispatch("-1986961939", new Object[]{this});
        } else {
            super.onDestroy();
            EventCenter.b().f(this);
        }
    }

    public final void onDismiss(@NotNull DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1268140887")) {
            iSurgeon.surgeon$dispatch("-1268140887", new Object[]{this, dialogInterface});
            return;
        }
        kotlin.jvm.internal.i.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        CapacityLimitDialogUseCase$showErrorDialog$1$dialog$1$1 capacityLimitDialogUseCase$showErrorDialog$1$dialog$1$1 = this.o;
        if (capacityLimitDialogUseCase$showErrorDialog$1$dialog$1$1 != null) {
            capacityLimitDialogUseCase$showErrorDialog$1$dialog$1$1.invoke();
        }
        O2(false);
    }

    public void onEventHandler(@Nullable EventBean event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152956959")) {
            iSurgeon.surgeon$dispatch("-152956959", new Object[]{this, event});
            return;
        }
        if (kotlin.jvm.internal.i.a(event != null ? event.getEventName() : null, "AECartOutOfLimitReaddDialogCloseAction")) {
            Object obj = event.object;
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject != null) {
                if (jSONObject.getBooleanValue("refresh")) {
                    Context context = getContext();
                    if (context != null) {
                        l2.a.b(context).d(new Intent("refreshOrderList"));
                    }
                } else {
                    this.n = "ADD-CART-ERROR-OVER-LIMIT";
                }
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.dialog.base.CartBaseDialogFragment
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835626886")) {
            iSurgeon.surgeon$dispatch("835626886", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        this.p = (ViewGroup) view.findViewById(2131363177);
        N2(this.g);
    }

    public final void show(@NotNull FragmentManager fragmentManager, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2086944112")) {
            iSurgeon.surgeon$dispatch("-2086944112", new Object[]{this, fragmentManager, str});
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
