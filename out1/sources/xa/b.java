package xa;

import com.alibaba.aliexpress.android.search.image.similar.ImageSearchHeaderView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.service.UniversalSafetyFilterCallback;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements UniversalSafetyFilterCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageSearchHeaderView.AnonymousClass2 f16883a;

    public b(ImageSearchHeaderView.AnonymousClass2 anonymousClass2) {
        this.f16883a = anonymousClass2;
    }

    public final void onError(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815587155")) {
            iSurgeon.surgeon$dispatch("-815587155", new Object[]{this, str, str2});
        }
    }

    public final void onFinish(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572485054")) {
            iSurgeon.surgeon$dispatch("572485054", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            try {
                this.f16883a.invoke();
            } catch (Exception unused) {
            }
        }
    }
}
