package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.view.View;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f22756c;

    public /* synthetic */ e(int i12, Serializable serializable, Object obj) {
        this.f22754a = i12;
        this.f22755b = obj;
        this.f22756c = serializable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22754a) {
            case 0:
                AISkuSKUPropertyValuesView.d((AISkuSKUPropertyValuesView) this.f22755b, (GalaxySKUProperty) this.f22756c, view);
                break;
            default:
                xk0.a.G2((xk0.a) this.f22755b, (String) this.f22756c, view);
                break;
        }
    }
}
