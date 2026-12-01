package com.aliexpress.android.moduleaidetail.ui.description;

import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescImageCreator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ANCHolder b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r(ANCHolder aNCHolder, Object obj, int i) {
        this.a = i;
        this.b = aNCHolder;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                DescriptionTitleProvider.TitleHolder.X((DescriptionTitleProvider.TitleHolder) this.b, (JSONObject) this.c, view);
                break;
            default:
                AISkuEUUSDescImageCreator.AISkuAncDescImageViewHolder.T((AISkuEUUSDescImageCreator.AISkuAncDescImageViewHolder) this.b, (View) this.c, view);
                break;
        }
    }
}
