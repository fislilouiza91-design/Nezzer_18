package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.UCBuildFlags;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ boolean f49466i = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f49468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l1 f49469c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f49473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y f49474h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49467a = "U4Patch:B";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49470d = UCBuildFlags.BUILD_TIMESTAMP;

    public c2(q0 q0Var, l1 l1Var, String str) {
        this.f49468b = q0Var;
        this.f49469c = l1Var;
        this.f49472f = str;
        int i12 = q0Var.f49581c[0].f49550a.f49593b;
        if (i12 == 100) {
            this.f49471e = 0;
        } else if (i12 != 99) {
            this.f49471e = 1;
        } else {
            this.f49471e = 3;
        }
    }

    public final l1 a(String str) {
        l1 l1Var;
        l1[] l1VarArr = this.f49468b.f49581c;
        int i12 = 0;
        if (!l1VarArr[0].f49551b) {
            int length = l1VarArr.length;
            while (true) {
                if (i12 >= length) {
                    l1Var = null;
                    break;
                }
                l1Var = l1VarArr[i12];
                if (l1Var.f49550a.f49595d.equals(str)) {
                    break;
                }
                i12++;
            }
        } else {
            l1Var = null;
            break;
        }
        if (l1Var != null) {
            return l1Var;
        }
        if (this.f49469c.f49550a.f49595d.equals(str)) {
            return this.f49469c;
        }
        return null;
    }

    public final String toString() {
        return "{" + this.f49468b.f49582d + AVFSCacheConstants.COMMA_SEP + this.f49469c + "}";
    }

    public final int a(int i12, int i13) {
        i0 i0Var = this.f49469c.f49552c;
        if (i0Var != null) {
            if (i13 == 4 && !i0Var.f49519i.endsWith(".2")) {
                return -266;
            }
            if (GlobalSettings.isAccessible(301, this.f49469c.f49552c.f49519i)) {
                return -262;
            }
            if (!TextUtils.isEmpty(this.f49470d) && !this.f49469c.f49552c.f49520j.equals(this.f49470d)) {
                if (i12 == 1) {
                    return -261;
                }
                return i12 == 2 ? -259 : -257;
            }
            q0 q0Var = this.f49468b;
            l1 l1Var = this.f49469c;
            q0Var.getClass();
            l1 l1VarA = q0Var.a(l1Var.f49552c.f49517g, true);
            if (l1VarA != null || (!q0Var.a(l1Var, true) && ((l1VarA = q0Var.a(l1Var.f49552c.f49517g, false)) != null || !q0Var.a(l1Var, false)))) {
                if (l1VarA != null) {
                    p0 p0Var = q0Var.f49582d;
                    p0Var.f49576a = l1VarA;
                    p0Var.f49577b = null;
                    return 0;
                }
                for (l1 l1Var2 : q0Var.f49579a) {
                    if (l1Var2.f49552c != null) {
                    }
                }
                if (i12 == 1) {
                    return -260;
                }
                return i12 == 2 ? -258 : -256;
            }
        }
        return 0;
    }

    public final boolean a(int i12, int i13, j0 j0Var) {
        int iA = a(i12, i13);
        if (iA != 0) {
            j0Var.a(iA, new b0(this, iA));
            if ((iA != -260 && iA != -258 && iA != -256) || this.f49468b.f49581c[0].f49551b) {
                this.f49469c.b(this.f49467a);
            }
        }
        return iA == 0;
    }

    public final boolean a() {
        p0 p0Var = this.f49468b.f49582d;
        l1 l1Var = p0Var.f49576a;
        if (l1Var == null || l1Var.f49552c == null) {
            return false;
        }
        l1 l1Var2 = p0Var.f49577b;
        return (l1Var2 == null || l1Var2.f49552c != null) && this.f49469c.f49552c != null;
    }
}
