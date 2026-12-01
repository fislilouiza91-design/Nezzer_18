package com.lazada.msg.ui.util;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import androidx.annotation.Dimension;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 String.kt\ncom/lazada/msg/ui/util/StringKt\n+ 2 Ui.kt\ncom/lazada/msg/ui/util/UiKt\n*L\n1#1,36:1\n71#2:37\n66#2:38\n58#2,3:39\n57#2,10:42\n*S KotlinDebug\n*F\n+ 1 String.kt\ncom/lazada/msg/ui/util/StringKt\n*L\n24#1:37\n24#1:38\n24#1:39,3\n24#1:42,10\n*E\n"})
public final class l0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CharSequence a(@NotNull CharSequence charSequence, @NotNull Drawable drawable, @Dimension int i, @Dimension int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238517358")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-238517358", new Object[]{charSequence, drawable, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(drawable, "drawable");
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(charSequence);
        spannableStringBuilderValueOf.insert(0, (CharSequence) "[S]");
        vp1.b bVar = new vp1.b(drawable, i);
        bVar.a(i2);
        spannableStringBuilderValueOf.setSpan(bVar, 0, 3, 33);
        return spannableStringBuilderValueOf;
    }
}
