package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2529k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2531m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2532n;

    public class a implements Parcelable.Creator<FragmentState> {
        @Override // android.os.Parcelable.Creator
        public final FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final FragmentState[] newArray(int i10) {
            return new FragmentState[i10];
        }
    }

    public FragmentState(Fragment fragment) {
        this.f2519a = fragment.getClass().getName();
        this.f2520b = fragment.mWho;
        this.f2521c = fragment.mFromLayout;
        this.f2522d = fragment.mFragmentId;
        this.f2523e = fragment.mContainerId;
        this.f2524f = fragment.mTag;
        this.f2525g = fragment.mRetainInstance;
        this.f2526h = fragment.mRemoving;
        this.f2527i = fragment.mDetached;
        this.f2528j = fragment.mHidden;
        this.f2529k = fragment.mMaxState.ordinal();
        this.f2530l = fragment.mTargetWho;
        this.f2531m = fragment.mTargetRequestCode;
        this.f2532n = fragment.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NonNull
    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "FragmentState{");
        sbA.append(this.f2519a);
        sbA.append(" (");
        sbA.append(this.f2520b);
        sbA.append(")}:");
        if (this.f2521c) {
            sbA.append(" fromLayout");
        }
        int i10 = this.f2523e;
        if (i10 != 0) {
            sbA.append(" id=0x");
            sbA.append(Integer.toHexString(i10));
        }
        String str = this.f2524f;
        if (str != null && !str.isEmpty()) {
            sbA.append(" tag=");
            sbA.append(str);
        }
        if (this.f2525g) {
            sbA.append(" retainInstance");
        }
        if (this.f2526h) {
            sbA.append(" removing");
        }
        if (this.f2527i) {
            sbA.append(" detached");
        }
        if (this.f2528j) {
            sbA.append(" hidden");
        }
        String str2 = this.f2530l;
        if (str2 != null) {
            ah0.a.a(" targetWho=", str2, " targetRequestCode=", sbA);
            sbA.append(this.f2531m);
        }
        if (this.f2532n) {
            sbA.append(" userVisibleHint");
        }
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f2519a);
        parcel.writeString(this.f2520b);
        parcel.writeInt(this.f2521c ? 1 : 0);
        parcel.writeInt(this.f2522d);
        parcel.writeInt(this.f2523e);
        parcel.writeString(this.f2524f);
        parcel.writeInt(this.f2525g ? 1 : 0);
        parcel.writeInt(this.f2526h ? 1 : 0);
        parcel.writeInt(this.f2527i ? 1 : 0);
        parcel.writeInt(this.f2528j ? 1 : 0);
        parcel.writeInt(this.f2529k);
        parcel.writeString(this.f2530l);
        parcel.writeInt(this.f2531m);
        parcel.writeInt(this.f2532n ? 1 : 0);
    }

    public FragmentState(Parcel parcel) {
        this.f2519a = parcel.readString();
        this.f2520b = parcel.readString();
        this.f2521c = parcel.readInt() != 0;
        this.f2522d = parcel.readInt();
        this.f2523e = parcel.readInt();
        this.f2524f = parcel.readString();
        this.f2525g = parcel.readInt() != 0;
        this.f2526h = parcel.readInt() != 0;
        this.f2527i = parcel.readInt() != 0;
        this.f2528j = parcel.readInt() != 0;
        this.f2529k = parcel.readInt();
        this.f2530l = parcel.readString();
        this.f2531m = parcel.readInt();
        this.f2532n = parcel.readInt() != 0;
    }
}
