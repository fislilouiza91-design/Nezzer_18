package androidx.window.embedding;

import android.graphics.Rect;
import android.view.WindowMetrics;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.window.core.ExperimentalWindowApi;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public class SplitRule extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3688d;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SplitRule$LayoutDir;", CodeInputView.EMPTY_TEXT, "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface LayoutDir {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SplitRule$SplitFinishBehavior;", CodeInputView.EMPTY_TEXT, "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface SplitFinishBehavior {
    }

    @RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f3689a = new a();

        @DoNotInline
        @NotNull
        public final Rect a(@NotNull WindowMetrics windowMetrics) {
            kotlin.jvm.internal.i.f(windowMetrics, "windowMetrics");
            Rect bounds = windowMetrics.getBounds();
            kotlin.jvm.internal.i.e(bounds, "windowMetrics.bounds");
            return bounds;
        }
    }

    public SplitRule() {
        this(0, 0);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitRule)) {
            return false;
        }
        SplitRule splitRule = (SplitRule) obj;
        return this.f3685a == splitRule.f3685a && this.f3686b == splitRule.f3686b && this.f3687c == splitRule.f3687c && this.f3688d == splitRule.f3688d;
    }

    public int hashCode() {
        return ((Float.floatToIntBits(this.f3687c) + (((this.f3685a * 31) + this.f3686b) * 31)) * 31) + this.f3688d;
    }

    public SplitRule(int i10, int i11) {
        this.f3685a = i10;
        this.f3686b = i11;
        this.f3687c = 0.5f;
        this.f3688d = 3;
    }
}
