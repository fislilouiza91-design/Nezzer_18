package com.alibaba.aliexpress.android.search.activate.nav.activate;

import android.view.View;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ANCHolder f8765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8766c;

    public /* synthetic */ c(ANCHolder aNCHolder, Object obj, int i12) {
        this.f8764a = i12;
        this.f8765b = aNCHolder;
        this.f8766c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f8764a) {
            case 0:
                ActivateNativeViewHolder.V((ActivateNativeViewHolder) this.f8765b, (i) this.f8766c, view);
                break;
            default:
                DescriptionTitleProvider.TitleHolder.b0((DescriptionTitleProvider.TitleHolder) this.f8765b, (String) this.f8766c, view);
                break;
        }
    }
}
