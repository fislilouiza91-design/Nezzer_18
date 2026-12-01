package com.aliexpress.android.moduleaisku.ui;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22790b;

    public /* synthetic */ f2(Object obj, int i12) {
        this.f22789a = i12;
        this.f22790b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22789a) {
            case 0:
                AISkuPanelFragment.V2((AISkuPanelFragment) this.f22790b);
                break;
            default:
                String str = (String) this.f22790b;
                wf.b.f72010b.b("push_safe_switch", String.valueOf(str));
                wf.b.f72011c.b("push_safe_switch", String.valueOf(str));
                break;
        }
    }
}
