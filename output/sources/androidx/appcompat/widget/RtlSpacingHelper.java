package androidx.appcompat.widget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
class RtlSpacingHelper {
    public static final int UNDEFINED = Integer.MIN_VALUE;
    private int mLeft = 0;
    private int mRight = 0;
    private int mStart = Integer.MIN_VALUE;
    private int mEnd = Integer.MIN_VALUE;
    private int mExplicitLeft = 0;
    private int mExplicitRight = 0;
    private boolean mIsRtl = false;
    private boolean mIsRelative = false;

    public int getEnd() {
        return this.mIsRtl ? this.mLeft : this.mRight;
    }

    public int getLeft() {
        return this.mLeft;
    }

    public int getRight() {
        return this.mRight;
    }

    public int getStart() {
        return this.mIsRtl ? this.mRight : this.mLeft;
    }

    public void setAbsolute(int i12, int i13) {
        this.mIsRelative = false;
        if (i12 != Integer.MIN_VALUE) {
            this.mExplicitLeft = i12;
            this.mLeft = i12;
        }
        if (i13 != Integer.MIN_VALUE) {
            this.mExplicitRight = i13;
            this.mRight = i13;
        }
    }

    public void setDirection(boolean z12) {
        if (z12 == this.mIsRtl) {
            return;
        }
        this.mIsRtl = z12;
        if (!this.mIsRelative) {
            this.mLeft = this.mExplicitLeft;
            this.mRight = this.mExplicitRight;
            return;
        }
        if (z12) {
            int i12 = this.mEnd;
            if (i12 == Integer.MIN_VALUE) {
                i12 = this.mExplicitLeft;
            }
            this.mLeft = i12;
            int i13 = this.mStart;
            if (i13 == Integer.MIN_VALUE) {
                i13 = this.mExplicitRight;
            }
            this.mRight = i13;
            return;
        }
        int i14 = this.mStart;
        if (i14 == Integer.MIN_VALUE) {
            i14 = this.mExplicitLeft;
        }
        this.mLeft = i14;
        int i15 = this.mEnd;
        if (i15 == Integer.MIN_VALUE) {
            i15 = this.mExplicitRight;
        }
        this.mRight = i15;
    }

    public void setRelative(int i12, int i13) {
        this.mStart = i12;
        this.mEnd = i13;
        this.mIsRelative = true;
        if (this.mIsRtl) {
            if (i13 != Integer.MIN_VALUE) {
                this.mLeft = i13;
            }
            if (i12 != Integer.MIN_VALUE) {
                this.mRight = i12;
                return;
            }
            return;
        }
        if (i12 != Integer.MIN_VALUE) {
            this.mLeft = i12;
        }
        if (i13 != Integer.MIN_VALUE) {
            this.mRight = i13;
        }
    }
}
