package kl1;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SymbolShapeHint f57822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.zxing.b f57823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.zxing.b f57824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StringBuilder f57825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f57828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f57829i;

    public d(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i12 = 0; i12 < length; i12++) {
            char c12 = (char) (bytes[i12] & Draft_75.END_OF_FRAME);
            if (c12 == '?' && str.charAt(i12) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c12);
        }
        this.f57821a = sb2.toString();
        this.f57822b = SymbolShapeHint.FORCE_NONE;
        this.f57825e = new StringBuilder(str.length());
        this.f57827g = -1;
    }

    public final char a() {
        return this.f57821a.charAt(this.f57826f);
    }

    public final boolean b() {
        return this.f57826f < this.f57821a.length() - this.f57829i;
    }

    public final void c(int i12) {
        f fVar = this.f57828h;
        if (fVar == null || i12 > fVar.f57836b) {
            this.f57828h = f.f(i12, this.f57822b, this.f57823c, this.f57824d);
        }
    }

    public final void d(char c12) {
        this.f57825e.append(c12);
    }
}
