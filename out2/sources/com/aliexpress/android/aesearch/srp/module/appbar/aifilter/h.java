package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final p<String, Integer, l> a;

    @NotNull
    public final kv1.a<String> b;

    @Nullable
    public final View c;

    @Nullable
    public final ImageView d;

    @Nullable
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull View view, @NotNull p<? super String, ? super Integer, l> pVar, @NotNull kv1.a<String> aVar) {
        super(view);
        kotlin.jvm.internal.i.f(pVar, "onTermClick");
        kotlin.jvm.internal.i.f(aVar, "getSelectedTerm");
        this.a = pVar;
        this.b = aVar;
        this.c = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364625);
        this.d = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364432);
        this.e = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131368043);
    }

    public static void S(h hVar, String str, int i, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939587287")) {
            iSurgeon.surgeon$dispatch("-1939587287", new Object[]{hVar, str, Integer.valueOf(i), view});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$term");
        hVar.a.invoke(str, Integer.valueOf(i));
    }

    public final void T(final int i, @NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417406208")) {
            iSurgeon.surgeon$dispatch("-1417406208", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "term");
        boolean zA = kotlin.jvm.internal.i.a(this.b.invoke(), str);
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-941837803")) {
            iSurgeon2.surgeon$dispatch("-941837803", new Object[]{this, Boolean.valueOf(zA)});
        } else {
            float f = ((RecyclerView.ViewHolder) this).itemView.getResources().getDisplayMetrics().density;
            float f2 = 16.0f * f;
            int i2 = (int) (f * 1.0f);
            ImageView imageView = this.d;
            View view = this.c;
            if (zA) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#F2F1FF"), Color.parseColor("#F1F4FF")});
                gradientDrawable.setCornerRadius(f2);
                gradientDrawable.setStroke(i2, Color.parseColor("#5852FF"));
                if (view != null) {
                    view.setBackground(gradientDrawable);
                }
                if (imageView != null) {
                    imageView.setImageResource(2131233880);
                }
            } else {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(-1);
                gradientDrawable2.setCornerRadius(f2);
                gradientDrawable2.setStroke(i2, Color.parseColor("#C0C8D3"));
                if (view != null) {
                    view.setBackground(gradientDrawable2);
                }
                if (imageView != null) {
                    imageView.setImageResource(2131233881);
                }
            }
        }
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                h.S(this.a, str, i, view2);
            }
        });
    }
}
