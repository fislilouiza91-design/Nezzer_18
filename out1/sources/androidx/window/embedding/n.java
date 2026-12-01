package androidx.window.embedding;

import android.content.ComponentName;
import androidx.window.core.ExperimentalWindowApi;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class n {
    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x008b A[RETURN] */
    public static boolean a(@Nullable ComponentName componentName, @NotNull ComponentName componentName2) {
        boolean z10;
        boolean z11;
        kotlin.jvm.internal.i.f(componentName2, "ruleComponent");
        if (componentName == null) {
            if (kotlin.jvm.internal.i.a(componentName2.getPackageName(), "*") && kotlin.jvm.internal.i.a(componentName2.getClassName(), "*")) {
                return true;
            }
            return false;
        }
        String string = componentName.toString();
        kotlin.jvm.internal.i.e(string, "activityComponent.toString()");
        if (w.u(string, "*", false)) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.");
        }
        if (kotlin.jvm.internal.i.a(componentName.getPackageName(), componentName2.getPackageName())) {
            z10 = true;
        } else {
            String packageName = componentName.getPackageName();
            kotlin.jvm.internal.i.e(packageName, "activityComponent.packageName");
            String packageName2 = componentName2.getPackageName();
            kotlin.jvm.internal.i.e(packageName2, "ruleComponent.packageName");
            if (b(packageName, packageName2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (kotlin.jvm.internal.i.a(componentName.getClassName(), componentName2.getClassName())) {
            z11 = true;
        } else {
            String className = componentName.getClassName();
            kotlin.jvm.internal.i.e(className, "activityComponent.className");
            String className2 = componentName2.getClassName();
            kotlin.jvm.internal.i.e(className2, "ruleComponent.className");
            if (b(className, className2)) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        if (z10 && z11) {
            return true;
        }
        return false;
    }

    public static boolean b(String str, String str2) {
        if (!w.u(str2, "*", false)) {
            return false;
        }
        if (str2.equals("*")) {
            return true;
        }
        if (w.C(str2, "*", 0, false, 6) != w.F(str2, "*", 0, 6) || !t.l(str2, "*", false)) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end");
        }
        String strSubstring = str2.substring(0, str2.length() - 1);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return t.t(str, strSubstring, false);
    }
}
