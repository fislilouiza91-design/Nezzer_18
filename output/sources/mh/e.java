package mh;

import android.text.TextUtils;
import com.taobao.analysis.v3.Constants;
import oh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements oh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f61833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f61834b;

    public final void a(String str) {
        String strTrim;
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = (strTrim = str.trim()).indexOf(Constants.Symbol.COLON)) == -1) {
            return;
        }
        String strSubstring = strTrim.substring(0, iIndexOf);
        int i12 = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
        if (TextUtils.isEmpty(strSubstring) || i12 <= 0) {
            return;
        }
        h hVar = this.f61833a;
        hVar.f64249a = strSubstring;
        hVar.f64250b = i12;
    }

    @Override // oh.e
    public final h b() {
        if (this.f61834b >= a.b().f61820e) {
            return null;
        }
        return this.f61833a;
    }

    @Override // oh.e
    public final void c(oh.b bVar) {
        if (bVar.a()) {
            this.f61834b = 0;
        } else {
            this.f61834b++;
        }
    }
}
