package androidx.p002lifecycle;

import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/t;", "Lkotlinx/coroutines/e0;", "<init>", "()V", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class t implements e0 {
    @NotNull
    public abstract Lifecycle a();

    @Deprecated(message = "launchWhenStarted is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.STARTED.")
    @NotNull
    public final void b(@NotNull RcmdTabPageFragment.registerModules.6 r6) {
        f.a(this, (z) null, (CoroutineStart) null, new C0245LifecycleCoroutineScope$launchWhenStarted$1(this, r6, null), 3);
    }
}
