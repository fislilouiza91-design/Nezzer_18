package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FilterEntranceViewHolder extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final iy.a a;

    @NotNull
    public final kotlin.e b;

    @NotNull
    public final kotlin.e c;

    @NotNull
    public final kotlin.e d;

    public FilterEntranceViewHolder(@NotNull View view) {
        super(view);
        this.a = new iy.a(view);
        this.b = kotlin.f.b(new kv1.a<LinearLayout>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.FilterEntranceViewHolder$llRoot$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final LinearLayout m501invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1075005913") ? (LinearLayout) iSurgeon.surgeon$dispatch("1075005913", new Object[]{this}) : (LinearLayout) this.this$0.a.b(2131364682);
            }
        });
        this.c = kotlin.f.b(new kv1.a<ImageView>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.FilterEntranceViewHolder$ivIcon$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ImageView m500invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-561106926") ? (ImageView) iSurgeon.surgeon$dispatch("-561106926", new Object[]{this}) : (ImageView) this.this$0.a.b(2131364224);
            }
        });
        this.d = kotlin.f.b(new kv1.a<TextView>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.FilterEntranceViewHolder$tvText$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final TextView m502invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1970387401") ? (TextView) iSurgeon.surgeon$dispatch("1970387401", new Object[]{this}) : (TextView) this.this$0.a.b(2131367380);
            }
        });
    }

    public static void S(RapidFilterBarView$setData$newAdapter$1 rapidFilterBarView$setData$newAdapter$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931676532")) {
            iSurgeon.surgeon$dispatch("-1931676532", new Object[]{rapidFilterBarView$setData$newAdapter$1, view});
        } else {
            i.f(rapidFilterBarView$setData$newAdapter$1, "$onClick");
            rapidFilterBarView$setData$newAdapter$1.invoke();
        }
    }

    public final void T(boolean z, boolean z2, int i, @NotNull RapidFilterBarView$setData$newAdapter$1 rapidFilterBarView$setData$newAdapter$1) {
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107870861")) {
            iSurgeon.surgeon$dispatch("1107870861", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i), rapidFilterBarView$setData$newAdapter$1});
            return;
        }
        i.f(rapidFilterBarView$setData$newAdapter$1, "onClick");
        String string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131890622);
        if (i > 0) {
            string = string + '(' + i + ')';
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        TextView textView = InstrumentAPI.support(iSurgeon2, "-1781381121") ? (TextView) iSurgeon2.surgeon$dispatch("-1781381121", new Object[]{this}) : (TextView) this.d.getValue();
        if (textView != null) {
            textView.setText(string);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon3, "-1190624189") ? ((Boolean) iSurgeon3.surgeon$dispatch("-1190624189", new Object[]{this})).booleanValue() : dh0.f.d();
        kotlin.e eVar = this.c;
        if (zBooleanValue) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            dh0.f.j(InstrumentAPI.support(iSurgeon4, "-1193168548") ? (ImageView) iSurgeon4.surgeon$dispatch("-1193168548", new Object[]{this}) : (ImageView) eVar.getValue());
            i2 = 2131232892;
        } else {
            i2 = z ? 2131233910 : 2131233909;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        ImageView imageView = InstrumentAPI.support(iSurgeon5, "-1193168548") ? (ImageView) iSurgeon5.surgeon$dispatch("-1193168548", new Object[]{this}) : (ImageView) eVar.getValue();
        if (imageView != null) {
            imageView.setImageResource(i2);
        }
        kotlin.e eVar2 = this.b;
        if (z2) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            LinearLayout linearLayout = InstrumentAPI.support(iSurgeon6, "-1752919729") ? (LinearLayout) iSurgeon6.surgeon$dispatch("-1752919729", new Object[]{this}) : (LinearLayout) eVar2.getValue();
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(0);
            }
        } else {
            ISurgeon iSurgeon7 = $surgeonFlag;
            LinearLayout linearLayout2 = InstrumentAPI.support(iSurgeon7, "-1752919729") ? (LinearLayout) iSurgeon7.surgeon$dispatch("-1752919729", new Object[]{this}) : (LinearLayout) eVar2.getValue();
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(2131231242);
            }
        }
        i.e(string, "label");
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-1787142413")) {
            iSurgeon8.surgeon$dispatch("-1787142413", new Object[]{this, string});
        } else {
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(1);
            ((RecyclerView.ViewHolder) this).itemView.setAccessibilityDelegate(new b(string));
        }
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new com.aliexpress.android.aehome.page.b(rapidFilterBarView$setData$newAdapter$1, 1));
    }
}
