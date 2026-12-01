package com.aliexpress.android.aeaicart.ui.widget.combineorder;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.k;
import androidx.core.view.ViewCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.draweetext.DraweeSpan;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aeaicart.types.choicebar.PointBean;
import com.aliexpress.android.aeaicart.types.combineorder.CombineOrderInfo;
import com.aliexpress.android.aeaicart.usecase.combineorder.CombineOrderUseCase;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.common.util.p;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.module.shopcart.service.constants.CartEventConstants;
import com.aliexpress.module.shopcart.service.intf.ICartCombineOrder;
import com.aliexpress.module.shopcart.service.intf.IMiniViewUTListener;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements ICartCombineOrder, com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final View b;

    @NotNull
    public final DraweeTextView c;

    @NotNull
    public final ViewGroup d;

    @NotNull
    public final FrameLayout e;

    @NotNull
    public final TextView f;

    @NotNull
    public final TextView g;

    @NotNull
    public final CombineProgressBar h;

    @NotNull
    public final ViewGroup i;

    @Nullable
    public View.OnClickListener j;

    @Nullable
    public IMiniViewUTListener k;

    @NotNull
    public String l;

    @NotNull
    public String m;

    @Nullable
    public String n;

    @Nullable
    public b o;
    public boolean p;
    public boolean q;
    public final int r;

    public static final class a extends androidx.core.view.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onInitializeAccessibilityEvent(@NotNull View view, @NotNull AccessibilityEvent accessibilityEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-918256636")) {
                iSurgeon.surgeon$dispatch("-918256636", new Object[]{this, view, accessibilityEvent});
                return;
            }
            i.f(view, "host");
            i.f(accessibilityEvent, "event");
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            if (view.isClickable()) {
                accessibilityEvent.setClassName("android.widget.Button");
            }
        }

        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull w wVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "110841934")) {
                iSurgeon.surgeon$dispatch("110841934", new Object[]{this, view, wVar});
                return;
            }
            i.f(view, "host");
            i.f(wVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            if (view.isClickable()) {
                wVar.j("android.widget.Button");
            }
        }
    }

    public static final class b extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ long b;
        public final /* synthetic */ DraweeTextView c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, DraweeTextView draweeTextView, String str, String str2, long j2) {
            super(j2, 1000L);
            this.b = j;
            this.c = draweeTextView;
            this.d = str;
            this.e = str2;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "520451639")) {
                iSurgeon.surgeon$dispatch("520451639", new Object[]{this});
            } else {
                c.this.j(this.b, this.c, this.d, this.e);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1794676279")) {
                iSurgeon.surgeon$dispatch("1794676279", new Object[]{this, Long.valueOf(j)});
            } else {
                c.this.j(this.b, this.c, this.d, this.e);
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.ui.widget.combineorder.c$c, reason: collision with other inner class name */
    public static final class C0033c extends p {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ URLSpan b;

        public C0033c(URLSpan uRLSpan) {
            this.b = uRLSpan;
        }

        @Override // com.aliexpress.common.util.p, android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "751596847")) {
                iSurgeon.surgeon$dispatch("751596847", new Object[]{this, view});
                return;
            }
            i.f(view, "widget");
            super.onClick(view);
            Nav.d(c.this.a).z(this.b.getURL());
        }

        @Override // com.aliexpress.common.util.p, android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-619849496")) {
                iSurgeon.surgeon$dispatch("-619849496", new Object[]{this, textPaint});
                return;
            }
            i.f(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
            textPaint.setUnderlineText(true);
        }
    }

    public c(@NotNull Context context, @Nullable ViewGroup viewGroup, boolean z) {
        this.a = context;
        View viewInflate = LayoutInflater.from(context).inflate(2131559534, viewGroup, z);
        i.e(viewInflate, "from(mContext)\n        .…ne_order, parent, attach)");
        this.b = viewInflate;
        this.l = InitSecurityBridge.BLANK_STRING;
        this.m = InitSecurityBridge.BLANK_STRING;
        this.r = com.aliexpress.service.utils.a.a(context, 15.0f);
        DraweeTextView draweeTextViewFindViewById = viewInflate.findViewById(2131367770);
        i.e(draweeTextViewFindViewById, "combineOrderView.findVie…Id(R.id.tv_promotion_tip)");
        this.c = draweeTextViewFindViewById;
        View viewFindViewById = viewInflate.findViewById(2131368325);
        i.e(viewFindViewById, "combineOrderView.findVie…promotion_info_container)");
        this.d = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131362610);
        i.e(viewFindViewById2, "combineOrderView.findVie…rt_combine_order_loading)");
        this.e = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131362510);
        i.e(viewFindViewById3, "combineOrderView.findVie…Id(R.id.btn_go_to_action)");
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131362506);
        i.e(viewFindViewById4, "combineOrderView.findVie…yId(R.id.btn_error_retry)");
        TextView textView = (TextView) viewFindViewById4;
        this.g = textView;
        Object objFindViewById = viewInflate.findViewById(2131365345);
        i.e(objFindViewById, "combineOrderView.findVie…mbine_order_progress_bar)");
        this.h = (CombineProgressBar) objFindViewById;
        View viewFindViewById5 = viewInflate.findViewById(2131368333);
        i.e(viewFindViewById5, "combineOrderView.findVie…_combine_order_container)");
        this.i = (ViewGroup) viewFindViewById5;
        textView.setOnClickListener(new com.aliexpress.android.aeaicart.ui.widget.combineorder.a(this, 0));
        ViewCompat.p(viewInflate, new a());
    }

    public static void a(String str, HashMap map, c cVar, JSONObject jSONObject, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-816651593")) {
            iSurgeon.surgeon$dispatch("-816651593", new Object[]{str, map, cVar, jSONObject, view});
            return;
        }
        i.f(cVar, "this$0");
        i.f(jSONObject, "$info");
        try {
            if ("#to_cart_link#".equalsIgnoreCase(str)) {
                map.put("actionType", "to_cart");
            }
            IMiniViewUTListener iMiniViewUTListener = cVar.k;
            if (iMiniViewUTListener != null) {
                iMiniViewUTListener.backCartClickCallback(map);
            }
        } catch (Exception unused) {
        }
        try {
            View.OnClickListener onClickListener = cVar.j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } catch (Exception unused2) {
        }
        boolean zEqualsIgnoreCase = "#to_cart_link#".equalsIgnoreCase(str);
        Context context = cVar.a;
        if (!zEqualsIgnoreCase) {
            if (!"cart".equals(cVar.l)) {
                Nav.d(context).z(str);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("shopCartType", cVar.m);
            Nav.d(context).C(bundle).z(str);
            try {
                ke.i.F("Cart", "Combine_Order_Progress_Bar_Action_Click", map);
                return;
            } catch (Exception unused3) {
                return;
            }
        }
        cVar.p = true;
        if ("awake_home_page_shopcart".equals(cVar.m) || "awake_new_shopcart_activity".equals(cVar.m)) {
            cVar.k();
            return;
        }
        Bundle bundle2 = new Bundle();
        String string = jSONObject.getString("activityId");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        bundle2.putString("promotionIds", string);
        Nav.d(context).C(bundle2).z("https://m.aliexpress.com/shopcart/detail.htm");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        activity.finish();
    }

    public static void b(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1562415592")) {
            iSurgeon.surgeon$dispatch("-1562415592", new Object[]{cVar, view});
            return;
        }
        i.f(cVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2130473373")) {
            iSurgeon2.surgeon$dispatch("2130473373", new Object[]{cVar});
        } else {
            cVar.d.setVisibility(0);
            cVar.g.setVisibility(4);
        }
        cVar.g("userRetry");
    }

    public static final JSONObject c(c cVar, CombineOrderInfo combineOrderInfo, String str) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417519695")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1417519695", new Object[]{cVar, combineOrderInfo, str});
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activityId", combineOrderInfo.activityId);
        jSONObject.put("toolCode", combineOrderInfo.toolCode);
        jSONObject.put(AEDetailRichTextBannerItem.TYPE_TEXT, combineOrderInfo.text);
        jSONObject.put("actionText", combineOrderInfo.actionText);
        jSONObject.put("actionUrl", combineOrderInfo.actionUrl);
        jSONObject.put("reqTrigger", str);
        jSONObject.put("progressRing", combineOrderInfo.progressRing);
        if (combineOrderInfo.progressInfo != null) {
            JSONObject jSONObject2 = new JSONObject();
            CombineOrderInfo.ProgressInfo progressInfo = combineOrderInfo.progressInfo;
            jSONObject2.put("progress", progressInfo != null ? progressInfo.progress : null);
            CombineOrderInfo.ProgressInfo progressInfo2 = combineOrderInfo.progressInfo;
            jSONObject2.put("startColor", progressInfo2 != null ? progressInfo2.startColor : null);
            CombineOrderInfo.ProgressInfo progressInfo3 = combineOrderInfo.progressInfo;
            jSONObject2.put("endColor", progressInfo3 != null ? progressInfo3.endColor : null);
            CombineOrderInfo.ProgressInfo progressInfo4 = combineOrderInfo.progressInfo;
            jSONObject2.put("points", progressInfo4 != null ? progressInfo4.points : null);
            jSONObject.put("progressInfo", jSONObject2);
        }
        return jSONObject;
    }

    public static final void d(c cVar) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281634358")) {
            iSurgeon.surgeon$dispatch("281634358", new Object[]{cVar});
        } else {
            cVar.e.setVisibility(8);
        }
    }

    public static final void e(c cVar) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1040996443")) {
            iSurgeon.surgeon$dispatch("-1040996443", new Object[]{cVar});
        } else {
            ToastUtil.b(cVar.a, 0, "Network error");
        }
    }

    public static final void f(c cVar) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1555477480")) {
            iSurgeon.surgeon$dispatch("-1555477480", new Object[]{cVar});
            return;
        }
        cVar.d.setVisibility(4);
        cVar.h.setVisibility(4);
        cVar.g.setVisibility(0);
    }

    public final void attachToParent(@Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669374858")) {
            iSurgeon.surgeon$dispatch("1669374858", new Object[]{this, viewGroup});
            return;
        }
        View view = this.b;
        if (view.getParent() != null || viewGroup == null) {
            return;
        }
        viewGroup.addView(view);
    }

    public final void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764800386")) {
            iSurgeon.surgeon$dispatch("1764800386", new Object[]{this});
            return;
        }
        if ("priceBreak".equals(this.l)) {
            EventCenter.b().f(this);
        }
        if (this.p) {
            return;
        }
        this.p = false;
        k();
    }

    public final void g(final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602486644")) {
            iSurgeon.surgeon$dispatch("602486644", new Object[]{this, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "890650801")) {
            iSurgeon2.surgeon$dispatch("890650801", new Object[]{this});
        } else {
            this.e.setVisibility(0);
        }
        CombineOrderUseCase.c(this.l, this.n, new kv1.p<CombineOrderInfo, String, l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.combineorder.CartCombineOrderView$asyncCombineOrder$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((CombineOrderInfo) obj, (String) obj2);
                return l.a;
            }

            public final void invoke(@Nullable CombineOrderInfo combineOrderInfo, @Nullable String str2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1055048719")) {
                    iSurgeon3.surgeon$dispatch("1055048719", new Object[]{this, combineOrderInfo, str2});
                    return;
                }
                c.d(this.this$0);
                if (combineOrderInfo != null) {
                    this.this$0.h(c.c(this.this$0, combineOrderInfo, str));
                }
            }
        }, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.combineorder.CartCombineOrderView$asyncCombineOrder$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m128invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m128invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2121197880")) {
                    iSurgeon3.surgeon$dispatch("-2121197880", new Object[]{this});
                    return;
                }
                c.e(this.this$0);
                c.d(this.this$0);
                c.f(this.this$0);
            }
        });
    }

    @NotNull
    public final ViewGroup getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611063845")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("-611063845", new Object[]{this});
        }
        View view = this.b;
        i.d(view, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) view;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, com.aliexpress.android.aeaicart.ui.widget.combineorder.CombineProgressBar] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(final JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936347298")) {
            iSurgeon.surgeon$dispatch("936347298", new Object[]{this, jSONObject});
            return;
        }
        String string = jSONObject.getString("activityId");
        if (string != null && string.length() != 0) {
            this.n = string;
        }
        String string2 = jSONObject.getString("toolCode");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        String string3 = jSONObject.getString("reqTrigger");
        if (string3 == null) {
            string3 = InitSecurityBridge.BLANK_STRING;
        }
        final HashMap mapB = k.b("toolCode", string2);
        mapB.put("scene", this.l);
        String strG = e.q().g();
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        mapB.put("shipTo", strG);
        boolean zContainsKey = jSONObject.containsKey("progressRing");
        ViewGroup viewGroup = this.i;
        if (zContainsKey && jSONObject.get("progressRing") != null) {
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        try {
            String string4 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
            String string5 = jSONObject.getString("countDown");
            CombineOrderInfo.CountDown countDown = (string5 == null || string5.length() == 0) ? null : (CombineOrderInfo.CountDown) JSON.parseObject(string5, CombineOrderInfo.CountDown.class);
            if (string4 != null && string4.length() != 0) {
                i(this.c, string4, countDown);
            }
        } catch (Exception unused) {
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("progressInfo");
        ?? r6 = this.h;
        if (jSONObject2 != null) {
            String string6 = jSONObject2.getString("progress");
            if (string6 != null) {
                str = string6;
            }
            mapB.put("progress", str);
            if (string6 == null || string6.length() == 0) {
                r6.setVisibility(8);
            } else {
                float fB = CombineOrderUseCase.b(string6);
                try {
                    r6.setNewPointList(JSON.parseArray(jSONObject2.getString("points"), PointBean.class));
                } catch (Exception unused2) {
                }
                r6.setProgressColor(m(jSONObject2.getString("startColor"), CombineProgressBar.START_COLOR), m(jSONObject2.getString("endColor"), CombineProgressBar.END_COLOR), CombineProgressBar.UNREACHED_COLOR);
                r6.setData(fB);
                r6.setVisibility(0);
            }
        } else {
            r6.setVisibility(8);
        }
        if ("initRequest".equalsIgnoreCase(string3) || "detail".equalsIgnoreCase(this.l)) {
            try {
                IMiniViewUTListener iMiniViewUTListener = this.k;
                if (iMiniViewUTListener != null) {
                    iMiniViewUTListener.exposureCallback(mapB);
                }
            } catch (Exception unused3) {
            }
        }
        String string7 = jSONObject.getString("actionText");
        final String string8 = jSONObject.getString("actionUrl");
        TextView textView = this.f;
        if (string7 == null || string7.length() == 0 || string8 == null || string8.length() == 0) {
            textView.setVisibility(8);
            textView.setOnClickListener(null);
        } else {
            textView.setVisibility(0);
            textView.setText(string7);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.widget.combineorder.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.a(string8, mapB, this, jSONObject, view);
                }
            });
        }
    }

    public final void i(DraweeTextView draweeTextView, String str, CombineOrderInfo.CountDown countDown) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390470777")) {
            iSurgeon.surgeon$dispatch("1390470777", new Object[]{this, draweeTextView, str, countDown});
            return;
        }
        if (countDown == null || "hidden".equals(countDown.status) || countDown.endTimeMix == null || (str2 = countDown.noticeText) == null || str2.length() == 0) {
            draweeTextView.setText(l(str, draweeTextView));
            return;
        }
        Long l = countDown.endTimeMix;
        i.c(l);
        long jLongValue = l.longValue();
        String str3 = countDown.noticeText;
        i.c(str3);
        j(jLongValue, draweeTextView, str, str3);
        b bVar = this.o;
        if (bVar != null) {
            bVar.cancel();
        }
        b bVar2 = new b(jLongValue, draweeTextView, str, str3, jLongValue - System.currentTimeMillis());
        this.o = bVar2;
        bVar2.start();
    }

    public final void init(@Nullable String str, @Nullable String str2, @Nullable Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526448620")) {
            iSurgeon.surgeon$dispatch("1526448620", new Object[]{this, str, str2, map});
            return;
        }
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        this.l = str;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        this.m = str2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-767823779")) {
            iSurgeon2.surgeon$dispatch("-767823779", new Object[]{this});
        } else if ("priceBreak".equals(this.l) || "detail".equals(this.l)) {
            try {
                EventCenter.b().e(this, new EventType[]{EventType.build("ShopCartEvent", 102)});
            } catch (Exception unused) {
            }
        }
        if (map != null) {
            Object obj = map.get("campId");
            String str3 = obj instanceof String ? (String) obj : null;
            if (str3 != null && str3.length() != 0) {
                this.n = str3;
            }
            Object obj2 = map.get("activityId");
            String str4 = obj2 instanceof String ? (String) obj2 : null;
            if (str4 != null && str4.length() != 0) {
                this.n = str4;
            }
            Object obj3 = map.get("combineOrderParams");
            String str5 = obj3 instanceof String ? (String) obj3 : null;
            if (str5 == null || str5.length() == 0) {
                g("initRequest");
                return;
            }
            try {
                JSONObject object = JSON.parseObject(str5);
                if (object == null || object.isEmpty()) {
                    g("initRequest");
                } else {
                    h(object);
                }
            } catch (Exception unused2) {
                g("initRequest");
            }
        }
    }

    public final void j(long j, DraweeTextView draweeTextView, String str, String str2) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281772086")) {
            iSurgeon.surgeon$dispatch("281772086", new Object[]{this, Long.valueOf(j), draweeTextView, str, str2});
            return;
        }
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1144573378")) {
            str3 = (String) iSurgeon2.surgeon$dispatch("1144573378", new Object[]{this, Long.valueOf(jCurrentTimeMillis)});
        } else if (jCurrentTimeMillis <= 0) {
            str3 = "00:00:00";
        } else {
            long j2 = jCurrentTimeMillis / ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC);
            long j3 = 86400;
            long j4 = j2 / j3;
            long j5 = 3600;
            long j6 = (j2 % j3) / j5;
            long j7 = 60;
            long j8 = (j2 % j5) / j7;
            long j9 = j2 % j7;
            str3 = j4 > 0 ? String.format("%dd %02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j6), Long.valueOf(j8), Long.valueOf(j9)}, 4)) : String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6), Long.valueOf(j8), Long.valueOf(j9)}, 3));
        }
        draweeTextView.setText(l(t.p(str + "<br>" + str2, "[countdown]", str3), draweeTextView));
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34766090")) {
            iSurgeon.surgeon$dispatch("-34766090", new Object[]{this});
            return;
        }
        if ("priceBreak".equals(this.l)) {
            EventCenter.b().f(this);
        }
        if ("awake_home_page_shopcart".equals(this.m)) {
            if (this.q) {
                EventCenter.b().d(EventBean.build(EventType.build(CartEventConstants.ShopCart.CART_EVENT, 1001), (Object) null));
            }
        } else if ("awake_new_shopcart_activity".equals(this.m) && this.q) {
            EventCenter.b().d(EventBean.build(EventType.build(CartEventConstants.ShopCart.CART_EVENT, SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH), (Object) null));
        }
        Context context = this.a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        activity.finish();
    }

    public final SpannableStringBuilder l(String str, DraweeTextView draweeTextView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1808275854")) {
            return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("1808275854", new Object[]{this, str, draweeTextView});
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str));
        try {
            ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
            i.e(imageSpanArr, "images");
            for (ImageSpan imageSpan : imageSpanArr) {
                int spanStart = spannableStringBuilder.getSpanStart(imageSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(imageSpan);
                int spanFlags = spannableStringBuilder.getSpanFlags(imageSpan);
                String source = imageSpan.getSource();
                int i = this.r;
                spannableStringBuilder.setSpan(new DraweeSpan(source, i, i), spanStart, spanEnd, spanFlags);
                spannableStringBuilder.removeSpan(imageSpan);
            }
            URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
            i.e(uRLSpanArr, "urls");
            for (URLSpan uRLSpan : uRLSpanArr) {
                spannableStringBuilder.setSpan(new C0033c(uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
                spannableStringBuilder.removeSpan(uRLSpan);
                draweeTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } catch (Exception unused) {
        }
        return spannableStringBuilder;
    }

    public final int m(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1342433209")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1342433209", new Object[]{this, str, str2})).intValue();
        }
        if (str == null || str.length() == 0) {
            return Color.parseColor(str2);
        }
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return Color.parseColor(str2);
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871052876")) {
            iSurgeon.surgeon$dispatch("-871052876", new Object[]{this, eventBean});
            return;
        }
        if ("priceBreak".equals(this.l) || "detail".equals(this.l)) {
            if ("ShopCartEvent".equals(eventBean != null ? eventBean.getEventName() : null) && eventBean != null && eventBean.getEventId() == 102) {
                g("addCartRefresh");
                this.q = true;
            }
        }
    }

    public final void removeFromParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1560249693")) {
            iSurgeon.surgeon$dispatch("1560249693", new Object[]{this});
            return;
        }
        View view = this.b;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1616520802")) {
            iSurgeon2.surgeon$dispatch("-1616520802", new Object[]{this});
        } else {
            try {
                b bVar = this.o;
                if (bVar != null) {
                    bVar.cancel();
                }
            } catch (Exception unused) {
            }
        }
        EventCenter.b().f(this);
    }

    public final void setMiniViewUTListener(@Nullable IMiniViewUTListener iMiniViewUTListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675175874")) {
            iSurgeon.surgeon$dispatch("-1675175874", new Object[]{this, iMiniViewUTListener});
        } else {
            this.k = iMiniViewUTListener;
        }
    }

    public final void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510480673")) {
            iSurgeon.surgeon$dispatch("-1510480673", new Object[]{this, onClickListener});
        } else {
            this.j = onClickListener;
        }
    }
}
