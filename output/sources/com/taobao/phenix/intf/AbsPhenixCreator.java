package com.taobao.phenix.intf;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AbsPhenixCreator {
    public AbsPhenixCreator error(int i12) {
        return this;
    }

    public abstract PhenixTicket fetch();

    public abstract PhenixTicket into(ImageView imageView);

    public AbsPhenixCreator onlyCache() {
        return this;
    }

    public AbsPhenixCreator placeholder(int i12) {
        return this;
    }

    public String url() {
        return "";
    }

    public AbsPhenixCreator error(Drawable drawable) {
        return this;
    }

    public AbsPhenixCreator placeholder(Drawable drawable) {
        return this;
    }
}
