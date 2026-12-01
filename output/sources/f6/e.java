package f6;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements TextUtils.EllipsizeCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f52680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CharSequence f52681b;

    public e(int[] iArr, CharSequence charSequence) {
        this.f52680a = iArr;
        this.f52681b = charSequence;
    }

    @Override // android.text.TextUtils.EllipsizeCallback
    public final void ellipsized(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864126065")) {
            iSurgeon.surgeon$dispatch("864126065", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int[] iArr = this.f52680a;
        if (i12 == i13 && i12 == 0) {
            iArr[0] = this.f52681b.length();
        } else {
            iArr[0] = i12;
        }
    }
}
