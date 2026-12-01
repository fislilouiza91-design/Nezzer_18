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
    public final int[] f2943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<String> f2944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f2945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f2946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f2951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2952j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f2953k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<String> f2954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f2955m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2956n;

    public class a implements Parcelable.Creator<BackStackRecordState> {
        @Override // android.os.Parcelable.Creator
        public final BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BackStackRecordState[] newArray(int i12) {
            return new BackStackRecordState[i12];
        }
    }

    public BackStackRecordState(b bVar) {
        int size = bVar.f3182a.size();
        this.f2943a = new int[size * 6];
        if (!bVar.f3188g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f2944b = new ArrayList<>(size);
        this.f2945c = new int[size];
        this.f2946d = new int[size];
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            p0.a aVar = bVar.f3182a.get(i13);
            int i14 = i12 + 1;
            this.f2943a[i12] = aVar.f3198a;
            ArrayList<String> arrayList = this.f2944b;
            Fragment fragment = aVar.f3199b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f2943a;
            iArr[i14] = aVar.f3200c ? 1 : 0;
            iArr[i12 + 2] = aVar.f3201d;
            iArr[i12 + 3] = aVar.f3202e;
            int i15 = i12 + 5;
            iArr[i12 + 4] = aVar.f3203f;
            i12 += 6;
            iArr[i15] = aVar.f3204g;
            this.f2945c[i13] = aVar.f3205h.ordinal();
            this.f2946d[i13] = aVar.f3206i.ordinal();
        }
        this.f2947e = bVar.f3187f;
        this.f2948f = bVar.f3190i;
        this.f2949g = bVar.f3098s;
        this.f2950h = bVar.f3191j;
        this.f2951i = bVar.f3192k;
        this.f2952j = bVar.f3193l;
        this.f2953k = bVar.f3194m;
        this.f2954l = bVar.f3195n;
        this.f2955m = bVar.f3196o;
        this.f2956n = bVar.f3197p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        parcel.writeIntArray(this.f2943a);
        parcel.writeStringList(this.f2944b);
        parcel.writeIntArray(this.f2945c);
        parcel.writeIntArray(this.f2946d);
        parcel.writeInt(this.f2947e);
        parcel.writeString(this.f2948f);
        parcel.writeInt(this.f2949g);
        parcel.writeInt(this.f2950h);
        TextUtils.writeToParcel(this.f2951i, parcel, 0);
        parcel.writeInt(this.f2952j);
        TextUtils.writeToParcel(this.f2953k, parcel, 0);
        parcel.writeStringList(this.f2954l);
        parcel.writeStringList(this.f2955m);
        parcel.writeInt(this.f2956n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.f2943a = parcel.createIntArray();
        this.f2944b = parcel.createStringArrayList();
        this.f2945c = parcel.createIntArray();
        this.f2946d = parcel.createIntArray();
        this.f2947e = parcel.readInt();
        this.f2948f = parcel.readString();
        this.f2949g = parcel.readInt();
        this.f2950h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f2951i = (CharSequence) creator.createFromParcel(parcel);
        this.f2952j = parcel.readInt();
        this.f2953k = (CharSequence) creator.createFromParcel(parcel);
        this.f2954l = parcel.createStringArrayList();
        this.f2955m = parcel.createStringArrayList();
        this.f2956n = parcel.readInt() != 0;
    }
}
