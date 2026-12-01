package com.aliexpress.android.moduleaisku.ui;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c2 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22456b;

    public /* synthetic */ c2(Object obj, int i12) {
        this.f22455a = i12;
        this.f22456b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f22455a) {
            case 0:
                AISkuPanelFragment.F2((AISkuPanelFragment) this.f22456b, (String) obj);
                break;
            default:
                com.aliexpress.module.home.homev3.view.manager.i.j((com.aliexpress.module.home.homev3.view.manager.i) this.f22456b, obj);
                break;
        }
    }
}
