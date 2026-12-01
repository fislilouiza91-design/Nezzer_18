package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.ju.track.impl.TrackImpl;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class v extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r1 f49610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f49611c;

    public v(r1 r1Var, i0 i0Var) {
        this.f49610b = r1Var;
        this.f49611c = i0Var;
        this.f49630a[0] = Long.toString(r1Var.f49593b);
        a();
    }

    public final void a() {
        i0 i0Var = this.f49611c;
        if (i0Var == null) {
            return;
        }
        String str = i0Var.f49519i;
        String[] strArr = this.f49630a;
        strArr[1] = str;
        strArr[2] = i0Var.f49520j;
        File file = i0Var.f49513c;
        if (file != null && file.isFile()) {
            this.f49630a[3] = Long.toString(this.f49611c.f49513c.length());
        }
        this.f49630a[4] = this.f49611c.f49517g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f49610b.f49592a);
        if (this.f49611c != null) {
            sb2.append('(');
            i0 i0Var = this.f49611c;
            if (i0Var != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i0Var.f49519i);
                sb3.append(TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
                sb3.append(TextUtils.isEmpty(i0Var.f49521k) ? i0Var.f49520j : i0Var.f49521k);
                sb2.append(sb3.toString());
                if (this.f49611c.f49513c != null) {
                    sb2.append((char) 8595);
                }
            }
            sb2.append(')');
        }
        return sb2.toString();
    }
}
