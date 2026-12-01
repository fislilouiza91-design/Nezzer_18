package ni0;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class f implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f63074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.aliexpress.module.addon.anc.biz.components.recommend.grid.data.a f63075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AHETemplateItem f63076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.aliexpress.module.addon.anc.biz.components.recommend.grid.data.a.InterfaceC0239a f63077d;

    public /* synthetic */ f(boolean z12, com.aliexpress.module.addon.anc.biz.components.recommend.grid.data.a aVar, AHETemplateItem aHETemplateItem, com.aliexpress.module.addon.anc.biz.components.recommend.grid.data.a.InterfaceC0239a interfaceC0239a) {
        this.f63074a = z12;
        this.f63075b = aVar;
        this.f63076c = aHETemplateItem;
        this.f63077d = interfaceC0239a;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        com.aliexpress.module.addon.anc.biz.components.recommend.grid.data.a.a(this.f63074a, this.f63075b, this.f63076c, this.f63077d, businessResult);
    }
}
