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

    @NotNull
    public final String a;

    public static final class a {
        @JvmStatic
        @NotNull
        public static n a(@Nullable String str) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = kotlin.jvm.internal.i.h(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            String strC = ah1.e.c(length, 1, i, str);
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
            } catch (InvalidArgumentException e) {
                String message = e.getMessage();
                kotlin.jvm.internal.i.c(message);
                return new h1(strC, message);
            }
        }
    }

    public n(@NotNull String str) {
        this.a = str;
    }

    @Nullable
    public abstract String a();

    @Nullable
    public abstract String b();

    @NotNull
    public final String toString() {
        return this.a;
    }
}
