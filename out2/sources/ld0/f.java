package ld0;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ImageItem a;
    public final /* synthetic */ int b;
    public final /* synthetic */ h c;

    public f(h hVar, ImageItem imageItem, int i) {
        this.c = hVar;
        this.a = imageItem;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682174582")) {
            iSurgeon.surgeon$dispatch("-1682174582", new Object[]{this, view});
            return;
        }
        h hVar = this.c;
        Fragment fragment = hVar.f;
        if (fragment != null) {
            hVar.e = false;
            fragment.A(this.a, this.b);
        }
    }
}
