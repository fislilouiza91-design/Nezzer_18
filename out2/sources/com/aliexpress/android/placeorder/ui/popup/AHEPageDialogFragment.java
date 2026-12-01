package com.aliexpress.android.placeorder.ui.popup;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.bottomsheet.BottomSheetLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.ui.ahe.AHEAeTradePageEventEventHandler;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.addon.service.floor.CardFloorContainer;
import com.aliexpress.service.utils.v;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/AHEPageDialogFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/POBaseDialogFragment;", "Lhj/b;", "Lcom/aliexpress/android/placeorder/ui/ahe/AHEAeTradePageEventEventHandler$b;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEPageDialogFragment extends POBaseDialogFragment implements hj.b, AHEAeTradePageEventEventHandler.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public BottomSheetLayout i;

    @Nullable
    public ViewGroup j;

    @Nullable
    public JSONObject k;

    @NotNull
    public final x0 l;
    public boolean m;

    public AHEPageDialogFragment() {
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("placeorder", true));
        this.l = x0Var;
        x0Var.n(AHEAeTradePageEventEventHandler.AHE_EVENT_AETRADEPAGEEVENT, new AHEAeTradePageEventEventHandler(this));
    }

    public static void K2(AHEPageDialogFragment aHEPageDialogFragment, JSONObject jSONObject, FrameLayout frameLayout, Context context, d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "970245489")) {
            iSurgeon.surgeon$dispatch("970245489", new Object[]{aHEPageDialogFragment, jSONObject, frameLayout, context, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "$data");
        ArrayList arrayList = cVar.a;
        if (arrayList == null || arrayList.isEmpty()) {
            frameLayout.setVisibility(8);
            return;
        }
        Object obj = arrayList.get(0);
        kotlin.jvm.internal.i.e(obj, "items[0]");
        aHEPageDialogFragment.M2(jSONObject, (AHETemplateItem) obj, frameLayout, context);
    }

    public static void L2(final AHEPageDialogFragment aHEPageDialogFragment) {
        View view;
        char c;
        char c2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061719238")) {
            iSurgeon.surgeon$dispatch("1061719238", new Object[]{aHEPageDialogFragment});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "937589310")) {
            view = (View) iSurgeon2.surgeon$dispatch("937589310", new Object[]{aHEPageDialogFragment});
        } else {
            final FrameLayout frameLayout = new FrameLayout(aHEPageDialogFragment.requireContext());
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            frameLayout.setBackgroundResource(2131233656);
            JSONObject jSONObject = aHEPageDialogFragment.k;
            JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject(AHEWrapperView.TEMPLATE) : null;
            String string = jSONObject2 != null ? jSONObject2.getString(DialogData.ActionBtn.ACTION_URL) : null;
            String string2 = jSONObject2 != null ? jSONObject2.getString("version") : null;
            String string3 = jSONObject2 != null ? jSONObject2.getString("name") : null;
            if (aHEPageDialogFragment.k != null && jSONObject2 != null && string2 != null && string3 != null) {
                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                aHETemplateItem.templateUrl = string;
                aHETemplateItem.version = Long.parseLong(string2);
                aHETemplateItem.name = string3;
                final JSONObject jSONObject3 = aHEPageDialogFragment.k;
                kotlin.jvm.internal.i.c(jSONObject3);
                final Context contextRequireContext = aHEPageDialogFragment.requireContext();
                kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "91576894")) {
                    iSurgeon3.surgeon$dispatch("91576894", new Object[]{aHEPageDialogFragment, jSONObject3, aHETemplateItem, frameLayout, contextRequireContext});
                } else {
                    x0 x0Var = aHEPageDialogFragment.l;
                    AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
                    if (aHETemplateItemF != null) {
                        c = 0;
                        c2 = 2;
                        if (aHETemplateItemF.version == aHETemplateItem.version) {
                            aHEPageDialogFragment.M2(jSONObject3, aHETemplateItemF, frameLayout, contextRequireContext);
                        }
                    } else {
                        c = 0;
                        c2 = 2;
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-998281843")) {
                        Object[] objArr = new Object[5];
                        objArr[c] = aHEPageDialogFragment;
                        objArr[1] = jSONObject3;
                        objArr[c2] = aHETemplateItem;
                        objArr[3] = frameLayout;
                        objArr[4] = contextRequireContext;
                        iSurgeon4.surgeon$dispatch("-998281843", objArr);
                    } else {
                        final int i = 0;
                        x0Var.o(new d5.g() { // from class: com.aliexpress.android.placeorder.ui.popup.a
                            public final void onNotificationListener(d5.c cVar) {
                                switch (i) {
                                    case 0:
                                        AHEPageDialogFragment.K2((AHEPageDialogFragment) aHEPageDialogFragment, jSONObject3, frameLayout, contextRequireContext, cVar);
                                        break;
                                    default:
                                        CardFloorContainer.b((CardFloorContainer) aHEPageDialogFragment, jSONObject3, frameLayout, contextRequireContext, cVar);
                                        break;
                                }
                            }
                        });
                        AHETemplateItem[] aHETemplateItemArr = new AHETemplateItem[1];
                        aHETemplateItemArr[c] = aHETemplateItem;
                        x0Var.e(r.c(aHETemplateItemArr));
                    }
                }
            }
            view = frameLayout;
        }
        ViewGroup viewGroup = aHEPageDialogFragment.j;
        if (viewGroup != null) {
            viewGroup.addView(view);
        }
        BottomSheetLayout bottomSheetLayout = aHEPageDialogFragment.i;
        if (bottomSheetLayout != null) {
            bottomSheetLayout.addView(new View(aHEPageDialogFragment.getContext()));
        }
        aHEPageDialogFragment.N2();
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final boolean J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487932092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1487932092", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void M2(JSONObject jSONObject, AHETemplateItem aHETemplateItem, FrameLayout frameLayout, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308997486")) {
            iSurgeon.surgeon$dispatch("1308997486", new Object[]{this, jSONObject, aHETemplateItem, frameLayout, context});
            return;
        }
        x0 x0Var = this.l;
        f0 f0VarD = x0Var.d(context, frameLayout, aHETemplateItem);
        kotlin.jvm.internal.i.e(f0VarD, "engineRouter.createView(…ootView, aheTemplateItem)");
        AHERootView aHERootView = (AHERootView) f0VarD.a;
        if (aHERootView != null) {
            x0Var.t(aHERootView, jSONObject);
            x0Var.h().F(aHERootView);
            frameLayout.addView(aHERootView);
            N2();
        }
    }

    public final void N2() {
        ViewGroup viewGroup;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515858419")) {
            iSurgeon.surgeon$dispatch("515858419", new Object[]{this});
            return;
        }
        if (this.m || !isAdded() || (viewGroup = this.j) == null || viewGroup.getChildCount() == 0) {
            return;
        }
        ViewGroup viewGroup2 = this.j;
        View childAt = viewGroup2 != null ? viewGroup2.getChildAt(0) : null;
        ViewGroup viewGroup3 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup3 == null || viewGroup3.getChildCount() <= 0) {
            return;
        }
        this.m = true;
        BottomSheetLayout bottomSheetLayout = this.i;
        if (bottomSheetLayout != null) {
            bottomSheetLayout.showWithSheetView(this.j, (hj.c) null, this);
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294502498")) {
            iSurgeon.surgeon$dispatch("-1294502498", new Object[]{this});
            return;
        }
        try {
            dismissAllowingStateLoss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.ahe.AHEAeTradePageEventEventHandler.b
    public final void k(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315788190")) {
            iSurgeon.surgeon$dispatch("-1315788190", new Object[]{this, str, null});
        } else if (str.equals(AHEAeTradePageEventEventHandler.AHE_EVENT_DISMISS)) {
            dismiss();
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735534125")) {
            iSurgeon.surgeon$dispatch("1735534125", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952269);
        try {
            Bundle arguments = getArguments();
            this.k = JSON.parseObject(arguments != null ? arguments.getString("floatFragDataKey") : null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128271159")) {
            return (View) iSurgeon.surgeon$dispatch("128271159", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        this.j = (ViewGroup) layoutInflater.inflate(2131559502, (ViewGroup) null);
        BottomSheetLayout bottomSheetLayout = new BottomSheetLayout(getContext());
        this.i = bottomSheetLayout;
        return bottomSheetLayout;
    }

    public final void onDismissed(@Nullable BottomSheetLayout bottomSheetLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "69827323")) {
            iSurgeon.surgeon$dispatch("69827323", new Object[]{this, bottomSheetLayout});
        } else {
            dismiss();
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393943994")) {
            iSurgeon.surgeon$dispatch("-1393943994", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        BottomSheetLayout bottomSheetLayout = this.i;
        ViewGroup viewGroup = this.j;
        if (bottomSheetLayout != null && viewGroup != null) {
            c.b(bottomSheetLayout, viewGroup);
        }
        v.a(this.i, new com.alibaba.global.payment.ui.viewmodel.h(this, 1));
        BottomSheetLayout bottomSheetLayout2 = this.i;
        if (bottomSheetLayout2 != null) {
            bottomSheetLayout2.setFocusableInTouchMode(true);
        }
        BottomSheetLayout bottomSheetLayout3 = this.i;
        if (bottomSheetLayout3 != null) {
            bottomSheetLayout3.requestFocus();
        }
    }
}
