package mq1;

import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends mq1.a {

    @NotNull
    public final IntRange a;
    public final boolean b = true;

    public static final class a {
        @NotNull
        public static b a(int i, int i2) {
            return new b(new IntRange(i, i2));
        }
    }

    public b(IntRange intRange) {
        this.a = intRange;
    }

    @Override // mq1.a
    public final boolean b(int i, @NotNull StringBuilder sb) {
        if (this.b != this.a.contains(i)) {
            return false;
        }
        sb.append("&#");
        kotlin.text.c.a(10);
        String string = Integer.toString(i, 10);
        i.e(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        sb.append(string);
        sb.append(';');
        return true;
    }
}
