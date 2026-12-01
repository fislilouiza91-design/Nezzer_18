package ct0;

import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class d implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b61.b f50458c;

    public /* synthetic */ d(Object obj, b61.b bVar, int i12) {
        this.f50456a = i12;
        this.f50457b = obj;
        this.f50458c = bVar;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f50456a) {
            case 0:
                e.d((e) this.f50457b, (c) this.f50458c, businessResult);
                break;
            default:
                vl0.a.T2((vl0.a) this.f50457b, (c) this.f50458c, businessResult);
                break;
        }
    }
}
