package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.module.cart.anc.biz.components.empty.UniEmptyVH;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AISkuSKUPropertyValuesView.a((AISkuSKUPropertyValuesView) this.b, (GalaxySKUProperty) this.c, view);
                break;
            case 1:
                UniEmptyVH.VH.X((JSONObject) this.b, (UniEmptyVH.VH) this.c, view);
                break;
            default:
                BaseSkuProvider.s((Ref.LongRef) this.b, (Lambda) this.c, view);
                break;
        }
    }

    public /* synthetic */ d(Ref.LongRef longRef, kv1.a aVar) {
        this.a = 2;
        this.b = longRef;
        this.c = (Lambda) aVar;
    }
}
