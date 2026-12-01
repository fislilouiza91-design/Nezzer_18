package ld0;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ImageItem a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ h d;

    public g(h hVar, ImageItem imageItem, int i, int i2) {
        this.d = hVar;
        this.a = imageItem;
        this.b = i;
        this.c = i2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602688873")) {
            iSurgeon.surgeon$dispatch("602688873", new Object[]{this, view});
            return;
        }
        h hVar = this.d;
        Fragment fragment = hVar.f;
        if (fragment != null) {
            hVar.e = false;
            fragment.h2(this.b, this.a, this.c);
        }
    }
}
