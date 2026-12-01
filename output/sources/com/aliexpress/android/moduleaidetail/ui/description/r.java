package com.aliexpress.android.moduleaidetail.ui.description;

import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescImageCreator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ANCHolder f21356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21357c;

    public /* synthetic */ r(ANCHolder aNCHolder, Object obj, int i12) {
        this.f21355a = i12;
        this.f21356b = aNCHolder;
        this.f21357c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f21355a) {
            case 0:
                DescriptionTitleProvider.TitleHolder.X((DescriptionTitleProvider.TitleHolder) this.f21356b, (JSONObject) this.f21357c, view);
                break;
            default:
                AISkuEUUSDescImageCreator.AISkuAncDescImageViewHolder.T((AISkuEUUSDescImageCreator.AISkuAncDescImageViewHolder) this.f21356b, (View) this.f21357c, view);
                break;
        }
    }
}
