package mh1;

import androidx.annotation.Nullable;
import aq0.a0;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f61860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f61867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f61868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f61869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f61870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f61871l;

    public b(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f61860a = num;
        this.f61861b = str;
        this.f61862c = str2;
        this.f61863d = str3;
        this.f61864e = str4;
        this.f61865f = str5;
        this.f61866g = str6;
        this.f61867h = str7;
        this.f61868i = str8;
        this.f61869j = str9;
        this.f61870k = str10;
        this.f61871l = str11;
    }

    @Override // mh1.a
    @Nullable
    public final String a() {
        return this.f61871l;
    }

    @Override // mh1.a
    @Nullable
    public final String b() {
        return this.f61869j;
    }

    @Override // mh1.a
    @Nullable
    public final String c() {
        return this.f61863d;
    }

    @Override // mh1.a
    @Nullable
    public final String d() {
        return this.f61867h;
    }

    @Override // mh1.a
    @Nullable
    public final String e() {
        return this.f61862c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        Integer num = this.f61860a;
        if (num == null) {
            if (aVar.l() != null) {
                return false;
            }
        } else if (!num.equals(aVar.l())) {
            return false;
        }
        String str = this.f61861b;
        if (str == null) {
            if (aVar.i() != null) {
                return false;
            }
        } else if (!str.equals(aVar.i())) {
            return false;
        }
        String str2 = this.f61862c;
        if (str2 == null) {
            if (aVar.e() != null) {
                return false;
            }
        } else if (!str2.equals(aVar.e())) {
            return false;
        }
        String str3 = this.f61863d;
        if (str3 == null) {
            if (aVar.c() != null) {
                return false;
            }
        } else if (!str3.equals(aVar.c())) {
            return false;
        }
        String str4 = this.f61864e;
        if (str4 == null) {
            if (aVar.k() != null) {
                return false;
            }
        } else if (!str4.equals(aVar.k())) {
            return false;
        }
        String str5 = this.f61865f;
        if (str5 == null) {
            if (aVar.j() != null) {
                return false;
            }
        } else if (!str5.equals(aVar.j())) {
            return false;
        }
        String str6 = this.f61866g;
        if (str6 == null) {
            if (aVar.g() != null) {
                return false;
            }
        } else if (!str6.equals(aVar.g())) {
            return false;
        }
        String str7 = this.f61867h;
        if (str7 == null) {
            if (aVar.d() != null) {
                return false;
            }
        } else if (!str7.equals(aVar.d())) {
            return false;
        }
        String str8 = this.f61868i;
        if (str8 == null) {
            if (aVar.f() != null) {
                return false;
            }
        } else if (!str8.equals(aVar.f())) {
            return false;
        }
        String str9 = this.f61869j;
        if (str9 == null) {
            if (aVar.b() != null) {
                return false;
            }
        } else if (!str9.equals(aVar.b())) {
            return false;
        }
        String str10 = this.f61870k;
        if (str10 == null) {
            if (aVar.h() != null) {
                return false;
            }
        } else if (!str10.equals(aVar.h())) {
            return false;
        }
        String str11 = this.f61871l;
        if (str11 == null) {
            return aVar.a() == null;
        }
        return str11.equals(aVar.a());
    }

    @Override // mh1.a
    @Nullable
    public final String f() {
        return this.f61868i;
    }

    @Override // mh1.a
    @Nullable
    public final String g() {
        return this.f61866g;
    }

    @Override // mh1.a
    @Nullable
    public final String h() {
        return this.f61870k;
    }

    public final int hashCode() {
        Integer num = this.f61860a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str = this.f61861b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str2 = this.f61862c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str3 = this.f61863d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str4 = this.f61864e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str5 = this.f61865f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str6 = this.f61866g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str7 = this.f61867h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str8 = this.f61868i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str9 = this.f61869j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str10 = this.f61870k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str11 = this.f61871l;
        return (str11 != null ? str11.hashCode() : 0) ^ iHashCode11;
    }

    @Override // mh1.a
    @Nullable
    public final String i() {
        return this.f61861b;
    }

    @Override // mh1.a
    @Nullable
    public final String j() {
        return this.f61865f;
    }

    @Override // mh1.a
    @Nullable
    public final String k() {
        return this.f61864e;
    }

    @Override // mh1.a
    @Nullable
    public final Integer l() {
        return this.f61860a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f61860a);
        sb2.append(", model=");
        sb2.append(this.f61861b);
        sb2.append(", hardware=");
        sb2.append(this.f61862c);
        sb2.append(", device=");
        sb2.append(this.f61863d);
        sb2.append(", product=");
        sb2.append(this.f61864e);
        sb2.append(", osBuild=");
        sb2.append(this.f61865f);
        sb2.append(", manufacturer=");
        sb2.append(this.f61866g);
        sb2.append(", fingerprint=");
        sb2.append(this.f61867h);
        sb2.append(", locale=");
        sb2.append(this.f61868i);
        sb2.append(", country=");
        sb2.append(this.f61869j);
        sb2.append(", mccMnc=");
        sb2.append(this.f61870k);
        sb2.append(", applicationBuild=");
        return a0.b(sb2, this.f61871l, "}");
    }
}
