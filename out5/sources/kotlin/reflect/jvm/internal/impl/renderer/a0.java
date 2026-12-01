package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nRenderingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingUtils.kt\norg/jetbrains/kotlin/renderer/RenderingUtilsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,78:1\n1088#2,2:79\n*S KotlinDebug\n*F\n+ 1 RenderingUtils.kt\norg/jetbrains/kotlin/renderer/RenderingUtilsKt\n*L\n30#1:79,2\n*E\n"})
public final class a0 {
    @NotNull
    public static final String a(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        kotlin.jvm.internal.i.f(fVar, "<this>");
        String strB = fVar.b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        if (!z.a.contains(strB)) {
            for (int i = 0; i < strB.length(); i++) {
                char cCharAt = strB.charAt(i);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strB.length() != 0 && Character.isJavaIdentifierStart(strB.codePointAt(0))) {
                String strB2 = fVar.b();
                kotlin.jvm.internal.i.e(strB2, "asString(...)");
                return strB2;
            }
        }
        StringBuilder sb = new StringBuilder();
        String strB3 = fVar.b();
        kotlin.jvm.internal.i.e(strB3, "asString(...)");
        sb.append("`".concat(strB3));
        sb.append('`');
        return sb.toString();
    }

    @NotNull
    public static final String b(@NotNull List<kotlin.reflect.jvm.internal.impl.name.f> list) {
        StringBuilder sb = new StringBuilder();
        for (kotlin.reflect.jvm.internal.impl.name.f fVar : list) {
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(a(fVar));
        }
        return sb.toString();
    }

    @Nullable
    public static final String c(@NotNull String lowerRendered, @NotNull String lowerPrefix, @NotNull String upperRendered, @NotNull String upperPrefix, @NotNull String foldedPrefix) {
        kotlin.jvm.internal.i.f(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.i.f(lowerPrefix, "lowerPrefix");
        kotlin.jvm.internal.i.f(upperRendered, "upperRendered");
        kotlin.jvm.internal.i.f(upperPrefix, "upperPrefix");
        kotlin.jvm.internal.i.f(foldedPrefix, "foldedPrefix");
        if (!kotlin.text.t.t(lowerRendered, lowerPrefix, false) || !kotlin.text.t.t(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        kotlin.jvm.internal.i.e(strSubstring2, "substring(...)");
        String strConcat = foldedPrefix.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (!d(strSubstring, strSubstring2)) {
            return null;
        }
        return strConcat + '!';
    }

    public static final boolean d(@NotNull String lower, @NotNull String upper) {
        kotlin.jvm.internal.i.f(lower, "lower");
        kotlin.jvm.internal.i.f(upper, "upper");
        if (lower.equals(kotlin.text.t.p(upper, "?", ""))) {
            return true;
        }
        if (kotlin.text.t.l(upper, "?", false) && kotlin.jvm.internal.i.a(lower.concat("?"), upper)) {
            return true;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(lower);
        sb.append(")?");
        return kotlin.jvm.internal.i.a(sb.toString(), upper);
    }
}
