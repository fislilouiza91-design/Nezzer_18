package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.analysis.v3.Constants;
import com.taobao.ju.track.impl.TrackImpl;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class d0 extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c2 f49476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f49479e;

    public d0(c2 c2Var) {
        this(c2Var, -100000, -100000, null);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        sb2.append(this.f49476b.f49471e);
        sb2.append(":[");
        sb2.append(this.f49476b.f49468b.f49582d);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(this.f49476b.f49469c);
        if (this.f49479e != null) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append((Object) this.f49479e.getName());
        }
        sb2.append(']');
        if (this.f49477c != -100000) {
            sb2.append(", res: ");
            sb2.append(this.f49477c);
            sb2.append(", err: ");
            sb2.append(this.f49478d);
        }
        sb2.append('}');
        return sb2.toString();
    }

    public d0(c2 c2Var, int i12, int i13, File file) {
        this.f49476b = c2Var;
        this.f49477c = i12;
        this.f49478d = i13;
        this.f49479e = file;
        this.f49630a[0] = Long.toString(c2Var.f49471e);
        this.f49630a[1] = Long.toString(c2Var.f49469c.f49550a.f49593b);
        l1 l1Var = c2Var.f49468b.f49582d.f49576a;
        if (l1Var != null) {
            this.f49630a[2] = Long.toString(l1Var.f49550a.f49593b);
        }
        l1 l1Var2 = c2Var.f49468b.f49582d.f49577b;
        if (l1Var2 != null) {
            this.f49630a[3] = Long.toString(l1Var2.f49550a.f49593b);
        }
        if (i12 != -100000) {
            this.f49630a[4] = i12 + Constants.Symbol.COLON + i13;
        }
        i0 i0Var = c2Var.f49469c.f49552c;
        if (i0Var != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i0Var.f49519i);
            sb2.append(TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
            sb2.append(TextUtils.isEmpty(i0Var.f49521k) ? i0Var.f49520j : i0Var.f49521k);
            this.f49630a[5] = sb2.toString();
        }
    }
}
