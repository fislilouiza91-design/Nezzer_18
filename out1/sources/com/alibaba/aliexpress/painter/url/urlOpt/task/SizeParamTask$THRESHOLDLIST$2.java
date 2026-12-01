package com.alibaba.aliexpress.painter.url.urlOpt.task;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.a;
import sh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0015\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT, "kotlin.jvm.PlatformType"}, k = 3, mv = {1, 5, 1}, xi = 48)
public final class SizeParamTask$THRESHOLDLIST$2 extends Lambda implements a<int[]> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SizeParamTask$THRESHOLDLIST$2 INSTANCE = new SizeParamTask$THRESHOLDLIST$2();

    public SizeParamTask$THRESHOLDLIST$2() {
        super(0);
    }

    public final int[] invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "438870206") ? (int[]) iSurgeon.surgeon$dispatch("438870206", new Object[]{this}) : h.l;
    }
}
