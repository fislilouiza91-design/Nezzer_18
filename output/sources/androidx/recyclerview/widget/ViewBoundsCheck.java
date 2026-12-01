package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
class ViewBoundsCheck {
    static final int CVE_PVE_POS = 12;
    static final int CVE_PVS_POS = 8;
    static final int CVS_PVE_POS = 4;
    static final int CVS_PVS_POS = 0;
    static final int EQ = 2;
    static final int FLAG_CVE_EQ_PVE = 8192;
    static final int FLAG_CVE_EQ_PVS = 512;
    static final int FLAG_CVE_GT_PVE = 4096;
    static final int FLAG_CVE_GT_PVS = 256;
    static final int FLAG_CVE_LT_PVE = 16384;
    static final int FLAG_CVE_LT_PVS = 1024;
    static final int FLAG_CVS_EQ_PVE = 32;
    static final int FLAG_CVS_EQ_PVS = 2;
    static final int FLAG_CVS_GT_PVE = 16;
    static final int FLAG_CVS_GT_PVS = 1;
    static final int FLAG_CVS_LT_PVE = 64;
    static final int FLAG_CVS_LT_PVS = 4;
    static final int GT = 1;
    static final int LT = 4;
    static final int MASK = 7;
    BoundFlags mBoundFlags = new BoundFlags();
    final Callback mCallback;

    public static class BoundFlags {
        int mBoundFlags = 0;
        int mChildEnd;
        int mChildStart;
        int mRvEnd;
        int mRvStart;

        public void addFlags(int i12) {
            this.mBoundFlags = i12 | this.mBoundFlags;
        }

        public boolean boundsMatch() {
            int i12 = this.mBoundFlags;
            if ((i12 & 7) != 0 && (i12 & compare(this.mChildStart, this.mRvStart)) == 0) {
                return false;
            }
            int i13 = this.mBoundFlags;
            if ((i13 & 112) != 0 && (i13 & (compare(this.mChildStart, this.mRvEnd) << 4)) == 0) {
                return false;
            }
            int i14 = this.mBoundFlags;
            if ((i14 & 1792) != 0 && (i14 & (compare(this.mChildEnd, this.mRvStart) << 8)) == 0) {
                return false;
            }
            int i15 = this.mBoundFlags;
            return (i15 & 28672) == 0 || (i15 & (compare(this.mChildEnd, this.mRvEnd) << 12)) != 0;
        }

        public int compare(int i12, int i13) {
            if (i12 > i13) {
                return 1;
            }
            return i12 == i13 ? 2 : 4;
        }

        public void resetFlags() {
            this.mBoundFlags = 0;
        }

        public void setBounds(int i12, int i13, int i14, int i15) {
            this.mRvStart = i12;
            this.mRvEnd = i13;
            this.mChildStart = i14;
            this.mChildEnd = i15;
        }
    }

    public interface Callback {
        View getChildAt(int i12);

        int getChildEnd(View view);

        int getChildStart(View view);

        int getParentEnd();

        int getParentStart();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    public ViewBoundsCheck(Callback callback) {
        this.mCallback = callback;
    }

    public View findOneViewWithinBoundFlags(int i12, int i13, int i14, int i15) {
        int parentStart = this.mCallback.getParentStart();
        int parentEnd = this.mCallback.getParentEnd();
        int i16 = i13 > i12 ? 1 : -1;
        View view = null;
        while (i12 != i13) {
            View childAt = this.mCallback.getChildAt(i12);
            this.mBoundFlags.setBounds(parentStart, parentEnd, this.mCallback.getChildStart(childAt), this.mCallback.getChildEnd(childAt));
            if (i14 != 0) {
                this.mBoundFlags.resetFlags();
                this.mBoundFlags.addFlags(i14);
                if (this.mBoundFlags.boundsMatch()) {
                    return childAt;
                }
            }
            if (i15 != 0) {
                this.mBoundFlags.resetFlags();
                this.mBoundFlags.addFlags(i15);
                if (this.mBoundFlags.boundsMatch()) {
                    view = childAt;
                }
            }
            i12 += i16;
        }
        return view;
    }

    public boolean isViewWithinBoundFlags(View view, int i12) {
        this.mBoundFlags.setBounds(this.mCallback.getParentStart(), this.mCallback.getParentEnd(), this.mCallback.getChildStart(view), this.mCallback.getChildEnd(view));
        if (i12 == 0) {
            return false;
        }
        this.mBoundFlags.resetFlags();
        this.mBoundFlags.addFlags(i12);
        return this.mBoundFlags.boundsMatch();
    }
}
