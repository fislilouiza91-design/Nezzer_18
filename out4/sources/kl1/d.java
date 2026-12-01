package kl1;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public final String a;
    public SymbolShapeHint b;
    public com.google.zxing.b c;
    public com.google.zxing.b d;
    public final StringBuilder e;
    public int f;
    public int g;
    public f h;
    public int i;

    public d(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & Draft_75.END_OF_FRAME);
            if (c == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.a = sb.toString();
        this.b = SymbolShapeHint.FORCE_NONE;
        this.e = new StringBuilder(str.length());
        this.g = -1;
    }

    public final char a() {
        return this.a.charAt(this.f);
    }

    public final boolean b() {
        return this.f < this.a.length() - this.i;
    }

    public final void c(int i) {
        f fVar = this.h;
        if (fVar == null || i > fVar.b) {
            this.h = f.f(i, this.b, this.c, this.d);
        }
    }

    public final void d(char c) {
        this.e.append(c);
    }
}
