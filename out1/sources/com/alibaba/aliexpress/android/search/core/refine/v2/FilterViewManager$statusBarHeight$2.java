package com.alibaba.aliexpress.android.search.core.refine.v2;

import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT, "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class FilterViewManager$statusBarHeight$2 extends Lambda implements kv1.a<Integer> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterViewManager$statusBarHeight$2(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Integer m133invoke() {
        int dimensionPixelSize = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660593113")) {
            return (Integer) iSurgeon.surgeon$dispatch("-1660593113", new Object[]{this});
        }
        FragmentActivity fragmentActivityC = this.this$0.c();
        Resources resources = fragmentActivityC != null ? fragmentActivityC.getResources() : null;
        int identifier = resources != null ? resources.getIdentifier("status_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android") : 0;
        if (identifier > 0 && resources != null) {
            dimensionPixelSize = resources.getDimensionPixelSize(identifier);
        }
        return Integer.valueOf(dimensionPixelSize);
    }
}
