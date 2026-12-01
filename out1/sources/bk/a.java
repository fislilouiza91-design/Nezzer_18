package bk;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.result.AEPaymentResultFragment2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEPaymentResultFragment2 f4550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f4551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4552c;

    public a(AEPaymentResultFragment2 aEPaymentResultFragment2, String[] strArr, int i10) {
        this.f4550a = aEPaymentResultFragment2;
        this.f4551b = strArr;
        this.f4552c = i10;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334969650")) {
            iSurgeon.surgeon$dispatch("334969650", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
        } else {
            b.b(this.f4550a, this.f4551b, this.f4552c);
        }
    }
}
