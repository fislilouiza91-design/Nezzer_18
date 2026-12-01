package dj;

import com.alibaba.felin.core.seekbar.FelinProgressHintDelegate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends FelinProgressHintDelegate {
    public final int c(int i12) {
        return (this.f12153a.getHeight() / 2) + (((int) ((((this.f12153a.getWidth() - this.f12153a.getPaddingLeft()) - this.f12153a.getPaddingRight()) * i12) / this.f12153a.getMax())) - (this.f12155c.getMeasuredWidth() / 2)) + 15;
    }
}
