package androidx.window.embedding;

import android.content.ComponentName;
import androidx.window.core.ExperimentalWindowApi;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ComponentName f3690a;

    public a(@NotNull ComponentName componentName) {
        this.f3690a = componentName;
        String packageName = componentName.getPackageName();
        kotlin.jvm.internal.i.e(packageName, "componentName.packageName");
        String className = componentName.getClassName();
        kotlin.jvm.internal.i.e(className, "componentName.className");
        if (packageName.length() <= 0) {
            throw new IllegalArgumentException("Package name must not be empty");
        }
        if (className.length() <= 0) {
            throw new IllegalArgumentException("Activity class name must not be empty.");
        }
        if (w.u(packageName, "*", false) && w.C(packageName, "*", 0, false, 6) != packageName.length() - 1) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.");
        }
        if (w.u(className, "*", false) && w.C(className, "*", 0, false, 6) != className.length() - 1) {
            throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.");
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f3690a.equals(((a) obj).f3690a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3690a.hashCode() * 31;
    }

    @NotNull
    public final String toString() {
        return "ActivityFilter(componentName=" + this.f3690a + ", intentAction=null)";
    }
}
