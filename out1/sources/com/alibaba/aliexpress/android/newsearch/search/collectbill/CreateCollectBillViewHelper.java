package com.alibaba.aliexpress.android.newsearch.search.collectbill;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/alibaba/aliexpress/android/newsearch/search/collectbill/CreateCollectBillViewHelper;", CodeInputView.EMPTY_TEXT, "()V", "createView", "Landroid/widget/FrameLayout;", "activity", "Landroid/app/Activity;", "needTop", CodeInputView.EMPTY_TEXT, "module-search-recommend_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CreateCollectBillViewHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout createView(@NotNull Activity activity, boolean needTop) {
        CollectViewCreator collectCreator;
        View collectBillView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245767309")) {
            return (FrameLayout) iSurgeon.surgeon$dispatch("-245767309", new Object[]{this, activity, Boolean.valueOf(needTop)});
        }
        i.f(activity, "activity");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setBackgroundColor(-1);
        if ((activity instanceof ICollectBillViewCreator) && (collectCreator = ((ICollectBillViewCreator) activity).getCollectCreator()) != null && (collectBillView = collectCreator.getCollectBillView()) != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            int iA = a.a(activity, 12.0f);
            int iA2 = a.a(activity, 16.0f);
            if (needTop) {
                collectCreator.exposureView();
                collectBillView.setPadding(iA, iA, iA, iA2);
            } else {
                collectBillView.setPadding(iA, 0, iA, iA2);
            }
            frameLayout.addView(collectBillView, layoutParams2);
        }
        return frameLayout;
    }
}
