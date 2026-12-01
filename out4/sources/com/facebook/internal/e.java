package com.facebook.internal;

import com.facebook.AuthenticationTokenClaims;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface e {
    @NotNull
    String getAction();

    int getMinVersion();

    @JvmName(name = AuthenticationTokenClaims.JSON_KEY_NAME)
    @NotNull
    String name();
}
