package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ComponentName f3710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ComponentName f3711b;

    public q(@NotNull ComponentName componentName, @NotNull ComponentName componentName2) {
        this.f3710a = componentName;
        this.f3711b = componentName2;
        String packageName = componentName.getPackageName();
        kotlin.jvm.internal.i.e(packageName, "primaryActivityName.packageName");
        String className = componentName.getClassName();
        kotlin.jvm.internal.i.e(className, "primaryActivityName.className");
        String packageName2 = componentName2.getPackageName();
        kotlin.jvm.internal.i.e(packageName2, "secondaryActivityName.packageName");
        String className2 = componentName2.getClassName();
        kotlin.jvm.internal.i.e(className2, "secondaryActivityName.className");
        if (packageName.length() == 0 || packageName2.length() == 0) {
            throw new IllegalArgumentException("Package name must not be empty");
        }
        if (className.length() == 0 || className2.length() == 0) {
            throw new IllegalArgumentException("Activity class name must not be empty.");
        }
        if (w.u(packageName, "*", false) && w.C(packageName, "*", 0, false, 6) != packageName.length() - 1) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.");
        }
        if (w.u(className, "*", false) && w.C(className, "*", 0, false, 6) != className.length() - 1) {
            throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.");
        }
        if (w.u(packageName2, "*", false) && w.C(packageName2, "*", 0, false, 6) != packageName2.length() - 1) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.");
        }
        if (w.u(className2, "*", false) && w.C(className2, "*", 0, false, 6) != className2.length() - 1) {
            throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.");
        }
    }

    public final boolean a(@NotNull Activity activity, @NotNull Intent intent) {
        return n.a(activity.getComponentName(), this.f3710a) && n.a(intent.getComponent(), this.f3711b);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f3710a.equals(qVar.f3710a) && this.f3711b.equals(qVar.f3711b);
    }

    public final int hashCode() {
        return (this.f3711b.hashCode() + (this.f3710a.hashCode() * 31)) * 31;
    }

    @NotNull
    public final String toString() {
        return "SplitPairFilter{primaryActivityName=" + this.f3710a + ", secondaryActivityName=" + this.f3711b + ", secondaryActivityAction=null}";
    }
}
