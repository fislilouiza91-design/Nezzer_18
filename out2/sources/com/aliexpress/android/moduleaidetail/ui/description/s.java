package com.aliexpress.android.moduleaidetail.ui.description;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s implements we.h<Drawable> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ View a;
    public final /* synthetic */ RemoteImageView b;

    public s(View view, RemoteImageView remoteImageView) {
        this.a = view;
        this.b = remoteImageView;
    }

    public final boolean a(ImageView imageView, Object obj) {
        Drawable drawable = (Drawable) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215525978")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1215525978", new Object[]{this, imageView, drawable})).booleanValue();
        }
        float intrinsicHeight = drawable.getIntrinsicHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int iA = com.aliexpress.service.utils.a.a(this.a.getContext(), 15.0f);
        RemoteImageView remoteImageView = this.b;
        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iA;
        }
        ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = (int) ((intrinsicWidth / intrinsicHeight) * iA);
        }
        remoteImageView.setImageDrawable(drawable);
        return true;
    }

    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236888392")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-236888392", new Object[]{this, imageView})).booleanValue();
        }
        return false;
    }
}
