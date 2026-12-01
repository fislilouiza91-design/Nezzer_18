package com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import java.util.List;
import kotlin.Metadata;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/secondthemetabs/SecondThemeTabsFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/aesearch/recommend/module/waterfall/secondthemetabs/c;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SecondThemeTabsFloorHolder extends ANCHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final SecondThemeTabBarView S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-585242723")) {
            return (SecondThemeTabBarView) iSurgeon.surgeon$dispatch("-585242723", new Object[]{this});
        }
        View view = ((RecyclerView.ViewHolder) this).itemView;
        FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
        View childAt = frameLayout != null ? frameLayout.getChildAt(0) : null;
        if (childAt instanceof SecondThemeTabBarView) {
            return (SecondThemeTabBarView) childAt;
        }
        return null;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        final c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093080055")) {
            iSurgeon.surgeon$dispatch("-2093080055", new Object[]{this, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        List<cz.a> listW0 = cVar.W0();
        if (listW0.isEmpty()) {
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
            return;
        }
        ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
        SecondThemeTabBarView secondThemeTabBarViewS = S();
        if (secondThemeTabBarViewS != null) {
            secondThemeTabBarViewS.setTabs(listW0);
        }
        SecondThemeTabBarView secondThemeTabBarViewS2 = S();
        if (secondThemeTabBarViewS2 == null) {
            return;
        }
        secondThemeTabBarViewS2.setOnTabClick(new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.SecondThemeTabsFloorHolder.onBind.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return kotlin.l.a;
            }

            public final void invoke(int i) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1132420980")) {
                    iSurgeon2.surgeon$dispatch("-1132420980", new Object[]{this, Integer.valueOf(i)});
                    return;
                }
                l<Integer, kotlin.l> lVarT0 = cVar.T0();
                if (lVarT0 != null) {
                    lVarT0.invoke(Integer.valueOf(i));
                }
            }
        });
    }
}
