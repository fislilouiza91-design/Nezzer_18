package com.uc.webview.internal.setup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class d0 {
    public String[] a = null;

    public final void a(int i, String str) {
        String[] strArr = this.a;
        if (i > strArr.length) {
            return;
        }
        if (str == null) {
            str = "";
        }
        strArr[i] = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            String[] strArr = this.a;
            if (strArr == null || i >= strArr.length) {
                break;
            }
            sb.append(strArr[i]);
            if (i != this.a.length - 1) {
                sb.append("`");
            }
            i++;
        }
        return sb.toString();
    }

    public final String a(int i) {
        String[] strArr = this.a;
        return i > strArr.length ? "" : strArr[i];
    }
}
