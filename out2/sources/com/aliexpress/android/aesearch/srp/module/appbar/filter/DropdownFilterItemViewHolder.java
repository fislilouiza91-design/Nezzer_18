package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.payment.ui.widgets.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DropdownFilterItemViewHolder extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final iy.a a;

    @NotNull
    public final kotlin.e b;

    @NotNull
    public final kotlin.e c;

    @NotNull
    public final kotlin.e d;

    public DropdownFilterItemViewHolder(@NotNull View view) {
        super(view);
        this.a = new iy.a(view);
        this.b = kotlin.f.b(new kv1.a<LinearLayout>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.DropdownFilterItemViewHolder$llRoot$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final LinearLayout m498invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1999313447") ? (LinearLayout) iSurgeon.surgeon$dispatch("1999313447", new Object[]{this}) : (LinearLayout) this.this$0.a.b(2131364681);
            }
        });
        this.c = kotlin.f.b(new kv1.a<TextView>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.DropdownFilterItemViewHolder$tvTitle$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final TextView m499invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1197990424") ? (TextView) iSurgeon.surgeon$dispatch("-1197990424", new Object[]{this}) : (TextView) this.this$0.a.b(2131367381);
            }
        });
        this.d = kotlin.f.b(new kv1.a<ImageView>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.DropdownFilterItemViewHolder$ivArrow$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ImageView m497invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "956293634") ? (ImageView) iSurgeon.surgeon$dispatch("956293634", new Object[]{this}) : (ImageView) this.this$0.a.b(2131364223);
            }
        });
    }

    public static void S(RapidFilterAdapter$onBindViewHolder$2$1 rapidFilterAdapter$onBindViewHolder$2$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205491263")) {
            iSurgeon.surgeon$dispatch("1205491263", new Object[]{rapidFilterAdapter$onBindViewHolder$2$1, view});
        } else {
            rapidFilterAdapter$onBindViewHolder$2$1.invoke();
        }
    }

    public final void T(@NotNull d00.a aVar, boolean z, @NotNull RapidFilterAdapter$onBindViewHolder$2$1 rapidFilterAdapter$onBindViewHolder$2$1) {
        String strH;
        Object next;
        String strI;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1354973117")) {
            iSurgeon.surgeon$dispatch("-1354973117", new Object[]{this, aVar, Boolean.valueOf(z), rapidFilterAdapter$onBindViewHolder$2$1});
            return;
        }
        boolean zA = aVar.a();
        if (!i.a(aVar.j(), "sort") && zA) {
            Iterator<T> it = aVar.b().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((d00.b) next).g());
            d00.b bVar = (d00.b) next;
            strH = (bVar == null || (strI = bVar.i()) == null || strI.length() <= 0) ? aVar.h() : bVar.i();
        } else {
            strH = aVar.h();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-154387584");
        kotlin.e eVar = this.c;
        TextView textView = zSupport ? (TextView) iSurgeon2.surgeon$dispatch("-154387584", new Object[]{this}) : (TextView) eVar.getValue();
        if (textView != null) {
            textView.setText(strH);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        TextView textView2 = InstrumentAPI.support(iSurgeon3, "-154387584") ? (TextView) iSurgeon3.surgeon$dispatch("-154387584", new Object[]{this}) : (TextView) eVar.getValue();
        if (textView2 != null) {
            textView2.setTextColor(Color.parseColor(zA ? "#F00633" : "#191919"));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-952299410")) {
            iIntValue = ((Integer) iSurgeon4.surgeon$dispatch("-952299410", new Object[]{this, Boolean.valueOf(zA), Boolean.valueOf(z)})).intValue();
        } else if (!zA && !z) {
            iIntValue = 2131233911;
        } else if (zA || !z) {
            iIntValue = (!zA || z) ? 2131233916 : 2131233915;
        } else {
            iIntValue = 2131233912;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        ImageView imageView = InstrumentAPI.support(iSurgeon5, "-527769878") ? (ImageView) iSurgeon5.surgeon$dispatch("-527769878", new Object[]{this}) : (ImageView) this.d.getValue();
        if (imageView != null) {
            imageView.setImageResource(iIntValue);
        }
        if (z) {
            LinearLayout linearLayoutU = U();
            if (linearLayoutU != null) {
                linearLayoutU.setBackgroundColor(0);
            }
        } else if (zA) {
            LinearLayout linearLayoutU2 = U();
            if (linearLayoutU2 != null) {
                linearLayoutU2.setBackgroundResource(2131231241);
            }
        } else {
            LinearLayout linearLayoutU3 = U();
            if (linearLayoutU3 != null) {
                linearLayoutU3.setBackgroundResource(2131231242);
            }
        }
        ((RecyclerView.ViewHolder) this).itemView.setSelected(zA);
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "837276943")) {
            iSurgeon6.surgeon$dispatch("837276943", new Object[]{this, strH, Boolean.valueOf(zA)});
        } else {
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(1);
            ((RecyclerView.ViewHolder) this).itemView.setAccessibilityDelegate(new a(strH, zA));
        }
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new o(rapidFilterAdapter$onBindViewHolder$2$1, 1));
    }

    public final LinearLayout U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1348848611") ? (LinearLayout) iSurgeon.surgeon$dispatch("-1348848611", new Object[]{this}) : (LinearLayout) this.b.getValue();
    }
}
