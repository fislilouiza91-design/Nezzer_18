package u2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import aq0.a0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class b extends VersionedParcel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f70223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f70224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f70225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f70226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f70228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f70229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f70230k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final b a() {
        Parcel parcel = this.f70224e;
        int iDataPosition = parcel.dataPosition();
        int i12 = this.f70229j;
        if (i12 == this.f70225f) {
            i12 = this.f70226g;
        }
        return new b(parcel, iDataPosition, i12, a0.b(new StringBuilder(), this.f70227h, "  "), this.f4086a, this.f4087b, this.f4088c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean e() {
        return this.f70224e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final byte[] f() {
        Parcel parcel = this.f70224e;
        int i12 = parcel.readInt();
        if (i12 < 0) {
            return null;
        }
        byte[] bArr = new byte[i12];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final CharSequence g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f70224e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean h(int i12) {
        while (this.f70229j < this.f70226g) {
            int i13 = this.f70230k;
            if (i13 == i12) {
                return true;
            }
            if (String.valueOf(i13).compareTo(String.valueOf(i12)) > 0) {
                return false;
            }
            int i14 = this.f70229j;
            Parcel parcel = this.f70224e;
            parcel.setDataPosition(i14);
            int i15 = parcel.readInt();
            this.f70230k = parcel.readInt();
            this.f70229j += i15;
        }
        return this.f70230k == i12;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final int i() {
        return this.f70224e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final <T extends Parcelable> T k() {
        return (T) this.f70224e.readParcelable(b.class.getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final String l() {
        return this.f70224e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void n(int i12) {
        w();
        this.f70228i = i12;
        this.f70223d.put(i12, this.f70224e.dataPosition());
        r(0);
        r(i12);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void o(boolean z12) {
        this.f70224e.writeInt(z12 ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void p(byte[] bArr) {
        Parcel parcel = this.f70224e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void q(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f70224e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void r(int i12) {
        this.f70224e.writeInt(i12);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void t(Parcelable parcelable) {
        this.f70224e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void u(String str) {
        this.f70224e.writeString(str);
    }

    public final void w() {
        int i12 = this.f70228i;
        if (i12 >= 0) {
            int i13 = this.f70223d.get(i12);
            Parcel parcel = this.f70224e;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i13);
            parcel.writeInt(iDataPosition - i13);
            parcel.setDataPosition(iDataPosition);
        }
    }

    public b(Parcel parcel, int i12, int i13, String str, androidx.collection.a<String, Method> aVar, androidx.collection.a<String, Method> aVar2, androidx.collection.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f70223d = new SparseIntArray();
        this.f70228i = -1;
        this.f70230k = -1;
        this.f70224e = parcel;
        this.f70225f = i12;
        this.f70226g = i13;
        this.f70229j = i12;
        this.f70227h = str;
    }
}
