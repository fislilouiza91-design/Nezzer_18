package com.alibaba.aliexpresshd.home.manager;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f8213a;

    public c(i0 i0Var) {
        this.f8213a = i0Var;
    }

    @Override // we.h
    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592302048")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-592302048", new Object[]{this, imageView, obj})).booleanValue();
        }
        Bitmap bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                float f10 = (width * 1.0f) / height;
                i0 i0Var = this.f8213a;
                float f11 = f10 * i0Var.R;
                ViewGroup.LayoutParams layoutParams = imageView == null ? null : imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) f11;
                }
                ViewGroup.LayoutParams layoutParams2 = imageView != null ? imageView.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    layoutParams2.height = i0Var.R;
                }
                if (imageView != null) {
                    imageView.requestLayout();
                }
            }
        }
        if (imageView == null) {
            return false;
        }
        imageView.setVisibility(0);
        return false;
    }

    @Override // we.h
    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1122564970")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1122564970", new Object[]{this, imageView})).booleanValue();
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        return false;
    }
}
