package es;

import android.view.View;
import as.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements View.OnScrollChangeListener {
    public final /* synthetic */ l a;

    public /* synthetic */ e(l lVar) {
        this.a = lVar;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        this.a.onScrollChange(view, i, i2, i3, i4);
    }
}
