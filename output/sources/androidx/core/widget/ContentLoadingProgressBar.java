package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f2515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f2516b;
    boolean mDismissed;
    boolean mPostedHide;
    boolean mPostedShow;
    long mStartTime;

    public ContentLoadingProgressBar(@NonNull Context context) {
        this(context, null);
    }

    public void hide() {
        post(new Runnable() { // from class: androidx.core.widget.g
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = this.f2582a;
                contentLoadingProgressBar.mDismissed = true;
                contentLoadingProgressBar.removeCallbacks(contentLoadingProgressBar.f2516b);
                contentLoadingProgressBar.mPostedShow = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j12 = contentLoadingProgressBar.mStartTime;
                long j13 = jCurrentTimeMillis - j12;
                if (j13 >= 500 || j12 == -1) {
                    contentLoadingProgressBar.setVisibility(8);
                } else {
                    if (contentLoadingProgressBar.mPostedHide) {
                        return;
                    }
                    contentLoadingProgressBar.postDelayed(contentLoadingProgressBar.f2515a, 500 - j13);
                    contentLoadingProgressBar.mPostedHide = true;
                }
            }
        });
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f2515a);
        removeCallbacks(this.f2516b);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2515a);
        removeCallbacks(this.f2516b);
    }

    public void show() {
        post(new Runnable() { // from class: androidx.core.widget.f
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = this.f2581a;
                contentLoadingProgressBar.mStartTime = -1L;
                contentLoadingProgressBar.mDismissed = false;
                contentLoadingProgressBar.removeCallbacks(contentLoadingProgressBar.f2515a);
                contentLoadingProgressBar.mPostedHide = false;
                if (contentLoadingProgressBar.mPostedShow) {
                    return;
                }
                contentLoadingProgressBar.postDelayed(contentLoadingProgressBar.f2516b, 500L);
                contentLoadingProgressBar.mPostedShow = true;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.core.widget.d] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.core.widget.e] */
    public ContentLoadingProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mStartTime = -1L;
        this.mPostedHide = false;
        this.mPostedShow = false;
        this.mDismissed = false;
        this.f2515a = new Runnable() { // from class: androidx.core.widget.d
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = this.f2579a;
                contentLoadingProgressBar.mPostedHide = false;
                contentLoadingProgressBar.mStartTime = -1L;
                contentLoadingProgressBar.setVisibility(8);
            }
        };
        this.f2516b = new Runnable() { // from class: androidx.core.widget.e
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = this.f2580a;
                contentLoadingProgressBar.mPostedShow = false;
                if (contentLoadingProgressBar.mDismissed) {
                    return;
                }
                contentLoadingProgressBar.mStartTime = System.currentTimeMillis();
                contentLoadingProgressBar.setVisibility(0);
            }
        };
    }
}
