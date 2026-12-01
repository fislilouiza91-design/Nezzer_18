package com.aliexpress.android.aeaicart.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.featuremanager.k;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$1;
import com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$3;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BagsPopupManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static PopupWindow b;

    @NotNull
    public static final BagsPopupManager a = new BagsPopupManager();

    @NotNull
    public static final Handler c = new Handler(Looper.getMainLooper());

    public static void a(View view, JSONObject jSONObject, ke.f fVar) {
        Object obj;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364017217")) {
            iSurgeon.surgeon$dispatch("-1364017217", new Object[]{view, fVar, jSONObject});
            return;
        }
        try {
            Context context = view.getContext();
            BagsPopupManager bagsPopupManager = a;
            i.e(context, "context");
            bagsPopupManager.i(fVar, jSONObject, context, view);
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("businessCarts");
                StringBuilder sb = new StringBuilder();
                if (jSONArray != null) {
                    for (Object obj2 : jSONArray) {
                        int i2 = i + 1;
                        if (i < 0) {
                            r.l();
                            throw null;
                        }
                        if (obj2 instanceof JSONObject) {
                            sb.append(((JSONObject) obj2).getString("business"));
                            if (i < jSONArray.size() - 1) {
                                sb.append("/");
                            }
                        }
                        i = i2;
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("brand_names", sb.toString());
                wu.d.h(wu.d.a, fVar, "Page_Cart_Exposure_Shoppingbag", linkedHashMap, null, 24);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.constructor-impl(Result.box-impl(obj));
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void b(JSONObject jSONObject, ke.f fVar, Context context, CartPageFragment$showGuideStep$bubbleView$3 cartPageFragment$showGuideStep$bubbleView$3, View view) {
        ke.g spmTracker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455352415")) {
            iSurgeon.surgeon$dispatch("455352415", new Object[]{jSONObject, fVar, context, cartPageFragment$showGuideStep$bubbleView$3, view});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("brand_name", jSONObject.getString("business"));
        if (fVar != null && (spmTracker = fVar.getSpmTracker()) != null) {
            spmTracker.j();
        }
        wu.d.j(wu.d.a, fVar, "Click_Channelcart", linkedHashMap, null, 24);
        Nav.d(context).z(jSONObject.getString("cartUrl"));
        if (cartPageFragment$showGuideStep$bubbleView$3 != null) {
            cartPageFragment$showGuideStep$bubbleView$3.invoke();
        }
    }

    public static void c(CartPageFragment$showGuideStep$bubbleView$1 cartPageFragment$showGuideStep$bubbleView$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425062632")) {
            iSurgeon.surgeon$dispatch("1425062632", new Object[]{cartPageFragment$showGuideStep$bubbleView$1, view});
        } else if (cartPageFragment$showGuideStep$bubbleView$1 != null) {
            cartPageFragment$showGuideStep$bubbleView$1.invoke();
        }
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255177980")) {
            iSurgeon.surgeon$dispatch("-1255177980", new Object[0]);
        } else {
            b = null;
        }
    }

    public static void e(View view, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118455337")) {
            iSurgeon.surgeon$dispatch("2118455337", new Object[]{aVar, view});
        } else if (aVar != null) {
            aVar.invoke();
        }
    }

    public static void f(PopupWindow popupWindow, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435343919")) {
            iSurgeon.surgeon$dispatch("1435343919", new Object[]{popupWindow, view});
        } else {
            popupWindow.dismiss();
        }
    }

    @Nullable
    public final BubbleLayout g(@NotNull final Context context, @Nullable final ke.f fVar, @Nullable JSONObject jSONObject, @Nullable CartPageFragment$showGuideStep$bubbleView$1 cartPageFragment$showGuideStep$bubbleView$1, @Nullable kv1.a aVar, @Nullable final CartPageFragment$showGuideStep$bubbleView$3 cartPageFragment$showGuideStep$bubbleView$3) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002447363")) {
            return (BubbleLayout) iSurgeon.surgeon$dispatch("-2002447363", new Object[]{this, context, fVar, jSONObject, cartPageFragment$showGuideStep$bubbleView$1, aVar, cartPageFragment$showGuideStep$bubbleView$3});
        }
        BubbleLayout bubbleLayout = null;
        View viewInflate = LayoutInflater.from(context).inflate(2131559441, (ViewGroup) null);
        if (jSONObject != null) {
            String string = jSONObject.getString("businessCartsBgColor");
            int iA = string != null ? wu.g.a(-1, string) : -1;
            String string2 = jSONObject.getString("title");
            AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(2131368062);
            i.e(string2, "title");
            appCompatTextViewFindViewById.setText(com.aliexpress.htmlspannable.a.a(appCompatTextViewFindViewById, string2));
            TextView textView = (TextView) viewInflate.findViewById(2131367211);
            String string3 = jSONObject.getString("content");
            if (string3 == null || !(!w.E(string3))) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                String string4 = jSONObject.getString("content");
                textView.setText(string4 != null ? com.aliexpress.htmlspannable.a.a(textView, string4) : null);
            }
            RemoteImageView remoteImageViewFindViewById = viewInflate.findViewById(2131364251);
            String string5 = jSONObject.getString("guideHand");
            if (string5 == null || !(!w.E(string5))) {
                remoteImageViewFindViewById.setVisibility(8);
            } else {
                remoteImageViewFindViewById.setVisibility(0);
                remoteImageViewFindViewById.load(string5);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(2131367939);
            String string6 = jSONObject.getString(CyPrCtPickerV2ResultParams.TYPE_SKIP);
            if (string6 == null || !(!w.E(string6))) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(string6);
                textView2.setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.a(cartPageFragment$showGuideStep$bubbleView$1, 1));
            }
            boolean booleanValue = jSONObject.getBooleanValue("showClose");
            TextView textView3 = (TextView) viewInflate.findViewById(2131362576);
            if (booleanValue) {
                textView3.setVisibility(0);
                textView3.setOnClickListener(new cm0.a(aVar));
            } else {
                textView3.setVisibility(8);
            }
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131364637);
            linearLayout.setBackgroundColor(iA);
            JSONArray jSONArray = jSONObject.getJSONArray("businessCarts");
            if (jSONArray != null && jSONArray.size() > 0) {
                int size = jSONArray.size();
                int i2 = 0;
                while (i2 < size) {
                    final JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    View viewInflate2 = LayoutInflater.from(context).inflate(2131559442, bubbleLayout);
                    View viewFindViewById = viewInflate2.findViewById(2131363136);
                    BubbleLayout bubbleLayout2 = bubbleLayout;
                    ((TextView) viewInflate2.findViewById(2131367617)).setText(jSONObject2.getString("cartDesc"));
                    TextView textView4 = (TextView) viewInflate2.findViewById(2131368026);
                    String string7 = jSONObject2.getString("subCartDesc");
                    if (string7 == null || !(!w.E(string7))) {
                        textView4.setVisibility(8);
                    } else {
                        textView4.setVisibility(i);
                        textView4.setText(com.aliexpress.htmlspannable.a.a(textView4, string7));
                    }
                    TextView textView5 = (TextView) viewInflate2.findViewById(2131368027);
                    if (com.aliexpress.service.utils.a.p(context)) {
                        textView5.setText(context.getString(2131888416));
                    } else {
                        textView5.setText(context.getString(2131888420));
                    }
                    RoundedImageView roundedImageViewFindViewById = viewInflate2.findViewById(2131364292);
                    String string8 = jSONObject2.getString("cartIcon");
                    if (string8 != null && (!w.E(string8))) {
                        roundedImageViewFindViewById.load(string8);
                    }
                    viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.widget.e
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BagsPopupManager.b(jSONObject2, fVar, context, cartPageFragment$showGuideStep$bubbleView$3, view);
                        }
                    });
                    if (i2 == jSONArray.size() - 1) {
                        viewFindViewById.setVisibility(4);
                    }
                    linearLayout.addView(viewInflate2);
                    i2++;
                    bubbleLayout = bubbleLayout2;
                    i = 0;
                }
            }
        }
        return viewInflate instanceof BubbleLayout ? (BubbleLayout) viewInflate : bubbleLayout;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233373012")) {
            iSurgeon.surgeon$dispatch("-233373012", new Object[]{this});
            return;
        }
        try {
            PopupWindow popupWindow = b;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            b = null;
            c.removeCallbacksAndMessages(null);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void i(ke.f fVar, JSONObject jSONObject, Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-256385218")) {
            iSurgeon.surgeon$dispatch("-256385218", new Object[]{this, fVar, jSONObject, context, view});
            return;
        }
        int iA = com.aliexpress.service.utils.a.a(context, 235.0f);
        BubbleLayout bubbleLayoutG = g(context, fVar, jSONObject, null, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.BagsPopupManager$doShowBubbleTip$contentView$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke() {
                m127invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m127invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2056693710")) {
                    iSurgeon2.surgeon$dispatch("-2056693710", new Object[]{this});
                } else {
                    BagsPopupManager.a.h();
                }
            }
        }, null);
        if (bubbleLayoutG == null || jSONObject == null) {
            return;
        }
        bubbleLayoutG.setLook(BubbleLayout.ArrowPosition.TOP);
        bubbleLayoutG.measure(0, 0);
        PopupWindow popupWindow = new PopupWindow((View) bubbleLayoutG, bubbleLayoutG.getMeasuredWidth(), bubbleLayoutG.getMeasuredHeight(), false);
        b = popupWindow;
        bubbleLayoutG.setOnClickListener(new k(popupWindow, 2));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        popupWindow.setWidth(iA);
        popupWindow.setHeight(-2);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        int iA2 = com.aliexpress.service.utils.a.a(context, 12.0f);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = com.aliexpress.service.utils.a.p(context) ? iArr[0] - iA2 : (com.aliexpress.service.utils.a.i(context) - iA) - iA2;
        int width = (view.getWidth() / 2) + (iArr[0] - i);
        bubbleLayoutG.setArrowOffset(com.aliexpress.service.utils.a.p(view.getContext()) ? ((bubbleLayoutG.getArrowWidth() / 2) + width) - iA2 : ((width - (bubbleLayoutG.getArrowWidth() / 2)) + iA2) - bubbleLayoutG.getArrowWidth());
        popupWindow.showAtLocation(view, 0, i, view.getHeight() + iArr[1]);
        popupWindow.setOnDismissListener(new g());
    }

    public final boolean j(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1929468329") ? ((Boolean) iSurgeon.surgeon$dispatch("-1929468329", new Object[]{this, context})).booleanValue() : context.getSharedPreferences("cart_bags", 0).getBoolean("hasGuideShow", false);
    }

    public final void k(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011831906")) {
            iSurgeon.surgeon$dispatch("-2011831906", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        context.getSharedPreferences("cart_bags", 0).edit().putBoolean("hasGuideShow", true).apply();
        n(context);
    }

    public final void l(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846852411")) {
            iSurgeon.surgeon$dispatch("1846852411", new Object[]{this, context});
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("cart_bags", 0);
        sharedPreferences.edit().putInt("showCount", sharedPreferences.getInt("showCount", 0) + 1).apply();
        n(context);
    }

    public final boolean m(int i, @NotNull Context context) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929425388")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-929425388", new Object[]{this, context, Integer.valueOf(i)})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        long jLongValue = InstrumentAPI.support(iSurgeon2, "71533980") ? ((Long) iSurgeon2.surgeon$dispatch("71533980", new Object[]{this, context})).longValue() : context.getSharedPreferences("cart_bags", 0).getLong("last_showtime", 0L);
        if (jLongValue == 0 || System.currentTimeMillis() - jLongValue > 86400000) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "276563417")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("276563417", new Object[]{this, context, Integer.valueOf(i)})).booleanValue();
            } else {
                zBooleanValue = context.getSharedPreferences("cart_bags", 0).getInt("showCount", 0) > i;
            }
            if (!zBooleanValue) {
                return true;
            }
        }
        return false;
    }

    public final void n(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808470961")) {
            iSurgeon.surgeon$dispatch("-1808470961", new Object[]{this, context});
        } else {
            context.getSharedPreferences("cart_bags", 0).edit().putLong("last_showtime", System.currentTimeMillis()).apply();
        }
    }

    public final void o(@Nullable final View view, @Nullable final JSONObject jSONObject, @Nullable final ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1301674730")) {
            iSurgeon.surgeon$dispatch("-1301674730", new Object[]{this, fVar, jSONObject, view});
            return;
        }
        if (jSONObject == null || view == null) {
            return;
        }
        try {
            Context context = view.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                PopupWindow popupWindow = b;
                if (popupWindow == null || !popupWindow.isShowing()) {
                    Result.constructor-impl(Boolean.valueOf(view.post(new Runnable() { // from class: com.aliexpress.android.aeaicart.ui.widget.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            BagsPopupManager.a(view, jSONObject, fVar);
                        }
                    })));
                    return;
                }
                PopupWindow popupWindow2 = b;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
