package mq1;

import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends mq1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final IntRange f62144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f62145b = true;

    public static final class a {
        @NotNull
        public static b a(int i12, int i13) {
            return new b(new IntRange(i12, i13));
        }
    }

    public b(IntRange intRange) {
        this.f62144a = intRange;
    }

    @Override // mq1.a
    public final boolean b(int i12, @NotNull StringBuilder sb2) {
        if (this.f62145b != this.f62144a.contains(i12)) {
            return false;
        }
        sb2.append("&#");
        kotlin.text.c.a(10);
        String string = Integer.toString(i12, 10);
        i.e(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        sb2.append(string);
        sb2.append(';');
        return true;
    }
}
