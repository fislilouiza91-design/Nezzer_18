package com.alibaba.aliexpress.android.search.core.title;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.service.utils.x;
import dt.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import va.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/title/RcmdTitleViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RcmdTitleViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final TextView f7208a;

    /* JADX WARN: Multi-variable type inference failed */
    public RcmdTitleViewHolder(@NotNull View view) {
        super(view);
        this.f7208a = (TextView) this.itemView.findViewById(2131367798);
    }

    public final void bind(@Nullable a aVar, int i10, @Nullable List<? extends Object> list) {
        RcmdTitleBean rcmdTitleBeanN0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389466347")) {
            iSurgeon.surgeon$dispatch("-389466347", new Object[]{this, aVar, Integer.valueOf(i10), list});
            return;
        }
        super/*com.aliexpress.anc.adapter.base.AbstractANCViewHolder*/.bind(aVar, i10, list);
        if ((aVar instanceof b) && (rcmdTitleBeanN0 = ((b) aVar).N0()) != null) {
            TextView textView = this.f7208a;
            if (textView != null) {
                textView.setText(rcmdTitleBeanN0.title);
            }
            try {
                if (x.f(rcmdTitleBeanN0.textColor)) {
                    String str = rcmdTitleBeanN0.textColor;
                    i.e(str, "bean.textColor");
                    if (!t.t(str, Constants.Prefix.COLOR_PREFIX, false)) {
                        rcmdTitleBeanN0.textColor = Constants.Prefix.COLOR_PREFIX + rcmdTitleBeanN0.textColor;
                    }
                    i.c(textView);
                    textView.setTextColor(Color.parseColor(rcmdTitleBeanN0.textColor));
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
            if ("KR".equals(e.q().g())) {
                i.c(textView);
                textView.setTextSize(16.0f);
            }
        }
    }
}
