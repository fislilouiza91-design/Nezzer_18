package com.braintreepayments.api;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import kotlin.jvm.JvmStatic;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f41169a;

    public static final class a {
        @JvmStatic
        @NotNull
        public static n a(@Nullable String str) {
            int length = str.length() - 1;
            int i12 = 0;
            boolean z12 = false;
            while (i12 <= length) {
                boolean z13 = kotlin.jvm.internal.i.h(str.charAt(!z12 ? i12 : length), 32) <= 0;
                if (z12) {
                    if (!z13) {
                        break;
                    }
                    length--;
                } else if (z13) {
                    i12++;
                } else {
                    z12 = true;
                }
            }
            String strC = ah1.e.c(length, 1, i12, str);
            if (strC == null || TextUtils.isEmpty(str)) {
                String strC2 = android.taobao.windvane.embed.a.c("Authorization provided is invalid: ", strC);
                if (strC == null) {
                    strC = "null";
                }
                return new h1(strC, strC2);
            }
            try {
                if (new Regex("^[a-zA-Z0-9]+_[a-zA-Z0-9]+_[a-zA-Z0-9_]+$").matches(strC)) {
                    return new i2(strC);
                }
                if (new Regex("([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)").matches(strC)) {
                    return new n0(strC);
                }
                return new h1(strC, "Authorization provided is invalid: " + strC);
            } catch (InvalidArgumentException e12) {
                String message = e12.getMessage();
                kotlin.jvm.internal.i.c(message);
                return new h1(strC, message);
            }
        }
    }

    public n(@NotNull String str) {
        this.f41169a = str;
    }

    @Nullable
    public abstract String a();

    @Nullable
    public abstract String b();

    @NotNull
    public final String toString() {
        return this.f41169a;
    }
}
