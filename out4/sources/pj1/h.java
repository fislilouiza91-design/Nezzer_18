package pj1;

import android.view.View;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements View.OnClickListener {
    public final /* synthetic */ View.OnClickListener a;
    public final /* synthetic */ Snackbar b;

    public h(Snackbar snackbar, View.OnClickListener onClickListener) {
        this.b = snackbar;
        this.a = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.a.onClick(view);
        this.b.b(1);
    }
}
