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
    public final CharSequence f2714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final PendingIntent f2715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final CharSequence f2716c;

    public n(@NotNull CharSequence title, @NotNull PendingIntent pendingIntent, @Nullable CharSequence charSequence) {
        kotlin.jvm.internal.i.f(title, "title");
        this.f2714a = title;
        this.f2715b = pendingIntent;
        this.f2716c = charSequence;
        if (title.length() <= 0) {
            throw new IllegalArgumentException("title must not be empty");
        }
    }
}
