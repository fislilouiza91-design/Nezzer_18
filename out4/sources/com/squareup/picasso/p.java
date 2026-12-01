package com.squareup.picasso;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicInteger;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {
    public final Picasso a;
    public int b;

    static {
        new AtomicInteger();
    }

    public p(Picasso picasso) {
        picasso.getClass();
        this.a = picasso;
    }

    public final void a(ImageView imageView) {
        System.nanoTime();
        ByteString byteString = w.a;
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        Picasso picasso = this.a;
        picasso.a(imageView);
        int i = this.b;
        Drawable drawable = i != 0 ? picasso.b.getDrawable(i) : null;
        int i2 = m.a;
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof Animatable) {
            ((Animatable) imageView.getDrawable()).start();
        }
    }
}
