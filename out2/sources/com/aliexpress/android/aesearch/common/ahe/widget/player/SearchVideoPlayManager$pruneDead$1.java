package com.aliexpress.android.aesearch.common.ahe.widget.player;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.widget.AEUGCPlayerLayoutViewV2;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "it", "Ljava/lang/ref/WeakReference;", "Lcom/aliexpress/android/aesearch/common/ahe/widget/AEUGCPlayerLayoutViewV2;", "invoke", "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class SearchVideoPlayManager$pruneDead$1 extends Lambda implements l<WeakReference<AEUGCPlayerLayoutViewV2>, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SearchVideoPlayManager$pruneDead$1 INSTANCE = new SearchVideoPlayManager$pruneDead$1();

    public SearchVideoPlayManager$pruneDead$1() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(@NotNull WeakReference<AEUGCPlayerLayoutViewV2> weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127951022")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1127951022", new Object[]{this, weakReference});
        }
        i.f(weakReference, "it");
        return Boolean.valueOf(weakReference.get() == null);
    }
}
