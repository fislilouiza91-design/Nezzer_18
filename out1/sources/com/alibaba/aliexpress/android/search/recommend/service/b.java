package com.alibaba.aliexpress.android.search.recommend.service;

import androidx.p002lifecycle.Lifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import ia.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u9.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull HomeRecommendService homeRecommendService, @NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1717464609")) {
                iSurgeon.surgeon$dispatch("1717464609", new Object[]{homeRecommendService, str, str2});
            }
        }

        public static void b(@NotNull HomeRecommendService homeRecommendService, @Nullable String str, @Nullable ANCContainerView aNCContainerView, @Nullable Lifecycle lifecycle, @Nullable pt.b bVar, @Nullable AIProductDetailFragment aIProductDetailFragment) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "638566284")) {
                iSurgeon.surgeon$dispatch("638566284", new Object[]{homeRecommendService, str, aNCContainerView, lifecycle, bVar, aIProductDetailFragment, Boolean.TRUE});
            }
        }

        @Nullable
        public static ANCContainerView c(@NotNull HomeRecommendService homeRecommendService, @Nullable AEBasicActivity aEBasicActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1612927685")) {
                return (ANCContainerView) iSurgeon.surgeon$dispatch("1612927685", new Object[]{homeRecommendService, "appShoppingCartRecommend", aEBasicActivity, Boolean.TRUE});
            }
            return null;
        }

        public static void d(@NotNull HomeRecommendService homeRecommendService, int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-539477109")) {
                iSurgeon.surgeon$dispatch("-539477109", new Object[]{homeRecommendService, Integer.valueOf(i10), Integer.valueOf(i11)});
            }
        }

        public static void e(@NotNull HomeRecommendService homeRecommendService, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "681899889")) {
                iSurgeon.surgeon$dispatch("681899889", new Object[]{homeRecommendService, Boolean.valueOf(z10)});
            }
        }

        public static void f(@NotNull HomeRecommendService homeRecommendService) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1532734347")) {
                iSurgeon.surgeon$dispatch("-1532734347", new Object[]{homeRecommendService});
            }
        }
    }

    void a();

    void b(boolean z10);

    void f(@NotNull c<d> cVar);

    void onDisplayPosChanged(int i10, int i11);

    void p();

    void q(@NotNull String str, @Nullable String str2);

    void r(@Nullable String str, @Nullable ANCContainerView aNCContainerView, @Nullable Lifecycle lifecycle, @Nullable pt.b bVar, @Nullable AEBasicFragment aEBasicFragment);

    @Nullable
    ANCContainerView s(@Nullable AEBasicActivity aEBasicActivity, @Nullable String str);
}
