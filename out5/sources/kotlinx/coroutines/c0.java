package kotlinx.coroutines;

import kotlin.PublishedApi;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
@IgnoreJRERequirement
public final class c0 extends kotlin.coroutines.a implements b2<String> {

    @NotNull
    public static final a b = new a();

    public static final class a implements kotlin.coroutines.h.b<c0> {
    }

    @Override // kotlinx.coroutines.b2
    public final void E(Object obj) {
        Thread.currentThread().setName((String) obj);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        ((c0) obj).getClass();
        return true;
    }

    @Override // kotlinx.coroutines.b2
    public final String h0(kotlin.coroutines.h hVar) {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        int iF = kotlin.text.w.F(name, " @", 0, 6);
        if (iF < 0) {
            iF = name.length();
        }
        StringBuilder sb = new StringBuilder(iF + 19);
        String strSubstring = name.substring(0, iF);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append(" @coroutine#0");
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder(capacity).…builderAction).toString()");
        threadCurrentThread.setName(string);
        return name;
    }

    public final int hashCode() {
        return (int) 0;
    }

    @NotNull
    public final String toString() {
        return "CoroutineId(0)";
    }
}
