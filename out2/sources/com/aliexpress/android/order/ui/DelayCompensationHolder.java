package com.aliexpress.android.order.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/order/ui/DelayCompensationHolder;", "Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Lcom/aliexpress/android/order/viewmodel/d;", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DelayCompensationHolder extends OrderBaseFloorHolder<com.aliexpress.android.order.viewmodel.d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @Nullable
    public final TextView a;

    @Nullable
    public final TextView b;

    @Nullable
    public final TextView c;

    @Nullable
    public com.aliexpress.android.order.viewmodel.d d;
    public boolean e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@Nullable x70.o oVar, @Nullable ke.f fVar, @NotNull String str, @NotNull String str2) {
            Map<String, String> mapA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-30439622")) {
                return (String) iSurgeon.surgeon$dispatch("-30439622", new Object[]{this, oVar, fVar, str, str2});
            }
            String str3 = (oVar == null || (mapA = oVar.a()) == null) ? null : mapA.get("spm-cnt");
            if (str3 != null && str3.length() != 0) {
                return str3;
            }
            String strJ = fVar != null ? ke.i.j(fVar, str, str2, "0") : null;
            if (strJ != null) {
                return strJ;
            }
            return "a1z65." + str + '.' + str2 + ".0";
        }

        public final boolean b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1988287293") ? ((Boolean) iSurgeon.surgeon$dispatch("1988287293", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "OPEN_NEW_WINDOW");
        }
    }

    public DelayCompensationHolder(@NotNull View view) {
        super(view);
        this.a = (TextView) view.findViewById(2131362068);
        this.b = (TextView) view.findViewById(2131362050);
        this.c = (TextView) view.findViewById(2131361991);
    }

    public static void T(DelayCompensationHolder delayCompensationHolder, com.aliexpress.android.order.viewmodel.d dVar, x70.a aVar, View view) {
        String strB;
        Map<String, String> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330725240")) {
            iSurgeon.surgeon$dispatch("-1330725240", new Object[]{delayCompensationHolder, dVar, aVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(delayCompensationHolder, "this$0");
        kotlin.jvm.internal.i.f(dVar, "$vm");
        a aVar2 = f;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "844724824")) {
            iSurgeon2.surgeon$dispatch("844724824", new Object[]{delayCompensationHolder, dVar, aVar});
            return;
        }
        String strC = aVar.c();
        if (strC == null || strC.length() == 0) {
            return;
        }
        try {
            x70.o oVarS0 = dVar.S0();
            Context context = ((RecyclerView.ViewHolder) delayCompensationHolder).itemView.getContext();
            ke.f fVar = context instanceof ke.f ? (ke.f) context : null;
            String page = fVar != null ? fVar.getPage() : null;
            if (page == null) {
                page = "Page_OrderDetail";
            }
            if (oVarS0 == null || (strB = oVarS0.b()) == null) {
                strB = InitSecurityBridge.BLANK_STRING;
            }
            ke.i.E(page, strB, aVar2.a(oVarS0, fVar, page, strB), (oVarS0 == null || (mapA = oVarS0.a()) == null) ? new LinkedHashMap() : kotlin.collections.i0.s(mapA));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        Context context2 = ((RecyclerView.ViewHolder) delayCompensationHolder).itemView.getContext();
        if (aVar2.b(aVar.a())) {
            Nav.d(context2).z(strC);
        } else {
            delayCompensationHolder.U(strC);
        }
    }

    @Override // com.aliexpress.android.order.ui.OrderBaseFloorHolder
    public final void S(dt.a aVar) {
        String strP0;
        com.aliexpress.android.order.viewmodel.d dVar = (com.aliexpress.android.order.viewmodel.d) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018206328")) {
            iSurgeon.surgeon$dispatch("-1018206328", new Object[]{this, dVar});
            return;
        }
        this.d = dVar;
        this.e = false;
        if (dVar == null) {
            return;
        }
        String str = InitSecurityBridge.BLANK_STRING;
        TextView textView = this.a;
        if (textView != null) {
            String title = dVar.getTitle();
            if (title == null) {
                title = InitSecurityBridge.BLANK_STRING;
            }
            textView.setText(title);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            String content = dVar.getContent();
            if (content == null) {
                content = InitSecurityBridge.BLANK_STRING;
            }
            textView2.setText(content);
        }
        x70.a aVarO0 = dVar.O0();
        TextView textView3 = this.c;
        if (aVarO0 != null) {
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (textView3 != null) {
                String strD = aVarO0.d();
                if (strD != null) {
                    str = strD;
                }
                textView3.setText(str);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "369519971")) {
                iSurgeon2.surgeon$dispatch("369519971", new Object[]{this, aVarO0});
            } else {
                z70.d dVar2 = z70.d.a;
                int iA = dVar2.a(-657931, aVarO0.b());
                int iA2 = dVar2.a(-15132391, aVarO0.e());
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iA);
                ISurgeon iSurgeon3 = $surgeonFlag;
                gradientDrawable.setCornerRadius(InstrumentAPI.support(iSurgeon3, "-485507688") ? ((Float) iSurgeon3.surgeon$dispatch("-485507688", new Object[]{this, Float.valueOf(25.0f)})).floatValue() : ((RecyclerView.ViewHolder) this).itemView.getResources().getDisplayMetrics().density * 25.0f);
                if (textView3 != null) {
                    textView3.setBackground(gradientDrawable);
                }
                if (textView3 != null) {
                    textView3.setTextColor(iA2);
                }
            }
            if (textView3 != null) {
                textView3.setOnClickListener(new com.alibaba.aliexpress.android.search.core.ahe.holder.m(1, this, dVar, aVarO0));
            }
        } else if (textView3 != null) {
            textView3.setVisibility(8);
        }
        if (!dVar.N0() || (strP0 = dVar.P0()) == null || strP0.length() == 0) {
            return;
        }
        String strP1 = dVar.P0();
        kotlin.jvm.internal.i.c(strP1);
        U(strP1);
        dVar.U0();
    }

    public final void U(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872795255")) {
            iSurgeon.surgeon$dispatch("1872795255", new Object[]{this, str});
        } else {
            a9.f.a(((RecyclerView.ViewHolder) this).itemView.getContext(), androidx.credentials.e.a(DialogData.ActionBtn.ACTION_URL, str, "containerHeight", "42"), "http://m.aliexpress.com/app/w/halfscreenwebview.htm");
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public final void onVisibleChanged(boolean z) {
        String strC;
        Map<String, String> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413948750")) {
            iSurgeon.surgeon$dispatch("413948750", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (!z || this.e) {
            return;
        }
        this.e = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1281209804")) {
            iSurgeon2.surgeon$dispatch("1281209804", new Object[]{this});
            return;
        }
        try {
            com.aliexpress.android.order.viewmodel.d dVar = this.d;
            if (dVar == null) {
                return;
            }
            x70.o oVarS0 = dVar.S0();
            ke.f context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            ke.f fVar = context instanceof ke.f ? context : null;
            String page = fVar != null ? fVar.getPage() : null;
            if (page == null) {
                page = "Page_OrderDetail";
            }
            if (oVarS0 == null || (strC = oVarS0.c()) == null) {
                strC = InitSecurityBridge.BLANK_STRING;
            }
            ke.i.e(page, strC, f.a(oVarS0, fVar, page, strC), (oVarS0 == null || (mapA = oVarS0.a()) == null) ? new LinkedHashMap() : kotlin.collections.i0.s(mapA));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
