package xg;

import aj1.j;
import androidx.core.app.v;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements ug.a.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f16905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PushMessageExt f16906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f16908d;

    public f(v vVar, PushMessageExt pushMessageExt, int i10, Ref.LongRef longRef) {
        this.f16905a = vVar;
        this.f16906b = pushMessageExt;
        this.f16907c = i10;
        this.f16908d = longRef;
    }

    @Override // ug.a.e
    public final void onFailure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905375624")) {
            iSurgeon.surgeon$dispatch("1905375624", new Object[]{this});
        } else {
            g.f16909a.e(this.f16905a, this.f16906b, this.f16907c, this.f16908d.element);
        }
    }

    @Override // ug.a.e
    public final void onSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135064687")) {
            iSurgeon.surgeon$dispatch("135064687", new Object[]{this});
        } else {
            j.d("Page_Push", "FullScreenNotify_Show_Success", (Map) null);
        }
    }
}
