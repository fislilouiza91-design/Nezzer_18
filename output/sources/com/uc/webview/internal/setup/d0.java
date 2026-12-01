package com.uc.webview.internal.setup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String[] f49646a = null;

    public final void a(int i12, String str) {
        String[] strArr = this.f49646a;
        if (i12 > strArr.length) {
            return;
        }
        if (str == null) {
            str = "";
        }
        strArr[i12] = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        while (true) {
            String[] strArr = this.f49646a;
            if (strArr == null || i12 >= strArr.length) {
                break;
            }
            sb2.append(strArr[i12]);
            if (i12 != this.f49646a.length - 1) {
                sb2.append("`");
            }
            i12++;
        }
        return sb2.toString();
    }

    public final String a(int i12) {
        String[] strArr = this.f49646a;
        return i12 > strArr.length ? "" : strArr[i12];
    }
}
