package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class h1 extends n {

    @NotNull
    public final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(@NotNull String str, @NotNull String str2) {
        super(str);
        kotlin.jvm.internal.i.f(str2, ErrorResponseData.JSON_ERROR_MESSAGE);
        this.b = str2;
    }

    @Override // com.braintreepayments.api.n
    @Nullable
    public final String a() {
        return null;
    }

    @Override // com.braintreepayments.api.n
    @Nullable
    public final String b() {
        return null;
    }
}
