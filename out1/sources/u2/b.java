package u2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import aq0.a0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class b extends VersionedParcel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f16312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f16313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16318j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16319k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), CodeInputView.EMPTY_TEXT, new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final b a() {
        Parcel parcel = this.f16313e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f16318j;
        if (i10 == this.f16314f) {
            i10 = this.f16315g;
        }
        return new b(parcel, iDataPosition, i10, a0.b(new StringBuilder(), this.f16316h, "  "), this.f3558a, this.f3559b, this.f3560c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean e() {
        return this.f16313e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final byte[] f() {
        Parcel parcel = this.f16313e;
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final CharSequence g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f16313e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean h(int i10) {
        while (this.f16318j < this.f16315g) {
            int i11 = this.f16319k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            int i12 = this.f16318j;
            Parcel parcel = this.f16313e;
            parcel.setDataPosition(i12);
            int i13 = parcel.readInt();
            this.f16319k = parcel.readInt();
            this.f16318j += i13;
        }
        return this.f16319k == i10;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final int i() {
        return this.f16313e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final <T extends Parcelable> T k() {
        return (T) this.f16313e.readParcelable(b.class.getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final String l() {
        return this.f16313e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void n(int i10) {
        w();
        this.f16317i = i10;
        this.f16312d.put(i10, this.f16313e.dataPosition());
        r(0);
        r(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void o(boolean z10) {
        this.f16313e.writeInt(z10 ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void p(byte[] bArr) {
        Parcel parcel = this.f16313e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void q(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f16313e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void r(int i10) {
        this.f16313e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void t(Parcelable parcelable) {
        this.f16313e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void u(String str) {
        this.f16313e.writeString(str);
    }

    public final void w() {
        int i10 = this.f16317i;
        if (i10 >= 0) {
            int i11 = this.f16312d.get(i10);
            Parcel parcel = this.f16313e;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
    }

    public b(Parcel parcel, int i10, int i11, String str, androidx.collection.a<String, Method> aVar, androidx.collection.a<String, Method> aVar2, androidx.collection.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f16312d = new SparseIntArray();
        this.f16317i = -1;
        this.f16319k = -1;
        this.f16313e = parcel;
        this.f16314f = i10;
        this.f16315g = i11;
        this.f16318j = i10;
        this.f16316h = str;
    }
}
