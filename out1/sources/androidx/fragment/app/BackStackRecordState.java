package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f2415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<String> f2416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f2417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f2418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f2423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f2425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<String> f2426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f2427m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2428n;

    public class a implements Parcelable.Creator<BackStackRecordState> {
        @Override // android.os.Parcelable.Creator
        public final BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BackStackRecordState[] newArray(int i10) {
            return new BackStackRecordState[i10];
        }
    }

    public BackStackRecordState(b bVar) {
        int size = bVar.f2654a.size();
        this.f2415a = new int[size * 6];
        if (!bVar.f2660g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f2416b = new ArrayList<>(size);
        this.f2417c = new int[size];
        this.f2418d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            p0.a aVar = bVar.f2654a.get(i11);
            int i12 = i10 + 1;
            this.f2415a[i10] = aVar.f2670a;
            ArrayList<String> arrayList = this.f2416b;
            Fragment fragment = aVar.f2671b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f2415a;
            iArr[i12] = aVar.f2672c ? 1 : 0;
            iArr[i10 + 2] = aVar.f2673d;
            iArr[i10 + 3] = aVar.f2674e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f2675f;
            i10 += 6;
            iArr[i13] = aVar.f2676g;
            this.f2417c[i11] = aVar.f2677h.ordinal();
            this.f2418d[i11] = aVar.f2678i.ordinal();
        }
        this.f2419e = bVar.f2659f;
        this.f2420f = bVar.f2662i;
        this.f2421g = bVar.f2570s;
        this.f2422h = bVar.f2663j;
        this.f2423i = bVar.f2664k;
        this.f2424j = bVar.f2665l;
        this.f2425k = bVar.f2666m;
        this.f2426l = bVar.f2667n;
        this.f2427m = bVar.f2668o;
        this.f2428n = bVar.f2669p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f2415a);
        parcel.writeStringList(this.f2416b);
        parcel.writeIntArray(this.f2417c);
        parcel.writeIntArray(this.f2418d);
        parcel.writeInt(this.f2419e);
        parcel.writeString(this.f2420f);
        parcel.writeInt(this.f2421g);
        parcel.writeInt(this.f2422h);
        TextUtils.writeToParcel(this.f2423i, parcel, 0);
        parcel.writeInt(this.f2424j);
        TextUtils.writeToParcel(this.f2425k, parcel, 0);
        parcel.writeStringList(this.f2426l);
        parcel.writeStringList(this.f2427m);
        parcel.writeInt(this.f2428n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.f2415a = parcel.createIntArray();
        this.f2416b = parcel.createStringArrayList();
        this.f2417c = parcel.createIntArray();
        this.f2418d = parcel.createIntArray();
        this.f2419e = parcel.readInt();
        this.f2420f = parcel.readString();
        this.f2421g = parcel.readInt();
        this.f2422h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f2423i = (CharSequence) creator.createFromParcel(parcel);
        this.f2424j = parcel.readInt();
        this.f2425k = (CharSequence) creator.createFromParcel(parcel);
        this.f2426l = parcel.createStringArrayList();
        this.f2427m = parcel.createStringArrayList();
        this.f2428n = parcel.readInt() != 0;
    }
}
