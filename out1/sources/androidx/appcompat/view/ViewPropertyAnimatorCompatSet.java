package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.core.view.d1;
import androidx.core.view.e1;
import androidx.core.view.f1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ViewPropertyAnimatorCompatSet {
    private Interpolator mInterpolator;
    private boolean mIsStarted;
    e1 mListener;
    private long mDuration = -1;
    private final f1 mProxyListener = new f1() { // from class: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.1
        private boolean mProxyStarted = false;
        private int mProxyEndCount = 0;

        @Override // androidx.core.view.f1, androidx.core.view.e1
        public void onAnimationEnd(View view) {
            int i10 = this.mProxyEndCount + 1;
            this.mProxyEndCount = i10;
            if (i10 == ViewPropertyAnimatorCompatSet.this.mAnimators.size()) {
                e1 e1Var = ViewPropertyAnimatorCompatSet.this.mListener;
                if (e1Var != null) {
                    e1Var.onAnimationEnd(null);
                }
                onEnd();
            }
        }

        @Override // androidx.core.view.f1, androidx.core.view.e1
        public void onAnimationStart(View view) {
            if (this.mProxyStarted) {
                return;
            }
            this.mProxyStarted = true;
            e1 e1Var = ViewPropertyAnimatorCompatSet.this.mListener;
            if (e1Var != null) {
                e1Var.onAnimationStart(null);
            }
        }

        public void onEnd() {
            this.mProxyEndCount = 0;
            this.mProxyStarted = false;
            ViewPropertyAnimatorCompatSet.this.onAnimationsEnded();
        }
    };
    final ArrayList<d1> mAnimators = new ArrayList<>();

    public void cancel() {
        if (this.mIsStarted) {
            Iterator<d1> it = this.mAnimators.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.mIsStarted = false;
        }
    }

    public void onAnimationsEnded() {
        this.mIsStarted = false;
    }

    public ViewPropertyAnimatorCompatSet play(d1 d1Var) {
        if (!this.mIsStarted) {
            this.mAnimators.add(d1Var);
        }
        return this;
    }

    public ViewPropertyAnimatorCompatSet playSequentially(d1 d1Var, d1 d1Var2) {
        this.mAnimators.add(d1Var);
        View view = d1Var.f1952a.get();
        d1Var2.f(view != null ? view.animate().getDuration() : 0L);
        this.mAnimators.add(d1Var2);
        return this;
    }

    public ViewPropertyAnimatorCompatSet setDuration(long j10) {
        if (!this.mIsStarted) {
            this.mDuration = j10;
        }
        return this;
    }

    public ViewPropertyAnimatorCompatSet setInterpolator(Interpolator interpolator) {
        if (!this.mIsStarted) {
            this.mInterpolator = interpolator;
        }
        return this;
    }

    public ViewPropertyAnimatorCompatSet setListener(e1 e1Var) {
        if (!this.mIsStarted) {
            this.mListener = e1Var;
        }
        return this;
    }

    public void start() {
        if (this.mIsStarted) {
            return;
        }
        for (d1 d1Var : this.mAnimators) {
            long j10 = this.mDuration;
            if (j10 >= 0) {
                d1Var.c(j10);
            }
            Interpolator interpolator = this.mInterpolator;
            if (interpolator != null) {
                d1Var.d(interpolator);
            }
            if (this.mListener != null) {
                d1Var.e(this.mProxyListener);
            }
            d1Var.g();
        }
        this.mIsStarted = true;
    }
}
