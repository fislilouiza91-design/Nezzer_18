package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(24)
public final class u implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f1860a;

    public u(Object obj) {
        this.f1860a = s.a(obj);
    }

    @Override // androidx.core.os.n
    public final String a() {
        return this.f1860a.toLanguageTags();
    }

    @Override // androidx.core.os.n
    public final Object b() {
        return this.f1860a;
    }

    @Override // androidx.core.os.n
    @Nullable
    public final Locale c(@NonNull String[] strArr) {
        return this.f1860a.getFirstMatch(strArr);
    }

    public final boolean equals(Object obj) {
        return this.f1860a.equals(((n) obj).b());
    }

    @Override // androidx.core.os.n
    public final Locale get(int i10) {
        return this.f1860a.get(i10);
    }

    public final int hashCode() {
        return this.f1860a.hashCode();
    }

    @Override // androidx.core.os.n
    public final boolean isEmpty() {
        return this.f1860a.isEmpty();
    }

    @Override // androidx.core.os.n
    public final int size() {
        return this.f1860a.size();
    }

    public final String toString() {
        return this.f1860a.toString();
    }
}
