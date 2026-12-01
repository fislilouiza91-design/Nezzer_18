package df1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f51267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f51268c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f51266a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51269d = 0;

    public final boolean a() {
        return this.f51268c.f51255b != 0;
    }

    @NonNull
    public final b b() {
        byte[] bArr;
        if (this.f51267b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f51268c;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < 6; i12++) {
            sb2.append((char) c());
        }
        if (sb2.toString().startsWith("GIF")) {
            this.f51268c.f51259f = this.f51267b.getShort();
            this.f51268c.f51260g = this.f51267b.getShort();
            int iC = c();
            b bVar = this.f51268c;
            bVar.f51261h = (iC & 128) != 0;
            bVar.f51262i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.f51268c.f51263j = c();
            b bVar2 = this.f51268c;
            c();
            bVar2.getClass();
            if (this.f51268c.f51261h && !a()) {
                b bVar3 = this.f51268c;
                bVar3.f51254a = e(bVar3.f51262i);
                b bVar4 = this.f51268c;
                bVar4.f51264k = bVar4.f51254a[bVar4.f51263j];
            }
        } else {
            this.f51268c.f51255b = 1;
        }
        if (!a()) {
            boolean z12 = false;
            while (!z12 && !a() && this.f51268c.f51256c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.f51268c.f51257d = new a();
                        c();
                        int iC4 = c();
                        a aVar = this.f51268c.f51257d;
                        int i13 = (iC4 & 28) >> 2;
                        aVar.f51249g = i13;
                        if (i13 == 0) {
                            aVar.f51249g = 1;
                        }
                        aVar.f51248f = (iC4 & 1) != 0;
                        short s12 = this.f51267b.getShort();
                        if (s12 < 2) {
                            s12 = 10;
                        }
                        a aVar2 = this.f51268c.f51257d;
                        aVar2.f51251i = s12 * 10;
                        aVar2.f51250h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb3 = new StringBuilder();
                        int i14 = 0;
                        while (true) {
                            bArr = this.f51266a;
                            if (i14 >= 11) {
                                break;
                            }
                            sb3.append((char) bArr[i14]);
                            i14++;
                        }
                        if (sb3.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    this.f51268c.f51265l = (bArr[1] & Draft_75.END_OF_FRAME) | ((bArr[2] & Draft_75.END_OF_FRAME) << 8);
                                }
                                if (this.f51269d <= 0) {
                                    break;
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    b bVar5 = this.f51268c;
                    if (bVar5.f51257d == null) {
                        bVar5.f51257d = new a();
                    }
                    this.f51268c.f51257d.f51243a = this.f51267b.getShort();
                    this.f51268c.f51257d.f51244b = this.f51267b.getShort();
                    this.f51268c.f51257d.f51245c = this.f51267b.getShort();
                    this.f51268c.f51257d.f51246d = this.f51267b.getShort();
                    int iC5 = c();
                    boolean z13 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    a aVar3 = this.f51268c.f51257d;
                    aVar3.f51247e = (iC5 & 64) != 0;
                    if (z13) {
                        aVar3.f51253k = e(iPow);
                    } else {
                        aVar3.f51253k = null;
                    }
                    this.f51268c.f51257d.f51252j = this.f51267b.position();
                    c();
                    f();
                    if (!a()) {
                        b bVar6 = this.f51268c;
                        bVar6.f51256c++;
                        bVar6.f51258e.add(bVar6.f51257d);
                    }
                } else if (iC2 != 59) {
                    this.f51268c.f51255b = 1;
                } else {
                    z12 = true;
                }
            }
            b bVar7 = this.f51268c;
            if (bVar7.f51256c < 0) {
                bVar7.f51255b = 1;
            }
        }
        return this.f51268c;
    }

    public final int c() {
        try {
            return this.f51267b.get() & Draft_75.END_OF_FRAME;
        } catch (Exception unused) {
            this.f51268c.f51255b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.f51269d = iC;
        if (iC <= 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            try {
                int i13 = this.f51269d;
                if (i12 >= i13) {
                    return;
                }
                int i14 = i13 - i12;
                this.f51267b.get(this.f51266a, i12, i14);
                i12 += i14;
            } catch (Exception unused) {
                this.f51268c.f51255b = 1;
                return;
            }
        }
    }

    @Nullable
    public final int[] e(int i12) {
        byte[] bArr = new byte[i12 * 3];
        int[] iArr = null;
        try {
            this.f51267b.get(bArr);
            iArr = new int[256];
            int i13 = 0;
            int i14 = 0;
            while (i13 < i12) {
                int i15 = bArr[i14] & Draft_75.END_OF_FRAME;
                int i16 = i14 + 2;
                int i17 = bArr[i14 + 1] & Draft_75.END_OF_FRAME;
                i14 += 3;
                int i18 = i13 + 1;
                iArr[i13] = (i17 << 8) | (i15 << 16) | (-16777216) | (bArr[i16] & Draft_75.END_OF_FRAME);
                i13 = i18;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            this.f51268c.f51255b = 1;
            return iArr;
        }
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.f51267b.position(Math.min(this.f51267b.position() + iC, this.f51267b.limit()));
        } while (iC > 0);
    }
}
