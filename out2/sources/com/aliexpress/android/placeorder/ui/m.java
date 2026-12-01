package com.aliexpress.android.placeorder.ui;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.LinkedHashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final PlaceOrderActivity a;

    @NotNull
    public final PlaceOrderActivity.AnonymousClass6 b;

    @NotNull
    public final PlaceOrderActivity.AnonymousClass7 c;

    @NotNull
    public final Handler d = new Handler(Looper.getMainLooper());

    @Nullable
    public PopupWindow e;
    public boolean f;

    public m(@NotNull PlaceOrderActivity placeOrderActivity, @NotNull PlaceOrderActivity.AnonymousClass6 anonymousClass6, @NotNull PlaceOrderActivity.AnonymousClass7 anonymousClass7) {
        this.a = placeOrderActivity;
        this.b = anonymousClass6;
        this.c = anonymousClass7;
    }

    public static void a(m mVar, OrderTotalData.PriceReminder priceReminder) {
        View viewInflate;
        GradientDrawable gradientDrawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-477290915")) {
            iSurgeon.surgeon$dispatch("-477290915", new Object[]{mVar, priceReminder});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-997359860")) {
            iSurgeon2.surgeon$dispatch("-997359860", new Object[]{mVar, priceReminder});
            return;
        }
        AEBasicActivity aEBasicActivity = mVar.a;
        if (aEBasicActivity.isFinishing() || aEBasicActivity.isDestroyed()) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-99300715")) {
            viewInflate = (View) iSurgeon3.surgeon$dispatch("-99300715", new Object[]{mVar, priceReminder});
        } else {
            viewInflate = LayoutInflater.from(aEBasicActivity).inflate(2131559522, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(2131365501);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "565520739")) {
                gradientDrawable = (GradientDrawable) iSurgeon4.surgeon$dispatch("565520739", new Object[]{mVar});
            } else {
                gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-434562791);
                gradientDrawable.setCornerRadius(aEBasicActivity.getResources().getDisplayMetrics().density * 6.0f);
            }
            textView.setBackground(gradientDrawable);
            textView.setText(priceReminder.reminder);
        }
        View view = (View) mVar.b.invoke();
        if (view == null) {
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1496358978")) {
            iSurgeon5.surgeon$dispatch("-1496358978", new Object[]{mVar, viewInflate, view, priceReminder});
            return;
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        float f = aEBasicActivity.getResources().getDisplayMetrics().density;
        int measuredHeight = (iArr[1] - viewInflate.getMeasuredHeight()) - ((int) (5 * f));
        boolean zP = com.aliexpress.service.utils.a.p(aEBasicActivity);
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "645426762")) {
            iSurgeon6.surgeon$dispatch("645426762", new Object[]{mVar, viewInflate, Boolean.valueOf(zP), Float.valueOf(f)});
        } else {
            View viewFindViewById = viewInflate.findViewById(2131365499);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    int i = (int) (17 * f);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMarginStart(zP ? 0 : i);
                    if (!zP) {
                        i = 0;
                    }
                    marginLayoutParams.setMarginEnd(i);
                    viewFindViewById.setLayoutParams(layoutParams);
                }
            }
        }
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, false);
        popupWindow.setBackgroundDrawable(new ColorDrawable());
        if (zP) {
            popupWindow.showAtLocation(view, 8388661, aEBasicActivity.getWindow().getDecorView().getWidth() - (view.getWidth() + iArr[0]), measuredHeight);
        } else {
            popupWindow.showAtLocation(view, 8388659, iArr[0], measuredHeight);
        }
        mVar.e = popupWindow;
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-677174978")) {
            iSurgeon7.surgeon$dispatch("-677174978", new Object[]{mVar});
        } else {
            ke.f fVar = (ke.f) mVar.c.invoke();
            if (fVar != null) {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(ke.i.p(fVar));
                    ke.i.f(fVar.getPage(), "PriceReminder_Expose", linkedHashMap);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
        mVar.f = true;
        mVar.d.postDelayed(new com.aliexpress.android.globalhouyiadapter.i(mVar, 2), priceReminder.resolveDurationMs());
    }

    public static void b(m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755517506")) {
            iSurgeon.surgeon$dispatch("1755517506", new Object[]{mVar});
        } else {
            kotlin.jvm.internal.i.f(mVar, "this$0");
            mVar.c();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758473277")) {
            iSurgeon.surgeon$dispatch("-758473277", new Object[]{this});
            return;
        }
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.e = null;
    }

    public final void d(@Nullable OrderTotalData.PriceReminder priceReminder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482372741")) {
            iSurgeon.surgeon$dispatch("-1482372741", new Object[]{this, priceReminder});
            return;
        }
        Handler handler = this.d;
        handler.removeCallbacksAndMessages(null);
        c();
        if (priceReminder != null) {
            if (!priceReminder.isDisplayable()) {
                priceReminder = null;
            }
            if (priceReminder == null) {
                return;
            }
            handler.postDelayed(new com.alibaba.global.verifysdk.card.c(this, priceReminder, 1), this.f ? 0L : 1000L);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370872614")) {
            iSurgeon.surgeon$dispatch("1370872614", new Object[]{this});
        } else {
            this.d.removeCallbacksAndMessages(null);
            c();
        }
    }
}
