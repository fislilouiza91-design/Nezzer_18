package hl1;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f55078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f55079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55080c;

    public c(byte[] bArr) {
        this.f55078a = bArr;
    }

    public final int a() {
        return ((this.f55078a.length - this.f55079b) * 8) - this.f55080c;
    }

    public final int b(int i12) {
        if (i12 <= 0 || i12 > 32 || i12 > a()) {
            throw new IllegalArgumentException(String.valueOf(i12));
        }
        int i13 = this.f55080c;
        int i14 = 0;
        byte[] bArr = this.f55078a;
        if (i13 > 0) {
            int i15 = 8 - i13;
            int i16 = i12 < i15 ? i12 : i15;
            int i17 = i15 - i16;
            int i18 = (CommonSearchBar.STROKE_ALPHA_OPAQUE >> (8 - i16)) << i17;
            int i19 = this.f55079b;
            int i22 = (i18 & bArr[i19]) >> i17;
            i12 -= i16;
            int i23 = i13 + i16;
            this.f55080c = i23;
            if (i23 == 8) {
                this.f55080c = 0;
                this.f55079b = i19 + 1;
            }
            i14 = i22;
        }
        if (i12 > 0) {
            while (i12 >= 8) {
                int i24 = i14 << 8;
                int i25 = this.f55079b;
                int i26 = i24 | (bArr[i25] & Draft_75.END_OF_FRAME);
                this.f55079b = i25 + 1;
                i12 -= 8;
                i14 = i26;
            }
            if (i12 > 0) {
                int i27 = 8 - i12;
                int i28 = ((bArr[this.f55079b] & ((CommonSearchBar.STROKE_ALPHA_OPAQUE >> i27) << i27)) >> i27) | (i14 << i12);
                this.f55080c += i12;
                return i28;
            }
        }
        return i14;
    }
}
