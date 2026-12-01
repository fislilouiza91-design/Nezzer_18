package com.alibaba.aliexpress.painter.url.urlOpt.task;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import sh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0015\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT}, k = 3, mv = {1, 5, 1}, xi = 48)
public final class SizeParamTask$LEVEL_MODEL_CDN$2 extends Lambda implements a<int[]> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SizeParamTask$LEVEL_MODEL_CDN$2 INSTANCE = new SizeParamTask$LEVEL_MODEL_CDN$2();

    public SizeParamTask$LEVEL_MODEL_CDN$2() {
        super(0);
    }

    @NotNull
    public final int[] invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "536061713")) {
            return (int[]) iSurgeon.surgeon$dispatch("536061713", new Object[]{this});
        }
        int[] iArr = h.k;
        i.e(iArr, "cdnLevel");
        if (iArr.length == 0) {
            return new int[]{220, 480, 720, 960};
        }
        int[] iArr2 = h.k;
        i.e(iArr2, "cdnLevel");
        return iArr2;
    }
}
