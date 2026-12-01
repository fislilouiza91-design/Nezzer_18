package hk;

import androidx.annotation.NonNull;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class n extends o implements com.alibaba.global.payment.sdk.viewmodel.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0250e0<com.alibaba.arch.lifecycle.b<a>> f13818e;

    public n(@NotNull IDMComponent iDMComponent, @NotNull String str) {
        super(iDMComponent, str);
        this.f13818e = new C0250e0<>();
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190598204")) {
            iSurgeon.surgeon$dispatch("-1190598204", new Object[]{this});
        } else {
            this.f13818e.m(new com.alibaba.arch.lifecycle.b<>(this));
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    @NonNull
    public final LiveData<com.alibaba.arch.lifecycle.b<a>> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1663319525") ? (LiveData) iSurgeon.surgeon$dispatch("-1663319525", new Object[]{this}) : this.f13818e;
    }
}
