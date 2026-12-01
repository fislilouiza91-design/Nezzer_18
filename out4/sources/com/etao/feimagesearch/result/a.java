package com.etao.feimagesearch.result;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public final ImageView a;
    public final View b;
    public final View c;
    public final View d;
    public final View e;

    public a(View view) {
        this.c = view;
        this.a = (ImageView) view.findViewById(2131363882);
        this.b = view.findViewById(2131366964);
        this.e = view.findViewById(2131362357);
        this.d = view.findViewById(2131363860);
    }

    public final void a(boolean z) {
        View view = this.b;
        View view2 = this.d;
        View view3 = this.e;
        if (z) {
            view3.setBackgroundResource(2131232736);
            view2.setBackgroundResource(2131232734);
            view.setVisibility(0);
        } else {
            view3.setBackgroundResource(2131232734);
            view2.setBackgroundResource(2131232735);
            view.setVisibility(8);
        }
    }
}
