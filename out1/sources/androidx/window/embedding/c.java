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
    public final List<Activity> f3691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3692b;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends Activity> list, boolean z10) {
        this.f3691a = list;
        this.f3692b = z10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return (kotlin.jvm.internal.i.a(this.f3691a, cVar.f3691a) || this.f3692b == cVar.f3692b) ? false : true;
    }

    public final int hashCode() {
        return this.f3691a.hashCode() + ((this.f3692b ? 1 : 0) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ActivityStack{");
        sb2.append("activities=" + this.f3691a);
        sb2.append("isEmpty=" + this.f3692b + '}');
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
