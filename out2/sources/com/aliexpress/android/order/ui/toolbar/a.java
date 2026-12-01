package com.aliexpress.android.order.ui.toolbar;

import ah1.d;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.u2;
import com.aliexpress.android.order.ui.OrderDetailActivity;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AppCompatActivity a;

    @Nullable
    public final LinearLayout b;

    @Nullable
    public final TextView c;

    @Nullable
    public final TextView d;

    @Nullable
    public final TextView e;

    @Nullable
    public final TextView f;

    public a(@NotNull AppCompatActivity appCompatActivity) {
        this.a = appCompatActivity;
        this.b = (LinearLayout) appCompatActivity.findViewById(2131361985);
        this.c = (TextView) appCompatActivity.findViewById(2131361988);
        this.d = (TextView) appCompatActivity.findViewById(2131361982);
        this.e = (TextView) appCompatActivity.findViewById(2131361983);
        this.f = (TextView) appCompatActivity.findViewById(2131361989);
    }

    public static void a(a aVar, String str, View view) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562625188")) {
            iSurgeon.surgeon$dispatch("-562625188", new Object[]{aVar, str, view});
            return;
        }
        i.f(aVar, "this$0");
        AppCompatActivity appCompatActivity = aVar.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "270810469")) {
            iSurgeon2.surgeon$dispatch("270810469", new Object[]{aVar});
        } else {
            try {
                ke.i.E(OrderDetailActivity.PAGE_NAME, "Help_Icon_Click", "a1z65.orderdetail.helpbtn.0", new LinkedHashMap());
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.b("OrderDetailToolbar", "reportHelpClick failed", th2, new Object[0]);
            }
        }
        String str2 = "https://so.aliexpress.com/s/ByrOrdls?fromCode=ByrOrdls";
        try {
            try {
                String appLanguage = tg0.i.e().getAppLanguage();
                i.e(appLanguage, "getInstance().appLanguage");
                str2 = "https://so.aliexpress.com/s/ByrOrdls?fromCode=ByrOrdls&language=" + ((String[]) w.M(appLanguage, new String[]{"_"}, 0, 6).toArray(new String[0]))[0];
            } catch (Exception e) {
                com.aliexpress.service.utils.l.c("OrderDetailToolbar", "language parse error: " + e.getMessage(), new Object[0]);
            }
            String str3 = str2 + "&fromscene=orderdetail&from=orderdetail";
            if (str != null && str.length() != 0) {
                str3 = str3 + "&orderId=" + str;
            }
            Bundle bundle = new Bundle();
            bundle.putString(DialogData.ActionBtn.ACTION_URL, str3);
            bundle.putString("_title", appCompatActivity.getString(2131891120));
            bundle.putBoolean("extra_hide_search_menu", true);
            Nav.d(appCompatActivity).C(bundle).z("https://m.aliexpress.com/app/web_view.htm");
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.c("OrderDetailToolbar", d.a(e2, new StringBuilder("setHelpBtn failed: ")), new Object[0]);
        }
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980919241")) {
            iSurgeon.surgeon$dispatch("-980919241", new Object[]{this, str});
            return;
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            textView.setText(str);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.f;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(8);
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-689025757")) {
            iSurgeon.surgeon$dispatch("-689025757", new Object[]{this, str});
            return;
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setOnClickListener(new u2(this, str, 1));
        }
    }
}
