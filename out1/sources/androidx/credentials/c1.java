package androidx.credentials;

import android.os.Bundle;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPasswordCredential.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordCredential.kt\nandroidx/credentials/PasswordCredential\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class c1 extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f2077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f2078d;

    public c1(Bundle bundle, String str, String str2) {
        super("android.credentials.TYPE_PASSWORD_CREDENTIAL", bundle);
        this.f2077c = str;
        this.f2078d = str2;
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("password should not be empty");
        }
    }
}
