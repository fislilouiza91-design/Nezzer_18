package nf;

import android.view.View;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ResultDialog f14887a;

    public c(ResultDialog resultDialog) {
        this.f14887a = resultDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f14887a.dismiss();
    }
}
