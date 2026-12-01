package com.aliexpress.android.order.ui.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderResponseAction;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderAHEToast {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final OrderAHEToast a = new OrderAHEToast();

    /* JADX WARN: Code duplicated, block: B:34:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:44:0x010a A[RETURN] */
    public static final CardView a(Context context, x0 x0Var, OrderResponseAction.OmOrderToast.Template.Extend extend, OrderResponseAction.OmOrderToast omOrderToast) {
        AHERootView aHERootView;
        AHERootView aHERootView2;
        JSONObject jSONObject;
        Object json;
        Long lI;
        OrderAHEToast orderAHEToast = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-198683839")) {
            return (CardView) iSurgeon.surgeon$dispatch("-198683839", new Object[]{orderAHEToast, context, x0Var, extend, omOrderToast});
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = extend.getAheName();
        aHETemplateItem.templateUrl = extend.getAheUrl();
        String aheVersion = extend.getAheVersion();
        aHETemplateItem.version = (aheVersion == null || (lI = kotlin.text.s.i(aheVersion)) == null) ? 0L : lI.longValue();
        CardView cardView = new CardView(context);
        cardView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        cardView.setCardElevation(5.0f);
        cardView.setUseCompatPadding(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-926817337")) {
            iSurgeon2.surgeon$dispatch("-926817337", new Object[]{orderAHEToast, x0Var, aHETemplateItem});
        } else {
            AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
            if (aHETemplateItemF == null || aHETemplateItemF.version != aHETemplateItem.version) {
                x0Var.e(kotlin.collections.q.b(aHETemplateItem));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "-832116615")) {
            f0 f0VarD = x0Var.d(cardView.getContext(), cardView, aHETemplateItem);
            if (f0VarD.c() || (aHERootView = (AHERootView) f0VarD.a) == null) {
                aHERootView2 = null;
            } else {
                aHERootView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                cardView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                cardView.addView(aHERootView);
            }
            if (aHERootView2 != null) {
                if (omOrderToast != null) {
                    json = JSON.toJSON(omOrderToast);
                    if (json instanceof JSONObject) {
                        jSONObject = (JSONObject) json;
                    } else {
                        jSONObject = null;
                    }
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject.put("pageName", "Page_OrderDetail");
                }
                if (x0Var.r(context, jSONObject, aHERootView2, o6.d.f(), o6.d.e(), (Object) null).c()) {
                    return cardView;
                }
            }
            return null;
        }
        aHERootView = (AHERootView) iSurgeon3.surgeon$dispatch("-832116615", new Object[]{orderAHEToast, x0Var, aHETemplateItem, cardView});
        aHERootView2 = aHERootView;
        if (aHERootView2 != null) {
            if (omOrderToast != null) {
                json = JSON.toJSON(omOrderToast);
                if (json instanceof JSONObject) {
                    jSONObject = (JSONObject) json;
                } else {
                    jSONObject = null;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                jSONObject.put("pageName", "Page_OrderDetail");
            }
            if (x0Var.r(context, jSONObject, aHERootView2, o6.d.f(), o6.d.e(), (Object) null).c()) {
                return cardView;
            }
        }
        return null;
    }

    public static final void b(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41047743")) {
            iSurgeon.surgeon$dispatch("-41047743", new Object[]{a, context, str});
        } else {
            if (str == null || str.length() == 0) {
                return;
            }
            ToastUtil.b(context, 0, str);
        }
    }

    public static final void c(View view, CardView cardView, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232623336")) {
            iSurgeon.surgeon$dispatch("-1232623336", new Object[]{a, view, cardView, Long.valueOf(j)});
            return;
        }
        Snackbar snackbarG = Snackbar.g(view, InitSecurityBridge.BLANK_STRING, -2);
        ((BaseTransientBottomBar) snackbarG).e = (int) j;
        BaseTransientBottomBar.SnackbarBaseLayout snackbarBaseLayout = ((BaseTransientBottomBar) snackbarG).c;
        snackbarBaseLayout.setBackgroundColor(0);
        snackbarBaseLayout.addView(cardView, 0);
        snackbarG.i();
    }

    public final void d(@NotNull final Context context, @NotNull final View view, @NotNull final x0 x0Var, @Nullable final OrderResponseAction.OmOrderToast omOrderToast, @Nullable String str) {
        String aheName;
        Long lI;
        OrderResponseAction.OmOrderToast.Template template;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145554806")) {
            iSurgeon.surgeon$dispatch("-2145554806", new Object[]{this, context, view, x0Var, omOrderToast, str});
            return;
        }
        kotlin.jvm.internal.i.f(x0Var, "aheEngine");
        kv1.l<OrderResponseAction.OmOrderToast.Template.Extend, CardView> lVar = new kv1.l<OrderResponseAction.OmOrderToast.Template.Extend, CardView>() { // from class: com.aliexpress.android.order.ui.widget.OrderAHEToast$show$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Nullable
            public final CardView invoke(@NotNull OrderResponseAction.OmOrderToast.Template.Extend extend) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1851430963")) {
                    return (CardView) iSurgeon2.surgeon$dispatch("1851430963", new Object[]{this, extend});
                }
                kotlin.jvm.internal.i.f(extend, "extend");
                return OrderAHEToast.a(context, x0Var, extend, omOrderToast);
            }
        };
        kv1.p<CardView, Long, kotlin.l> pVar = new kv1.p<CardView, Long, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderAHEToast$show$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((CardView) obj, ((Number) obj2).longValue());
                return kotlin.l.a;
            }

            public final void invoke(@NotNull CardView cardView, long j) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "758619429")) {
                    iSurgeon2.surgeon$dispatch("758619429", new Object[]{this, cardView, Long.valueOf(j)});
                } else {
                    kotlin.jvm.internal.i.f(cardView, "card");
                    OrderAHEToast.c(view, cardView, j);
                }
            }
        };
        kv1.l<String, kotlin.l> lVar2 = new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderAHEToast$show$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1315193793")) {
                    iSurgeon2.surgeon$dispatch("-1315193793", new Object[]{this, str2});
                } else {
                    OrderAHEToast.b(context, str2);
                }
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-55951822")) {
            iSurgeon2.surgeon$dispatch("-55951822", new Object[]{this, omOrderToast, str, lVar, pVar, lVar2});
            return;
        }
        Object objInvoke = null;
        OrderResponseAction.OmOrderToast.Template.Extend extendObj = (omOrderToast == null || (template = omOrderToast.getTemplate()) == null) ? null : template.getExtendObj();
        if (extendObj == null || (aheName = extendObj.getAheName()) == null || aheName.length() == 0) {
            lVar2.invoke(str);
            return;
        }
        try {
            objInvoke = lVar.invoke(extendObj);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.c("OrderAHEToast", ah1.d.a(e, new StringBuilder("AHE render failed: ")), new Object[0]);
        }
        if (objInvoke == null) {
            lVar2.invoke(str);
        } else {
            String duration = omOrderToast.getDuration();
            pVar.invoke(objInvoke, Long.valueOf((duration == null || (lI = kotlin.text.s.i(duration)) == null) ? 5000L : lI.longValue()));
        }
    }
}
