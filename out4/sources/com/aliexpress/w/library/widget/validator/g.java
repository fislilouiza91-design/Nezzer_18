package com.aliexpress.w.library.widget.validator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nValidators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Validators.kt\ncom/aliexpress/w/library/widget/validator/Validators\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static d a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876369516")) {
            return (d) iSurgeon.surgeon$dispatch("-876369516", new Object[]{str, str2, false});
        }
        if (str2 == null || str.length() == 0) {
            return null;
        }
        return new d(str, str2);
    }
}
