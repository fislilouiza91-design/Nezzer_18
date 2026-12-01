package com.alibaba.aliexpress.android.search.core.refine;

import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/refine/b;", "Landroidx/lifecycle/v0;", "<init>", "()V", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f7169a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final b a(@Nullable FragmentActivity fragmentActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2126278381")) {
                return (b) iSurgeon.surgeon$dispatch("-2126278381", new Object[]{this, fragmentActivity});
            }
            try {
                return (b) new z0(fragmentActivity).a(b.class);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    @Nullable
    public final y9.e N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145601445")) {
            return (y9.e) iSurgeon.surgeon$dispatch("1145601445", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final l<rb.d, kotlin.l> getFormat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781917171")) {
            return (l) iSurgeon.surgeon$dispatch("781917171", new Object[]{this});
        }
        return null;
    }
}
