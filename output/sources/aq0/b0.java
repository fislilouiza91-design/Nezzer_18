package aq0;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.placeorder.biz.ui.one_click.OneClickGalaxyPlaceOrderLifecycleImpl$beforePayment$1$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b0 implements yu1.g, zg0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5022b;

    public /* synthetic */ b0(Object obj, int i12) {
        this.f5021a = i12;
        this.f5022b = obj;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        switch (this.f5021a) {
            case 0:
                e0.a((e0) this.f5022b, (JSONObject) obj);
                break;
            default:
                com.aliexpress.module.placeorder.biz.ui.one_click.f.y((OneClickGalaxyPlaceOrderLifecycleImpl$beforePayment$1$1) this.f5022b, obj);
                break;
        }
    }

    @Override // zg0.d
    public void onConfigUpdate(String str) {
        u90.l.b((u90.l) this.f5022b, str);
    }
}
