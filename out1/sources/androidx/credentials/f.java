package androidx.credentials;

import android.os.Bundle;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nCreatePasswordRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreatePasswordRequest.kt\nandroidx/credentials/CreatePasswordRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
public final class f extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f2080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f2081f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public f(@NotNull String str, @NotNull String str2) {
        super("android.credentials.TYPE_PASSWORD_CREDENTIAL", e.a("androidx.credentials.BUNDLE_KEY_ID", str, "androidx.credentials.BUNDLE_KEY_PASSWORD", str2), new Bundle(), new b.a(str, null));
        kotlin.jvm.internal.i.f(str, "id");
        kotlin.jvm.internal.i.f(str2, VerifyEntryActivity.SCENE_PWD);
        this.f2080e = str;
        this.f2081f = str2;
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("password should not be empty");
        }
    }
}
