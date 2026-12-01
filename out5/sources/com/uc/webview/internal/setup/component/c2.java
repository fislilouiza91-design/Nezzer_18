package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.UCBuildFlags;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c2 {
    public static final /* synthetic */ boolean i = true;
    public final q0 b;
    public final l1 c;
    public int e;
    public final String f;
    public boolean g;
    public y h;
    public final String a = "U4Patch:B";
    public final String d = UCBuildFlags.BUILD_TIMESTAMP;

    public c2(q0 q0Var, l1 l1Var, String str) {
        this.b = q0Var;
        this.c = l1Var;
        this.f = str;
        int i2 = q0Var.c[0].a.b;
        if (i2 == 100) {
            this.e = 0;
        } else if (i2 != 99) {
            this.e = 1;
        } else {
            this.e = 3;
        }
    }

    public final l1 a(String str) {
        l1 l1Var;
        l1[] l1VarArr = this.b.c;
        int i2 = 0;
        if (!l1VarArr[0].b) {
            int length = l1VarArr.length;
            while (true) {
                if (i2 >= length) {
                    l1Var = null;
                    break;
                }
                l1Var = l1VarArr[i2];
                if (l1Var.a.d.equals(str)) {
                    break;
                }
                i2++;
            }
        } else {
            l1Var = null;
            break;
        }
        if (l1Var != null) {
            return l1Var;
        }
        if (this.c.a.d.equals(str)) {
            return this.c;
        }
        return null;
    }

    public final String toString() {
        return "{" + this.b.d + ", " + this.c + "}";
    }

    public final int a(int i2, int i3) {
        i0 i0Var = this.c.c;
        if (i0Var != null) {
            if (i3 == 4 && !i0Var.i.endsWith(".2")) {
                return -266;
            }
            if (GlobalSettings.isAccessible(MsgSubType.addBlackList, this.c.c.i)) {
                return -262;
            }
            if (!TextUtils.isEmpty(this.d) && !this.c.c.j.equals(this.d)) {
                if (i2 == 1) {
                    return -261;
                }
                return i2 == 2 ? -259 : -257;
            }
            q0 q0Var = this.b;
            l1 l1Var = this.c;
            q0Var.getClass();
            l1 l1VarA = q0Var.a(l1Var.c.g, true);
            if (l1VarA != null || (!q0Var.a(l1Var, true) && ((l1VarA = q0Var.a(l1Var.c.g, false)) != null || !q0Var.a(l1Var, false)))) {
                if (l1VarA != null) {
                    p0 p0Var = q0Var.d;
                    p0Var.a = l1VarA;
                    p0Var.b = null;
                    return 0;
                }
                for (l1 l1Var2 : q0Var.a) {
                    if (l1Var2.c != null) {
                    }
                }
                if (i2 == 1) {
                    return -260;
                }
                return i2 == 2 ? -258 : -256;
            }
        }
        return 0;
    }

    public final boolean a(int i2, int i3, j0 j0Var) {
        int iA = a(i2, i3);
        if (iA != 0) {
            j0Var.a(iA, new b0(this, iA));
            if ((iA != -260 && iA != -258 && iA != -256) || this.b.c[0].b) {
                this.c.b(this.a);
            }
        }
        return iA == 0;
    }

    public final boolean a() {
        p0 p0Var = this.b.d;
        l1 l1Var = p0Var.a;
        if (l1Var == null || l1Var.c == null) {
            return false;
        }
        l1 l1Var2 = p0Var.b;
        return (l1Var2 == null || l1Var2.c != null) && this.c.c != null;
    }
}
