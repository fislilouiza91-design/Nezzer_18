package com.uc.webview.internal.setup.component;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class w extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1[] f49614b;

    public w(Collection collection) {
        this.f49614b = (l1[]) collection.toArray(new l1[collection.size()]);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        int i12 = 0;
        while (true) {
            l1[] l1VarArr = this.f49614b;
            if (i12 >= l1VarArr.length) {
                break;
            }
            l1 l1Var = l1VarArr[i12];
            if (l1Var != null) {
                sb2.append(l1Var.f49550a.f49593b);
                sb2.append(',');
                if (l1Var.a()) {
                    sb3.append(l1Var.f49550a.f49593b);
                    sb3.append(',');
                }
                i0 i0Var = l1Var.f49552c;
                if (i0Var != null) {
                    sb4.append(i0Var.b());
                    int[] iArr = {1, 2};
                    int i13 = 0;
                    while (true) {
                        if (i13 >= 2) {
                            sb4.append('.');
                            sb4.append(l1Var.f49552c.f49517g);
                            break;
                        } else {
                            if (l1Var.f49550a.f49593b == iArr[i13]) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                    sb4.append(',');
                }
            }
            i12++;
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
            this.f49630a[0] = sb2.toString();
        }
        if (sb3.length() > 0) {
            sb3.setLength(sb3.length() - 1);
            this.f49630a[1] = sb3.toString();
        }
        if (sb4.length() > 0) {
            sb4.setLength(sb4.length() - 1);
            this.f49630a[2] = sb4.toString();
        }
    }

    public String a() {
        return AVFSCacheConstants.COMMA_SEP;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        for (l1 l1Var : this.f49614b) {
            e0.a(sb2, l1Var);
        }
        sb2.append(a());
        sb2.setLength(sb2.length() - 2);
        sb2.append(']');
        return sb2.toString();
    }
}
