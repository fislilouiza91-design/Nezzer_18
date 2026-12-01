package com.aliexpress.android.placeorder.ui.floors.semiaddress;

import ae1.h;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.half.SemiAddressCornerMode;
import com.aliexpress.android.placeorder.usecase.floors.j;
import com.aliexpress.android.placeorder.usecase.floors.k;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/semiaddress/SemiAddressHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/placeorder/ui/floors/semiaddress/c;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiAddressHolder extends ANCHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final k a;

    @NotNull
    public final TextView b;

    @NotNull
    public final TextView c;

    @NotNull
    public final AEIconFontView d;

    @NotNull
    public final j e;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SemiAddressCornerMode.values().length];
            iArr[SemiAddressCornerMode.ALL.ordinal()] = 1;
            iArr[SemiAddressCornerMode.TOP.ordinal()] = 2;
            iArr[SemiAddressCornerMode.BOTTOM.ordinal()] = 3;
            iArr[SemiAddressCornerMode.NONE.ordinal()] = 4;
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SemiAddressHolder(@NotNull View view, @NotNull k kVar) {
        super(view);
        i.f(kVar, "exposureGuard");
        this.a = kVar;
        View viewFindViewById = view.findViewById(2131365440);
        i.e(viewFindViewById, "itemView.findViewById(R.…er_semi_address_receiver)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131365441);
        i.e(viewFindViewById2, "itemView.findViewById(R.…der_semi_address_summary)");
        this.c = (TextView) viewFindViewById2;
        AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131365439);
        i.e(aEIconFontViewFindViewById, "itemView.findViewById(R.…order_semi_address_arrow)");
        this.d = aEIconFontViewFindViewById;
        this.e = new j(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static void S(SemiAddressHolder semiAddressHolder, c cVar, View view) throws NoWhenBranchMatchedException {
        String strA1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495199081")) {
            iSurgeon.surgeon$dispatch("1495199081", new Object[]{semiAddressHolder, cVar, view});
            return;
        }
        if (semiAddressHolder.e.a()) {
            ke.i.H("PlaceOrder", "SemiAddressClick", "PlaceOrder", cVar.b1());
            Context context = ((RecyclerView.ViewHolder) semiAddressHolder).itemView.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                return;
            }
            f80.a aVarF1 = cVar.f1();
            if (aVarF1 instanceof f80.a.c) {
                strA1 = cVar.a1(((f80.a.c) aVarF1).a());
            } else if (i.a(aVarF1, f80.a.b.a)) {
                strA1 = "https://ilogisticsaddress.aliexpress.com/addressList.htm";
            } else {
                if (!i.a(aVarF1, f80.a.C0113a.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                strA1 = "https://ilogisticsaddress.aliexpress.com/addaddress.htm";
            }
            Map<String, Object> mapE1 = cVar.e1();
            try {
                Nav navC = Nav.d(activity).c(1120);
                if (!mapE1.isEmpty()) {
                    navC.C(semiAddressHolder.T(mapE1));
                }
                Result.constructor-impl(Boolean.valueOf(navC.z(strA1)));
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public final Bundle T(Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845245234")) {
            return (Bundle) iSurgeon.surgeon$dispatch("1845245234", new Object[]{this, map});
        }
        Bundle bundle = new Bundle();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                bundle.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                bundle.putString(key, (String) value);
            }
        }
        return bundle;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        GradientDrawable gradientDrawable;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-139917850")) {
            iSurgeon.surgeon$dispatch("-139917850", new Object[]{this, cVar});
            return;
        }
        TextView textView = this.b;
        textView.setVisibility(8);
        textView.setText((CharSequence) null);
        TextView textView2 = this.c;
        textView2.setVisibility(8);
        textView2.setText((CharSequence) null);
        AEIconFontView aEIconFontView = this.d;
        aEIconFontView.setVisibility(0);
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(null);
        ((RecyclerView.ViewHolder) this).itemView.setBackground(null);
        if (cVar == null) {
            return;
        }
        if (cVar.h1()) {
            textView.setText(cVar.i1());
            textView.setVisibility(0);
            String strJ1 = cVar.j1();
            if (strJ1.length() > 0) {
                textView2.setText(strJ1);
                textView2.setVisibility(0);
            }
        }
        aEIconFontView.setText(com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) this).itemView.getContext()) ? ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131888415) : ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131888419));
        View view = ((RecyclerView.ViewHolder) this).itemView;
        SemiAddressCornerMode semiAddressCornerModeG1 = cVar.g1();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-66055949")) {
            gradientDrawable = (GradientDrawable) iSurgeon2.surgeon$dispatch("-66055949", new Object[]{this, semiAddressCornerModeG1});
        } else {
            float f = (12 * com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density) + 0.5f;
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT));
            int i = a.a[semiAddressCornerModeG1.ordinal()];
            if (i == 1) {
                gradientDrawable2.setCornerRadius(f);
            } else if (i == 2) {
                gradientDrawable2.setCornerRadii(new float[]{f, f, f, f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT});
            } else if (i == 3) {
                gradientDrawable2.setCornerRadii(new float[]{CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f, f, f, f});
            }
            gradientDrawable = gradientDrawable2;
        }
        view.setBackground(gradientDrawable);
        if (this.a.a()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(cVar.c1());
            ke.i.e("PlaceOrder", "SemiAddressExposure", (String) null, linkedHashMap);
        }
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new h(this, cVar, 1));
    }
}
