package com.alibaba.global.payment.ui.utils;

import android.text.SpannableStringBuilder;
import androidx.annotation.Px;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSpannableStringBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpannableStringBuilder.kt\ncom/alibaba/global/payment/ui/utils/SpannableStringBuilderKt\n+ 2 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,147:1\n74#2,4:148\n57#2,4:152\n*S KotlinDebug\n*F\n+ 1 SpannableStringBuilder.kt\ncom/alibaba/global/payment/ui/utils/SpannableStringBuilderKt\n*L\n40#1:148,4\n50#1:152,4\n*E\n"})
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final void a(@NotNull SpannableStringBuilder spannableStringBuilder, @NotNull String str, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191226260")) {
            return;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        for (Object obj : objArrCopyOf) {
            spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), 17);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public static final void b(@NotNull SpannableStringBuilder spannableStringBuilder, @Px int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "423233829")) {
            return;
        }
        ok.a aVar = new ok.a();
        aVar.f64389a = i12;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1159160985")) {
            return;
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append("S");
        spannableStringBuilder.setSpan(aVar, length, spannableStringBuilder.length(), 17);
    }
}
