package tu;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.o;
import av0.q;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.choicebar.IslandPopUp;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.UniCartChoiceBarView;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import java.util.ArrayList;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n extends k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context h;

    @Nullable
    public final IslandPopUp i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n(@NotNull Context context, @NotNull UniCartChoiceBarView uniCartChoiceBarView, @Nullable IslandPopUp islandPopUp) {
        super(context, uniCartChoiceBarView);
        kotlin.jvm.internal.i.f(uniCartChoiceBarView, "anchorView");
        this.h = context;
        this.i = islandPopUp;
        f(LayoutInflater.from(context).inflate(2131559486, (ViewGroup) null));
    }

    public static void i(n nVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-76151934")) {
            iSurgeon.surgeon$dispatch("-76151934", new Object[]{nVar, view});
        } else {
            kotlin.jvm.internal.i.f(nVar, "this$0");
            nVar.c();
        }
    }

    public static void j(n nVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826455487")) {
            iSurgeon.surgeon$dispatch("826455487", new Object[]{nVar, view});
        } else {
            kotlin.jvm.internal.i.f(nVar, "this$0");
            nVar.c();
        }
    }

    public static void k(n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "335227003")) {
            iSurgeon.surgeon$dispatch("335227003", new Object[]{nVar});
            return;
        }
        kotlin.jvm.internal.i.f(nVar, "this$0");
        try {
            nVar.c();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void l(RemoteImageView remoteImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "502869006")) {
            iSurgeon.surgeon$dispatch("502869006", new Object[]{remoteImageView});
            return;
        }
        try {
            remoteImageView.setVisibility(8);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // tu.k
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976967270")) {
            iSurgeon.surgeon$dispatch("-1976967270", new Object[]{this});
        } else {
            super.c();
        }
    }

    @Override // tu.k
    public final void f(@Nullable View view) {
        IslandPopUp islandPopUp;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1651665256")) {
            iSurgeon.surgeon$dispatch("1651665256", new Object[]{this, view});
            return;
        }
        super.f(view);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1922552516")) {
            iSurgeon2.surgeon$dispatch("-1922552516", new Object[]{this, view});
            return;
        }
        if (view == null || (islandPopUp = this.i) == null) {
            return;
        }
        String str = islandPopUp.gif;
        if (str != null && str.length() != 0) {
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131365847);
            try {
                remoteImageViewFindViewById.load(islandPopUp.gif);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            view.postDelayed(new com.aliexpress.android.aeaicart.ui.d(remoteImageViewFindViewById, 1), 2000L);
        }
        view.findViewById(2131365837).load(islandPopUp.icon);
        TextView textView = (TextView) view.findViewById(2131367568);
        String str2 = islandPopUp.text;
        textView.setText(str2 != null ? com.aliexpress.htmlspannable.a.a(textView, str2) : null);
        ((TextView) view.findViewById(2131367181)).setOnClickListener(new av0.k(this, 9));
        ArrayList<String> arrayList = islandPopUp.subText;
        if (arrayList != null) {
            for (String str3 : arrayList) {
                TextView textView2 = new TextView(this.h);
                textView2.setTextColor(Color.parseColor("#191919"));
                textView2.setTextSize(1, 18.0f);
                kotlin.jvm.internal.i.e(str3, "subTextItem");
                textView2.setText(com.aliexpress.htmlspannable.a.a(textView2, str3));
                ((LinearLayout) view.findViewById(2131364876)).addView(textView2);
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.width = -2;
                    layoutParams2.gravity = 17;
                }
            }
        }
        view.setOnClickListener(new q(this, 6));
    }

    @Override // tu.k
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775991095")) {
            iSurgeon.surgeon$dispatch("-1775991095", new Object[]{this});
        } else {
            super.h();
            d().postDelayed(new o(this, 6), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        }
    }
}
