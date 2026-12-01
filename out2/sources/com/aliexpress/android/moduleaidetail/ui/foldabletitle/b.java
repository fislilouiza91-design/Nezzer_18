package com.aliexpress.android.moduleaidetail.ui.foldabletitle;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import te.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends d<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int b;
    public final /* synthetic */ FoldableTitleProvider.FoldableTitleHolder c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i, FoldableTitleProvider.FoldableTitleHolder foldableTitleHolder, int i2, int i3, Context context) {
        super(context);
        this.b = i;
        this.c = foldableTitleHolder;
        this.d = i2;
        this.e = i3;
    }

    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128982492")) {
            iSurgeon.surgeon$dispatch("1128982492", new Object[]{this, bitmap});
            return;
        }
        FoldableTitleProvider.FoldableTitleHolder foldableTitleHolder = this.c;
        int i = foldableTitleHolder.i;
        int i2 = this.b;
        if (i2 != i) {
            return;
        }
        if (!foldableTitleHolder.Z()) {
            FoldableTitleProvider.FoldableTitleHolder.X(foldableTitleHolder, i2);
            return;
        }
        Bitmap bitmapY = FoldableTitleProvider.FoldableTitleHolder.Y(foldableTitleHolder, bitmap, this.d);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(((RecyclerView.ViewHolder) foldableTitleHolder).itemView.getResources(), bitmapY);
        bitmapDrawable.setBounds(0, 0, bitmapY.getWidth(), bitmapY.getHeight());
        SpannableStringBuilder spannableStringBuilder = foldableTitleHolder.h;
        if (spannableStringBuilder == null) {
            return;
        }
        int i3 = this.e * 2;
        int i4 = 2 + i3;
        if (i4 <= spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(new c(bitmapDrawable), i3, i4, 33);
        }
        FoldableTitleProvider.FoldableTitleHolder.X(foldableTitleHolder, i2);
    }
}
