package jh;

import android.text.TextUtils;
import oh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f14243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14244b;

    public final synchronized void a(String str) {
        String strTrim;
        int iIndexOf;
        if (!TextUtils.isEmpty(str) && (iIndexOf = (strTrim = str.trim()).indexOf(":")) != -1) {
            String strSubstring = strTrim.substring(0, iIndexOf);
            int i10 = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
            if (!TextUtils.isEmpty(strSubstring) && i10 > 0) {
                h hVar = this.f14243a;
                hVar.f15114a = strSubstring;
                hVar.f15115b = i10;
            }
        }
    }
}
