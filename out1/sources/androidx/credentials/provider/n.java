package androidx.credentials.provider;

import android.app.PendingIntent;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Action.kt\nandroidx/credentials/provider/Action\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CharSequence f2186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final PendingIntent f2187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final CharSequence f2188c;

    public n(@NotNull CharSequence charSequence, @NotNull PendingIntent pendingIntent, @Nullable CharSequence charSequence2) {
        kotlin.jvm.internal.i.f(charSequence, "title");
        this.f2186a = charSequence;
        this.f2187b = pendingIntent;
        this.f2188c = charSequence2;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("title must not be empty");
        }
    }
}
