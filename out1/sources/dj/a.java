package dj;

import com.alibaba.felin.core.seekbar.FelinProgressHintDelegate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends FelinProgressHintDelegate {
    public final int c(int i10) {
        return (this.f10044a.getHeight() / 2) + (((int) ((((this.f10044a.getWidth() - this.f10044a.getPaddingLeft()) - this.f10044a.getPaddingRight()) * i10) / this.f10044a.getMax())) - (this.f10046c.getMeasuredWidth() / 2)) + 15;
    }
}
