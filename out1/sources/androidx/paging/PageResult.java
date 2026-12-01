package androidx.paging;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PageResult<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PageResult f3102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PageResult f3103d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final List<T> f3104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3105b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResultType {
    }

    public static abstract class a<T> {
        @MainThread
        public abstract void a(int i10, @NonNull PageResult<T> pageResult);
    }

    static {
        List list = Collections.EMPTY_LIST;
        f3102c = new PageResult();
        f3103d = new PageResult();
    }

    public PageResult(int i10, @NonNull List list) {
        this.f3104a = list;
        this.f3105b = i10;
    }

    public final String toString() {
        return "Result 0, " + this.f3104a + ", 0, offset " + this.f3105b;
    }

    public PageResult() {
        this.f3104a = Collections.EMPTY_LIST;
        this.f3105b = 0;
    }
}
