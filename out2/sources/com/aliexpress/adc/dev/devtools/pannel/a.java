package com.aliexpress.adc.dev.devtools.pannel;

import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import ou.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ADCDevFragment.a.b.T((ADCDevFragment.DevItem) this.b, (SwitchCompat) this.c, view);
                break;
            default:
                ou.c.r((ou.c) this.b, (f.a) this.c, view);
                break;
        }
    }
}
