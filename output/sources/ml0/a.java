package ml0;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import ol0.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference<TextView> f61977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f61978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f61979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61980d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(WeakReference<TextView> weakReference, long j12, String str, String str2, long j13) {
        super(j13, 1000L);
        this.f61977a = weakReference;
        this.f61978b = j12;
        this.f61979c = str;
        this.f61980d = str2;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597909758")) {
            iSurgeon.surgeon$dispatch("-597909758", new Object[]{this});
            return;
        }
        TextView textView = this.f61977a.get();
        if (textView == null) {
            return;
        }
        textView.setText(o.f64910a.d(this.f61978b, this.f61979c, this.f61980d, textView));
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788768780")) {
            iSurgeon.surgeon$dispatch("788768780", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        TextView textView = this.f61977a.get();
        if (textView == null) {
            return;
        }
        textView.setText(o.f64910a.d(this.f61978b, this.f61979c, this.f61980d, textView));
    }
}
