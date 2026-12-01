package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.types.RapidFilterDisplayType;
import com.aliexpress.module.cart.anc.biz.components.invalid_product.UniInvalidProductVH;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class NormalFilterItemViewHolder extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final iy.a a;

    @NotNull
    public final kotlin.e b;

    @NotNull
    public final kotlin.e c;

    @NotNull
    public final kotlin.e d;

    public NormalFilterItemViewHolder(@NotNull View view) {
        super(view);
        this.a = new iy.a(view);
        this.b = kotlin.f.b(new kv1.a<LinearLayout>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.NormalFilterItemViewHolder$llRoot$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final LinearLayout m503invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1788335805") ? (LinearLayout) iSurgeon.surgeon$dispatch("1788335805", new Object[]{this}) : (LinearLayout) this.this$0.a.b(2131364683);
            }
        });
        this.c = kotlin.f.b(new kv1.a<RemoteImageView>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.NormalFilterItemViewHolder$rivImage$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final RemoteImageView m504invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "150065166") ? (RemoteImageView) iSurgeon.surgeon$dispatch("150065166", new Object[]{this}) : this.this$0.a.b(2131365846);
            }
        });
        this.d = kotlin.f.b(new kv1.a<TextView>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.NormalFilterItemViewHolder$tvText$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final TextView m505invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "199776429") ? (TextView) iSurgeon.surgeon$dispatch("199776429", new Object[]{this}) : (TextView) this.this$0.a.b(2131367380);
            }
        });
    }

    public static void S(d00.b bVar, NormalFilterItemViewHolder normalFilterItemViewHolder, RapidFilterAdapter$onBindViewHolder$1$1 rapidFilterAdapter$onBindViewHolder$1$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793222761")) {
            iSurgeon.surgeon$dispatch("-1793222761", new Object[]{bVar, normalFilterItemViewHolder, rapidFilterAdapter$onBindViewHolder$1$1, view});
            return;
        }
        i.f(normalFilterItemViewHolder, "this$0");
        boolean z = !bVar.g();
        normalFilterItemViewHolder.U(z);
        normalFilterItemViewHolder.V(z);
        rapidFilterAdapter$onBindViewHolder$1$1.invoke();
    }

    public final void T(@NotNull final d00.b bVar, @NotNull final RapidFilterAdapter$onBindViewHolder$1$1 rapidFilterAdapter$onBindViewHolder$1$1) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1350523780")) {
            iSurgeon.surgeon$dispatch("-1350523780", new Object[]{this, bVar, rapidFilterAdapter$onBindViewHolder$1$1});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1936951566")) {
            iSurgeon2.surgeon$dispatch("-1936951566", new Object[]{this, bVar});
        } else {
            RapidFilterDisplayType rapidFilterDisplayTypeA = bVar.a();
            RapidFilterDisplayType rapidFilterDisplayType = RapidFilterDisplayType.IMAGE;
            boolean z = rapidFilterDisplayTypeA == rapidFilterDisplayType || bVar.a() == RapidFilterDisplayType.IMAGE_TEXT;
            ISurgeon iSurgeon3 = $surgeonFlag;
            RemoteImageView remoteImageView = InstrumentAPI.support(iSurgeon3, "956239556") ? (RemoteImageView) iSurgeon3.surgeon$dispatch("956239556", new Object[]{this}) : (RemoteImageView) this.c.getValue();
            ViewGroup.LayoutParams layoutParams = null;
            if (!z || remoteImageView == null) {
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(8);
                }
                TextView textViewW = W();
                ViewGroup.LayoutParams layoutParams2 = textViewW != null ? textViewW.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(0);
                }
            } else {
                remoteImageView.setVisibility(0);
                if (bVar.a() == rapidFilterDisplayType) {
                    TextView textViewW2 = W();
                    if (textViewW2 != null) {
                        textViewW2.setVisibility(8);
                    }
                } else {
                    TextView textViewW3 = W();
                    if (textViewW3 != null) {
                        textViewW3.setVisibility(0);
                    }
                    TextView textViewW4 = W();
                    ViewGroup.LayoutParams layoutParams3 = textViewW4 != null ? textViewW4.getLayoutParams() : null;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMarginStart((int) (4 * com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density));
                    }
                }
                String strC = (!bVar.g() || bVar.d().length() <= 0) ? bVar.c() : bVar.d();
                float f = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density;
                Integer numH = s.h(bVar.b());
                int iIntValue = numH != null ? numH.intValue() : 0;
                Integer numH2 = s.h(bVar.e());
                int iIntValue2 = numH2 != null ? numH2.intValue() : 0;
                int i2 = (iIntValue <= 0 || iIntValue2 <= 0) ? -2 : (int) (((16 * f) * iIntValue2) / iIntValue);
                int i3 = (int) (16 * f);
                ViewGroup.LayoutParams layoutParams4 = remoteImageView.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.width = i2;
                    layoutParams4.height = i3;
                    layoutParams = layoutParams4;
                }
                remoteImageView.setLayoutParams(layoutParams);
                remoteImageView.load(strC);
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-163324056")) {
            iSurgeon4.surgeon$dispatch("-163324056", new Object[]{this, bVar});
        } else if (bVar.a() == RapidFilterDisplayType.IMAGE) {
            TextView textViewW5 = W();
            if (textViewW5 != null) {
                textViewW5.setVisibility(8);
            }
        } else {
            TextView textViewW6 = W();
            if (textViewW6 != null) {
                textViewW6.setVisibility(0);
            }
            TextView textViewW7 = W();
            if (textViewW7 != null) {
                textViewW7.setText(bVar.i());
            }
            V(bVar.g());
        }
        U(bVar.g());
        String strI = bVar.i();
        boolean zG = bVar.g();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1919629861")) {
            iSurgeon5.surgeon$dispatch("1919629861", new Object[]{this, strI, Boolean.valueOf(zG)});
        } else {
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(1);
            ((RecyclerView.ViewHolder) this).itemView.setAccessibilityDelegate(new d(strI, zG));
        }
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        NormalFilterItemViewHolder.S((d00.b) bVar, (NormalFilterItemViewHolder) this, (RapidFilterAdapter$onBindViewHolder$1$1) rapidFilterAdapter$onBindViewHolder$1$1, view);
                        break;
                    default:
                        UniInvalidProductVH.VH.Z(view, this, (UniInvalidProductVH) rapidFilterAdapter$onBindViewHolder$1$1, (em0.a) bVar);
                        break;
                }
            }
        });
    }

    public final void U(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1860026196")) {
            iSurgeon.surgeon$dispatch("1860026196", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        kotlin.e eVar = this.b;
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            LinearLayout linearLayout = InstrumentAPI.support(iSurgeon2, "-266495693") ? (LinearLayout) iSurgeon2.surgeon$dispatch("-266495693", new Object[]{this}) : (LinearLayout) eVar.getValue();
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(2131231241);
            }
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            LinearLayout linearLayout2 = InstrumentAPI.support(iSurgeon3, "-266495693") ? (LinearLayout) iSurgeon3.surgeon$dispatch("-266495693", new Object[]{this}) : (LinearLayout) eVar.getValue();
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(2131231242);
            }
        }
        ((RecyclerView.ViewHolder) this).itemView.setSelected(z);
    }

    public final void V(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1808436345")) {
            iSurgeon.surgeon$dispatch("1808436345", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        TextView textViewW = W();
        if (textViewW != null) {
            textViewW.setTextColor(Color.parseColor(z ? "#F00633" : "#191919"));
        }
    }

    public final TextView W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1976754659") ? (TextView) iSurgeon.surgeon$dispatch("1976754659", new Object[]{this}) : (TextView) this.d.getValue();
    }
}
