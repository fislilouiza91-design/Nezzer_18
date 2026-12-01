package ca0;

import com.alibaba.global.payment.cards.BindCardVerifyHelper;
import com.alibaba.global.payment.cards.DTOBindCard;
import com.aliexpress.app.optimize.startup.tasks.InitPainterExtra;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f6587c;

    public /* synthetic */ b(int i12, Serializable serializable, Object obj) {
        this.f6585a = i12;
        this.f6586b = obj;
        this.f6587c = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6585a) {
            case 0:
                InitPainterExtra.b.e((HashMap) this.f6586b, (HashMap) this.f6587c);
                break;
            default:
                BindCardVerifyHelper.a((BindCardVerifyHelper) this.f6586b, (DTOBindCard) this.f6587c);
                break;
        }
    }
}
