package com.aliexpress.w.library.widget.validator;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nValidators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Validators.kt\ncom/aliexpress/w/library/widget/validator/GroupValidator\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n13579#2:131\n13580#2:133\n1#3:132\n*S KotlinDebug\n*F\n+ 1 Validators.kt\ncom/aliexpress/w/library/widget/validator/GroupValidator\n*L\n75#1:131\n75#1:133\n*E\n"})
public final class c implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f[] f41049a;

    public c(@NotNull f[] validators) {
        i.f(validators, "validators");
        this.f41049a = validators;
    }

    @Override // com.aliexpress.w.library.widget.validator.f
    @Nullable
    public final CharSequence a(@NotNull Context context, @Nullable String str) {
        CharSequence charSequenceA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578590236")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("578590236", new Object[]{this, context, str});
        }
        for (f fVar : this.f41049a) {
            if (fVar != null && (charSequenceA = fVar.a(context, str)) != null) {
                return charSequenceA;
            }
        }
        return null;
    }
}
