package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.loadmore.RcmdLoadMoreImpl;
import com.aliexpress.android.aesearch.recommend.module.waterfall.types.LoadMoreState;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/l;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeDataChanged$1", f = "RcmdTabPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$observeDataChanged$1 extends SuspendLambda implements p<l, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$observeDataChanged$1(RcmdTabPageFragment rcmdTabPageFragment, kotlin.coroutines.e<? super RcmdTabPageFragment$observeDataChanged$1> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1563865955") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1563865955", new Object[]{this, obj, eVar}) : new RcmdTabPageFragment$observeDataChanged$1(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RcmdLoadMoreImpl rcmdLoadMoreImpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429631977")) {
            return iSurgeon.surgeon$dispatch("429631977", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        boolean z = this.this$0.b3().g1() != null;
        LoadMoreState loadMoreState = (LoadMoreState) this.this$0.b3().v1().getValue();
        RcmdTabPageFragment rcmdTabPageFragment = this.this$0;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("RcmdTabPage"));
            sb.append(": ");
            StringBuilder sb2 = new StringBuilder("observeDataChanged: loadMoreState=");
            sb2.append(loadMoreState);
            sb2.append(", compliance=");
            sb2.append(z);
            sb2.append(", position=");
            sb2.append(rcmdTabPageFragment.Z2());
            sb2.append(", floorsSize=");
            Iterator<T> it = rcmdTabPageFragment.b3().A1().iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((List) it.next()).size();
            }
            sb2.append(size);
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
        }
        if (loadMoreState == LoadMoreState.ERROR || loadMoreState == LoadMoreState.NO_MORE) {
            RcmdTabPageFragment rcmdTabPageFragment2 = this.this$0;
            if (ky.b.a.b()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(ky.b.a("RcmdTabPage"));
                sb3.append(": ");
                sb3.append("observeDataChanged: SKIP setHasMore(false), state=" + loadMoreState + " managed by applyLoadMoreState, position=" + rcmdTabPageFragment2.Z2());
                System.out.println((Object) sb3.toString());
            }
        } else {
            RcmdTabPageFragment.S2(this.this$0, false);
            if (!z && (rcmdLoadMoreImpl = this.this$0.b) != null) {
                rcmdLoadMoreImpl.b(com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_LOADING, null);
            }
            RcmdTabPageFragment rcmdTabPageFragment3 = this.this$0;
            if (ky.b.a.b()) {
                StringBuilder sb4 = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "observeDataChanged: setHasMore(false) done, position=", sb4);
                sbA.append(rcmdTabPageFragment3.Z2());
                sb4.append(sbA.toString());
                System.out.println((Object) sb4.toString());
            }
            if (z) {
                RcmdTabPageFragment.P2(this.this$0);
                Integer numG1 = this.this$0.b3().g1();
                if (numG1 != null) {
                    RcmdTabPageFragment rcmdTabPageFragment4 = this.this$0;
                    int iIntValue = numG1.intValue();
                    ANCContainerView aNCContainerView = rcmdTabPageFragment4.a;
                    if (aNCContainerView != null) {
                        aNCContainerView.setPreloadNumber(iIntValue);
                    }
                }
            } else {
                RcmdTabPageFragment.Q2(this.this$0);
            }
        }
        RcmdTabPageFragment.W2(this.this$0);
        RcmdTabPageFragment.U2(this.this$0);
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull l lVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-449064142") ? iSurgeon.surgeon$dispatch("-449064142", new Object[]{this, lVar, eVar}) : create(lVar, eVar).invokeSuspend(l.a);
    }
}
