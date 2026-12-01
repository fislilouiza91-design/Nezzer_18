package com.aliexpress.android.aeaicart.ui.island;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.alibaba.aliexpress.aeui.countdownview.AECountDownTimerLayout;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.global.payment.ui.widgets.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.island.IslandAtmos;
import com.aliexpress.android.aeaicart.types.island.IslandButton;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final AECountDownTimerLayout l;
    public final TextView m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull View view, boolean z, @NotNull ke.f fVar, @NotNull Map map) {
        super(view, z, fVar, map);
        kotlin.jvm.internal.i.f(view, "rootView");
        kotlin.jvm.internal.i.f(fVar, "pageTrack");
        this.l = view.findViewById(2131362974);
        this.m = (TextView) view.findViewById(2131367062);
    }

    public static void w(IslandAtmos islandAtmos, j jVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609527251")) {
            iSurgeon.surgeon$dispatch("-609527251", new Object[]{islandAtmos, jVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(jVar, "this$0");
        String str = islandAtmos.actionType;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 3046176) {
                if (iHashCode == 1536904518 && str.equals("checkout")) {
                    JSONArray jSONArray = islandAtmos.splitOrderCartIdAndSkus;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "823617301")) {
                        iSurgeon2.surgeon$dispatch("823617301", new Object[]{jVar, jSONArray});
                        return;
                    }
                    if (jSONArray == null || jSONArray.isEmpty()) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("splitOrderCartIdAndSkus", jSONArray);
                    bundle.putBoolean("hasSplitOrder", false);
                    try {
                        BaseInitApplication baseInitApplicationL = jVar.l();
                        if (baseInitApplicationL == null) {
                            baseInitApplicationL = com.aidc.immortal.a.a;
                        }
                        Result.constructor-impl(Boolean.valueOf(Nav.d(baseInitApplicationL).C(bundle).z(PlaceOrderActivity.GLOBAL_URL)));
                        return;
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                        return;
                    }
                }
            } else if (str.equals("cart")) {
                try {
                    String page = jVar.m().getPage();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(jVar.n());
                    l lVar = l.a;
                    ke.i.F(page, "Click_island", linkedHashMap);
                    Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
                if (jVar.r()) {
                    jVar.i(jVar.l());
                    return;
                } else {
                    Nav.d(jVar.l()).z("https://m.aliexpress.com/shopcart/detail.htm");
                    return;
                }
            }
        }
        String str2 = islandAtmos.actionUrl;
        if (str2 == null || w.E(str2)) {
            Nav.d(jVar.l()).z("https://m.aliexpress.com/shopcart/detail.htm");
        } else {
            Nav.d(jVar.l()).z(islandAtmos.actionUrl);
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.island.h
    public final void q(@Nullable IslandAtmos islandAtmos) {
        int iA;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747325863")) {
            iSurgeon.surgeon$dispatch("-747325863", new Object[]{this, islandAtmos});
            return;
        }
        if (islandAtmos == null) {
            return;
        }
        o().setOnClickListener(new x0(islandAtmos, this, 1));
        TextView textView = (TextView) o().findViewById(2131368326);
        textView.setVisibility(0);
        textView.setVisibility(8);
        TextView textViewK = k();
        String str = islandAtmos.text;
        textViewK.setText(str != null ? com.aliexpress.htmlspannable.a.a(k(), str) : null);
        IslandAtmos.CountDownBean countDownBean = islandAtmos.countDown;
        AECountDownTimerLayout aECountDownTimerLayout = this.l;
        if (countDownBean == null) {
            aECountDownTimerLayout.setVisibility(8);
            iA = 0;
        } else {
            aECountDownTimerLayout.setVisibility(0);
            IslandAtmos.CountDownBean countDownBean2 = islandAtmos.countDown;
            aECountDownTimerLayout.setLeadingText(countDownBean2 != null ? countDownBean2.noticeText : null);
            IslandAtmos.CountDownBean countDownBean3 = islandAtmos.countDown;
            aECountDownTimerLayout.setTimeStamp(countDownBean3 != null ? countDownBean3.endTime : 0L);
            aECountDownTimerLayout.setStyle(AECountDownTimerLayout.AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN);
            aECountDownTimerLayout.setPlainMode(false);
            v7.a.a aVar = v7.a.c;
            Context context = aECountDownTimerLayout.getContext();
            kotlin.jvm.internal.i.e(context, "countDownTimerLayout.context");
            aVar.getClass();
            Typeface typefaceB = v7.a.a.b(1, context);
            if (typefaceB == null) {
                typefaceB = Typeface.defaultFromStyle(0);
            }
            aECountDownTimerLayout.setCountDownTextStyle(typefaceB, 10, Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT), Color.parseColor("#333333"));
            aECountDownTimerLayout.setCountDownColonColor(Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT));
            Context context2 = aECountDownTimerLayout.getContext();
            kotlin.jvm.internal.i.e(context2, "countDownTimerLayout.context");
            Typeface typefaceB2 = v7.a.a.b(1, context2);
            if (typefaceB2 == null) {
                typefaceB2 = Typeface.defaultFromStyle(1);
            }
            aECountDownTimerLayout.setLeadingTextStyle(typefaceB2, 10, Color.parseColor("#191919"));
            aECountDownTimerLayout.show();
            iA = d.a(120);
        }
        boolean z = islandAtmos.showLink;
        TextView textView2 = this.m;
        if (z) {
            textView2.setText(com.aliexpress.service.utils.a.p(l()) ? 2131888415 : 2131888419);
            iA += d.a(16);
            i = 0;
        } else {
            i = 8;
        }
        textView2.setVisibility(i);
        View viewFindViewById = o().findViewById(2131368312);
        IslandButton islandButton = islandAtmos.button;
        if (islandButton == null || !islandButton.showButton) {
            try {
                j().getAnimation().cancel();
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            j().setVisibility(8);
            viewFindViewById.setVisibility(0);
        } else {
            j().setVisibility(0);
            viewFindViewById.setVisibility(8);
            Drawable background = j().getBackground();
            kotlin.jvm.internal.i.d(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            IslandButton islandButton2 = islandAtmos.button;
            gradientDrawable.setColor(i.a(islandButton2 != null ? islandButton2.bgColor : null, "#D3031C"));
            TextView textViewJ = j();
            IslandButton islandButton3 = islandAtmos.button;
            textViewJ.setText(islandButton3 != null ? islandButton3.text : null);
            if (p()) {
                g(j());
            }
            iA += d.a(80);
        }
        k().setMaxWidth((com.aliexpress.service.utils.a.i(l()) - iA) - d.a(20));
    }
}
