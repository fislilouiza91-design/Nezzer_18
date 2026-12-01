package com.lazada.msg.ui.util;

import android.content.Context;
import android.util.TypedValue;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ui.kt\ncom/lazada/msg/ui/util/UiKt\n*L\n1#1,81:1\n34#1,3:82\n33#1,4:85\n34#1,3:89\n33#1,4:92\n42#1:96\n34#1,3:97\n33#1,10:100\n58#1,3:110\n57#1,4:113\n66#1:117\n58#1,3:118\n57#1,10:121\n58#1,3:131\n57#1,4:134\n32#1,50:138\n*S KotlinDebug\n*F\n+ 1 Ui.kt\ncom/lazada/msg/ui/util/UiKt\n*L\n42#1:82,3\n42#1:85,4\n47#1:89,3\n47#1:92,4\n52#1:96\n52#1:97,3\n52#1:100,10\n66#1:110,3\n66#1:113,4\n71#1:117\n71#1:118,3\n71#1:121,10\n74#1:131,3\n74#1:134,4\n-1#1:138,50\n*E\n"})
public final class p0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmOverloads
    public static final int a(int i12, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274117684")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1274117684", new Object[]{Integer.valueOf(i12), context})).intValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        return (int) (TypedValue.applyDimension(1, i12, context.getResources().getDisplayMetrics()) + 0.5f);
    }
}
