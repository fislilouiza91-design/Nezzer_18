package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f1 implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f1 a = new f1();

    public static void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-97069491")) {
            iSurgeon.surgeon$dispatch("-97069491", new Object[]{context});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1248583582")) {
            iSurgeon2.surgeon$dispatch("1248583582", new Object[]{a, context});
        } else {
            context.getSharedPreferences("detail_im_popup_bubble", 0).edit().putLong("last_showtime", System.currentTimeMillis()).apply();
        }
    }

    public static void d(JSONObject jSONObject, Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464277048")) {
            iSurgeon.surgeon$dispatch("-464277048", new Object[]{jSONObject, context, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "$anchorView");
        try {
            a.e(jSONObject, context, view);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.w
    public final void a(@NotNull z50.d dVar, @Nullable final View view, @NotNull Context context) {
        Object next;
        final JSONObject jSONObjectL;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528887396")) {
            iSurgeon.surgeon$dispatch("1528887396", new Object[]{this, dVar, view, context});
            return;
        }
        kotlin.jvm.internal.i.f(context, "ctx");
        if (view == null) {
            return;
        }
        Iterator it = kotlin.collections.r.g(new z50.a[]{dVar.h(), dVar.o(), dVar.r()}).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.i.a(((z50.a) next).i().getWireName(), "message"));
        z50.a aVar = (z50.a) next;
        if (aVar == null || (jSONObjectL = aVar.l("bubbleTip")) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1119405078")) {
            iSurgeon2.surgeon$dispatch("-1119405078", new Object[]{this, jSONObjectL, view});
            return;
        }
        final Context context2 = view.getContext();
        kotlin.jvm.internal.i.e(context2, "ctx");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1221901836") ? ((Boolean) iSurgeon3.surgeon$dispatch("-1221901836", new Object[]{this, context2})).booleanValue() : context2.getSharedPreferences("detail_im_popup_bubble", 0).getBoolean("has_clicked", false)) {
            return;
        }
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        view.post(new Runnable() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.d1
            @Override // java.lang.Runnable
            public final void run() {
                f1.d(jSONObjectL, context2, view);
            }
        });
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.w
    public final void b(@NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727576003")) {
            iSurgeon.surgeon$dispatch("-1727576003", new Object[]{this, fragmentActivity});
        } else {
            kotlin.jvm.internal.i.f(fragmentActivity, "ctx");
            fragmentActivity.getSharedPreferences("detail_im_popup_bubble", 0).edit().putBoolean("has_clicked", true).apply();
        }
    }

    public final void e(JSONObject jSONObject, final Context context, View view) {
        boolean zBooleanValue;
        View viewInflate;
        AppCompatTextView appCompatTextViewFindViewById;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5706013")) {
            iSurgeon.surgeon$dispatch("5706013", new Object[]{this, jSONObject, context, view});
            return;
        }
        String string = jSONObject.getString("content");
        String string2 = jSONObject.getString("intervalHours");
        int iIntValue = (string2 == null || (numH = kotlin.text.s.h(string2)) == null) ? 0 : numH.intValue();
        if (string == null || kotlin.text.w.E(string)) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "922546785")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("922546785", new Object[]{this, Integer.valueOf(iIntValue), context})).booleanValue();
        } else {
            long j = context.getSharedPreferences("detail_im_popup_bubble", 0).getLong("last_showtime", 0L);
            zBooleanValue = j != 0 && System.currentTimeMillis() - j < ((long) iIntValue) * 3600000;
        }
        if (zBooleanValue || (appCompatTextViewFindViewById = (viewInflate = LayoutInflater.from(context).inflate(2131559076, (ViewGroup) null)).findViewById(2131367211)) == null) {
            return;
        }
        appCompatTextViewFindViewById.setText(string);
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(com.aliexpress.service.utils.a.a(context, 117.0f), Integer.MIN_VALUE), -2);
        PopupWindow popupWindow = new PopupWindow(viewInflate, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight(), false);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(false);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.showAsDropDown(view, com.aliexpress.service.utils.a.a(context, -31.0f), viewInflate.getHeight(), 48);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.e1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                f1.c(context);
            }
        });
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.w
    public final void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420538646")) {
            iSurgeon.surgeon$dispatch("420538646", new Object[]{this});
        }
    }
}
