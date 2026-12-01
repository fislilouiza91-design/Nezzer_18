package com.etao.feimagesearch.result;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f41961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f41962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f41963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f41964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f41965e;

    public a(View view) {
        this.f41963c = view;
        this.f41961a = (ImageView) view.findViewById(2131363882);
        this.f41962b = view.findViewById(2131366964);
        this.f41965e = view.findViewById(2131362357);
        this.f41964d = view.findViewById(2131363860);
    }

    public final void a(boolean z12) {
        View view = this.f41962b;
        View view2 = this.f41964d;
        View view3 = this.f41965e;
        if (z12) {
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
