package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements Iterator<String>, lv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f59775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59779e;

    public h(@NotNull String string) {
        kotlin.jvm.internal.i.f(string, "string");
        this.f59775a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i12;
        int i13;
        int i14 = this.f59776b;
        if (i14 != 0) {
            return i14 == 1;
        }
        if (this.f59779e < 0) {
            this.f59776b = 2;
            return false;
        }
        String str = this.f59775a;
        int length = str.length();
        int length2 = str.length();
        for (int i15 = this.f59777c; i15 < length2; i15++) {
            char cCharAt = str.charAt(i15);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i12 = (cCharAt == '\r' && (i13 = i15 + 1) < str.length() && str.charAt(i13) == '\n') ? 2 : 1;
                length = i15;
                this.f59776b = 1;
                this.f59779e = i12;
                this.f59778d = length;
                return true;
            }
        }
        i12 = -1;
        this.f59776b = 1;
        this.f59779e = i12;
        this.f59778d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f59776b = 0;
        int i12 = this.f59778d;
        int i13 = this.f59777c;
        this.f59777c = this.f59779e + i12;
        return this.f59775a.subSequence(i13, i12).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
