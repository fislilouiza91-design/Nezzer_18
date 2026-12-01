package f6;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements TextUtils.EllipsizeCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f13291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CharSequence f13292b;

    public e(int[] iArr, CharSequence charSequence) {
        this.f13291a = iArr;
        this.f13292b = charSequence;
    }

    @Override // android.text.TextUtils.EllipsizeCallback
    public final void ellipsized(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864126065")) {
            iSurgeon.surgeon$dispatch("864126065", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int[] iArr = this.f13291a;
        if (i10 == i11 && i10 == 0) {
            iArr[0] = this.f13292b.length();
        } else {
            iArr[0] = i10;
        }
    }
}
