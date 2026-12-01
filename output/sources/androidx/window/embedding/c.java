package androidx.window.embedding;

import android.app.Activity;
import androidx.window.core.ExperimentalWindowApi;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<Activity> f4219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4220b;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends Activity> list, boolean z12) {
        this.f4219a = list;
        this.f4220b = z12;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return (kotlin.jvm.internal.i.a(this.f4219a, cVar.f4219a) || this.f4220b == cVar.f4220b) ? false : true;
    }

    public final int hashCode() {
        return this.f4219a.hashCode() + ((this.f4220b ? 1 : 0) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ActivityStack{");
        sb2.append("activities=" + this.f4219a);
        sb2.append("isEmpty=" + this.f4220b + '}');
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
