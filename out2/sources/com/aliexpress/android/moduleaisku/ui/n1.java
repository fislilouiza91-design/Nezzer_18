package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n1 extends te.d<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SpannableStringBuilder b;
    public final /* synthetic */ AISkuNPUSTitleProvider.AISkuNPANCTitleViewHolder c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Ref.IntRef e;
    public final /* synthetic */ int f;
    public final /* synthetic */ JSONArray g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(SpannableStringBuilder spannableStringBuilder, AISkuNPUSTitleProvider.AISkuNPANCTitleViewHolder aISkuNPANCTitleViewHolder, int i, Ref.IntRef intRef, int i2, JSONArray jSONArray, Context context) {
        super(context);
        this.b = spannableStringBuilder;
        this.c = aISkuNPANCTitleViewHolder;
        this.d = i;
        this.e = intRef;
        this.f = i2;
        this.g = jSONArray;
    }

    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013406065")) {
            iSurgeon.surgeon$dispatch("-1013406065", new Object[]{this, bitmap});
            return;
        }
        AISkuNPUSTitleProvider.AISkuNPANCTitleViewHolder aISkuNPANCTitleViewHolder = this.c;
        com.aliexpress.android.moduleaisku.ui.component.k kVar = new com.aliexpress.android.moduleaisku.ui.component.k(((RecyclerView.ViewHolder) aISkuNPANCTitleViewHolder).itemView.getContext(), com.aliexpress.android.moduleaisku.util.i.a(bitmap, this.d), 1);
        Ref.IntRef intRef = this.e;
        int i = intRef.element;
        SpannableStringBuilder spannableStringBuilder = this.b;
        spannableStringBuilder.setSpan(kVar, i, 2 + i, 33);
        intRef.element += 3;
        if (this.f == this.g.size() - 1) {
            aISkuNPANCTitleViewHolder.b.setText(spannableStringBuilder);
        }
    }
}
