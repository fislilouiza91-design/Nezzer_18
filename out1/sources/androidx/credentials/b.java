package androidx.credentials;

import android.os.Bundle;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f2069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Bundle f2070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Bundle f2071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final a f2072d;

    @SourceDebugExtension({"SMAP\nCreateCredentialRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateCredentialRequest.kt\nandroidx/credentials/CreateCredentialRequest$DisplayInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n1#2:262\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f2073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f2074b;

        public a(@NotNull String str, @Nullable String str2) {
            kotlin.jvm.internal.i.f(str, "userId");
            this.f2073a = str;
            this.f2074b = str2;
            if (str.length() <= 0) {
                throw new IllegalArgumentException("userId should not be empty");
            }
        }
    }

    public b(@NotNull String str, @NotNull Bundle bundle, @NotNull Bundle bundle2, @NotNull a aVar) {
        this.f2069a = str;
        this.f2070b = bundle;
        this.f2071c = bundle2;
        this.f2072d = aVar;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
