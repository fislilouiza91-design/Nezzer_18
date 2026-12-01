package iu;

import com.aliexpress.android.home.base.addresscheck.AddressCheckLogic;
import com.aliexpress.service.task.task.BusinessResult;
import kv1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements b61.b {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.a) {
            case 0:
                c.a.a((p) this.b, (va0.a) this.c, (kv1.l) this.d, businessResult);
                break;
            default:
                AddressCheckLogic.e((AddressCheckLogic) this.b, (String) this.c, (String) this.d, businessResult);
                break;
        }
    }
}
