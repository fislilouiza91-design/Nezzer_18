package mh;

import android.text.TextUtils;
import oh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements oh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f14750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14751b;

    public final void a(String str) {
        String strTrim;
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = (strTrim = str.trim()).indexOf(":")) == -1) {
            return;
        }
        String strSubstring = strTrim.substring(0, iIndexOf);
        int i10 = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
        if (TextUtils.isEmpty(strSubstring) || i10 <= 0) {
            return;
        }
        h hVar = this.f14750a;
        hVar.f15114a = strSubstring;
        hVar.f15115b = i10;
    }

    @Override // oh.e
    public final h b() {
        if (this.f14751b >= a.b().f14737e) {
            return null;
        }
        return this.f14750a;
    }

    @Override // oh.e
    public final void c(oh.b bVar) {
        if (bVar.a()) {
            this.f14751b = 0;
        } else {
            this.f14751b++;
        }
    }
}
