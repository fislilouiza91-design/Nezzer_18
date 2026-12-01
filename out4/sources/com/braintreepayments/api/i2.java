package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class i2 extends n {

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    public i2(@NotNull String str) throws InvalidArgumentException {
        String str2;
        super(str);
        this.c = str;
        List listM = kotlin.text.w.M(str, new String[]{"_"}, 3, 2);
        String str3 = (String) listM.get(0);
        String str4 = (String) listM.get(2);
        StringBuilder sb = new StringBuilder();
        int iHashCode = str3.hashCode();
        if (iHashCode == -224813765) {
            if (str3.equals("development")) {
                str2 = "http://10.0.2.2:3000/";
                this.b = android.taobao.windvane.jsbridge.api.d.b(android.taobao.windvane.jsbridge.a.a(sb, str2, "merchants/", str4, "/client_api/"), "v1/configuration");
                return;
            }
            throw new InvalidArgumentException("Tokenization Key contained invalid environment");
        }
        if (iHashCode == 1753018553) {
            if (str3.equals("production")) {
                str2 = "https://api.braintreegateway.com/";
                this.b = android.taobao.windvane.jsbridge.api.d.b(android.taobao.windvane.jsbridge.a.a(sb, str2, "merchants/", str4, "/client_api/"), "v1/configuration");
                return;
            }
            throw new InvalidArgumentException("Tokenization Key contained invalid environment");
        }
        if (iHashCode == 1865400007 && str3.equals("sandbox")) {
            str2 = "https://api.sandbox.braintreegateway.com/";
            this.b = android.taobao.windvane.jsbridge.api.d.b(android.taobao.windvane.jsbridge.a.a(sb, str2, "merchants/", str4, "/client_api/"), "v1/configuration");
            return;
        }
        throw new InvalidArgumentException("Tokenization Key contained invalid environment");
    }

    @Override // com.braintreepayments.api.n
    @NotNull
    public final String a() {
        return this.c;
    }

    @Override // com.braintreepayments.api.n
    @NotNull
    public final String b() {
        return this.b;
    }
}
