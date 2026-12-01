package com.alibaba.aliexpress.android.search.recommend;

import android.content.Context;
import com.alibaba.aliexpress.android.search.recommend.constant.RcmdResultState;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import java.util.List;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface d {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull CommonRcmdController commonRcmdController, @NotNull u9.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-339642594")) {
                iSurgeon.surgeon$dispatch("-339642594", new Object[]{commonRcmdController, cVar});
            }
        }
    }

    void a();

    void e();

    void f(@NotNull u9.c<ia.d> cVar);

    void g(@NotNull String str, @Nullable String str2);

    void h(boolean z10);

    void i();

    void j(@NotNull p<? super RcmdResultState, ? super List<? extends List<? extends n>>, kotlin.l> pVar);

    @Nullable
    androidx.p002lifecycle.i k(@Nullable Context context, @Nullable KRHomeFragmentV5 kRHomeFragmentV5, @Nullable lb.a aVar);

    void l();

    void m(@NotNull q<? super RcmdResultState, ? super List<? extends List<? extends n>>, ? super Boolean, kotlin.l> qVar);

    boolean n();

    void o();
}
