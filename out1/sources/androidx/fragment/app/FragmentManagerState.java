package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<String> f2511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<String> f2512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BackStackRecordState[] f2513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2515e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<String> f2516f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<BackStackState> f2517g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<FragmentManager.LaunchedFragmentInfo> f2518h;

    public class a implements Parcelable.Creator<FragmentManagerState> {
        @Override // android.os.Parcelable.Creator
        public final FragmentManagerState createFromParcel(Parcel parcel) {
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f2515e = null;
            fragmentManagerState.f2516f = new ArrayList<>();
            fragmentManagerState.f2517g = new ArrayList<>();
            fragmentManagerState.f2511a = parcel.createStringArrayList();
            fragmentManagerState.f2512b = parcel.createStringArrayList();
            fragmentManagerState.f2513c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
            fragmentManagerState.f2514d = parcel.readInt();
            fragmentManagerState.f2515e = parcel.readString();
            fragmentManagerState.f2516f = parcel.createStringArrayList();
            fragmentManagerState.f2517g = parcel.createTypedArrayList(BackStackState.CREATOR);
            fragmentManagerState.f2518h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
            return fragmentManagerState;
        }

        @Override // android.os.Parcelable.Creator
        public final FragmentManagerState[] newArray(int i10) {
            return new FragmentManagerState[i10];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f2511a);
        parcel.writeStringList(this.f2512b);
        parcel.writeTypedArray(this.f2513c, i10);
        parcel.writeInt(this.f2514d);
        parcel.writeString(this.f2515e);
        parcel.writeStringList(this.f2516f);
        parcel.writeTypedList(this.f2517g);
        parcel.writeTypedList(this.f2518h);
    }
}
