package com.alibaba.global.payment.ui.widgets;

import android.app.Dialog;
import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b1 extends Dialog {
    public b1(@NotNull Context context) {
        super(context, 2131952249);
        setContentView(2131560477);
        Glide.with(context).p(2131233694).U((ImageView) findViewById(2131364918));
        setCancelable(false);
    }
}
