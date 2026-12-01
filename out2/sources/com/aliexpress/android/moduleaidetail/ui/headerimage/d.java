package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements we.h<Drawable> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ HeaderImagePagerAdapter a;

    public d(HeaderImagePagerAdapter headerImagePagerAdapter) {
        this.a = headerImagePagerAdapter;
    }

    public final boolean a(ImageView imageView, Object obj) {
        Drawable drawable = (Drawable) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "411268524")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("411268524", new Object[]{this, imageView, drawable})).booleanValue();
        }
        HeaderImagePagerAdapter.e(this.a);
        return false;
    }

    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2060481114")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2060481114", new Object[]{this, imageView})).booleanValue();
        }
        HeaderImagePagerAdapter.e(this.a);
        return false;
    }
}
