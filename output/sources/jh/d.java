package jh;

import android.text.TextUtils;
import com.taobao.analysis.v3.Constants;
import oh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f57040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f57041b;

    public final synchronized void a(String str) {
        String strTrim;
        int iIndexOf;
        if (!TextUtils.isEmpty(str) && (iIndexOf = (strTrim = str.trim()).indexOf(Constants.Symbol.COLON)) != -1) {
            String strSubstring = strTrim.substring(0, iIndexOf);
            int i12 = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
            if (!TextUtils.isEmpty(strSubstring) && i12 > 0) {
                h hVar = this.f57040a;
                hVar.f64249a = strSubstring;
                hVar.f64250b = i12;
            }
        }
    }
}
