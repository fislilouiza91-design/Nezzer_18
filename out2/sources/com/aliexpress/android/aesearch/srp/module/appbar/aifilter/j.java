package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.a0;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<l> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull View view, @NotNull kv1.a<l> aVar) {
        super(view);
        kotlin.jvm.internal.i.f(aVar, "onViewAllClick");
        this.a = aVar;
        ImageView imageView = (ImageView) view.findViewById(2131364458);
        if (imageView != null) {
            imageView.setImageResource(2131233875);
        }
        view.setOnClickListener(new a0(this, 1));
    }

    public static void S(j jVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076187003")) {
            iSurgeon.surgeon$dispatch("2076187003", new Object[]{jVar, view});
        } else {
            kotlin.jvm.internal.i.f(jVar, "this$0");
            jVar.a.invoke();
        }
    }
}
