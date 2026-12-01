package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.GlobalSettings;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l1 {
    public static final /* synthetic */ boolean d = true;
    public final r1 a;
    public final boolean b;
    public i0 c;

    public l1(r1 r1Var) {
        this.a = r1Var;
        this.b = false;
    }

    public static l1 a(int i) {
        String str;
        int i2;
        r1 r1Var;
        if (c(i)) {
            r1Var = s1.a[i];
            i2 = i;
        } else if (i == 100) {
            i2 = i;
            r1Var = new r1("U4Lite", i2, 0, "U4Lite", "");
        } else {
            String str2 = s1.a[1].e;
            String strSubstring = str2.substring(0, str2.lastIndexOf(47));
            if (i == 101) {
                str = "U4PatchOnBase";
            } else if (i == 102) {
                str = "U4Patch1OnBase";
            } else if (i != 108) {
                str = i != 109 ? "U4Unknown" : "U4PatchOnLite";
            } else {
                str = "U4Patch1OnLite";
            }
            i2 = i;
            r1Var = new r1(str, i, 1, b(i), strSubstring);
        }
        if (c(i2)) {
            return new l1(r1Var, null, false);
        }
        if (i2 != 100) {
            return new l1(r1Var);
        }
        i0 i0Var = new i0(r1Var);
        i0Var.c = null;
        if (d) {
            return new l1(r1Var, i0Var, true);
        }
        throw new AssertionError();
    }

    public static String b(int i) {
        String str;
        if (c(i)) {
            return s1.a[i].d;
        }
        if (i == 101) {
            str = "U4Patch${ARCH}1";
        } else if (i == 102) {
            str = "U4Patch${ARCH}3";
        } else if (i != 108) {
            str = i != 109 ? "Unknown" : "U4Patch${ARCH}0";
        } else {
            str = "U4Patch${ARCH}2";
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("${NAME}", "").replace("${ARCH}", EnvInfo.is64Bit() ? "Arm64" : "Arm32");
    }

    public static boolean c(int i) {
        int[] iArr = {1, 2};
        for (int i2 = 0; i2 < 2; i2++) {
            if (iArr[i2] == i) {
                return true;
            }
        }
        int[] iArr2 = {3, 4};
        for (int i3 = 0; i3 < 2; i3++) {
            if (iArr2[i3] == i) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.a);
        if (this.c != null) {
            sb.append('(');
            i0 i0Var = this.c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i0Var.i);
            sb2.append(".");
            sb2.append(TextUtils.isEmpty(i0Var.k) ? i0Var.j : i0Var.k);
            sb.append(sb2.toString());
            if (this.c.c != null) {
                sb.append((char) 8595);
            }
            sb.append(')');
        }
        return sb.toString();
    }

    public l1(r1 r1Var, i0 i0Var, boolean z) {
        this.a = r1Var;
        this.b = z;
        this.c = i0Var;
    }

    public final void b(String str) {
        File file;
        if (this.a.b == 100) {
            return;
        }
        if (this.c != null) {
            n0.a(str, "删除文件及信息 %s", this);
        }
        r1 r1Var = this.a;
        try {
            if (r1Var.b == 99) {
                i0 i0Var = this.c;
                if (i0Var != null && (file = i0Var.c) != null) {
                    i0Var.c = null;
                    file.delete();
                }
                this.c = null;
            }
            Class cls = i1.a;
            if (!TextUtils.isEmpty(r1Var.d)) {
                e1.a.invoke(null, r1Var.d, null, null);
                e1.b.invoke(null, r1Var.d);
            }
        } catch (Throwable unused) {
        }
        this.c = null;
    }

    public final int a(String str, i0 i0Var, j0 j0Var) {
        int iA;
        int i = 2;
        if (!d && !this.a.d.equals(i0Var.e)) {
            throw new AssertionError("want " + this.a.d + ", got: " + i0Var.e);
        }
        i0 i0Var2 = this.c;
        if (i0Var2 == null || !i0Var2.equals(i0Var)) {
            i0 i0Var3 = this.c;
            if (i0Var3 == null) {
                this.c = i0Var;
                i = 1;
            } else {
                n0.a(str, "FileInfo changed: %s <- %s", i0Var, i0Var3);
                this.c.a(i0Var);
            }
        } else {
            i = 0;
        }
        File file = this.c.c;
        if (file == null || !file.exists()) {
            r1 r1Var = this.a;
            g1 g1VarA = i1.a(r1Var.e, r1Var.d);
            if (g1VarA != null && !TextUtils.isEmpty(g1VarA.a) && (iA = a(g1VarA)) != -9) {
                if (j0Var == null) {
                    return -1;
                }
                j0Var.a(iA, new v(this.a, i0Var));
                return -1;
            }
        }
        return i;
    }

    public final boolean a() {
        i0 i0Var = this.c;
        return (i0Var == null || i0Var.c == null) ? false : true;
    }

    public final int a(g1 g1Var) {
        if (!d && this.c.c != null) {
            throw new AssertionError("fpath: " + this.c.c);
        }
        if (g1Var == null || TextUtils.isEmpty(g1Var.a)) {
            return -6;
        }
        if (!new File(g1Var.a).exists()) {
            return -401;
        }
        r1 r1Var = this.a;
        if (!i0.l && TextUtils.isEmpty(g1Var.a)) {
            throw new AssertionError();
        }
        File file = new File(g1Var.a);
        i0 i0Var = new i0(r1Var, !TextUtils.isEmpty(g1Var.b) ? g1Var.b : file.getName(), g1Var.c);
        i0Var.c = file;
        if (!this.c.b().equals(i0Var.b())) {
            return -251;
        }
        this.c.a(i0Var);
        if (this.a.f == -1) {
            return -9;
        }
        String absolutePath = this.c.c.getAbsolutePath();
        if (GlobalSettings.get(this.a.f, "").equals(absolutePath)) {
            return -9;
        }
        GlobalSettings.set(this.a.f, absolutePath);
        return -9;
    }

    public final void a(String str) {
        File file;
        if (this.a.b == 100) {
            return;
        }
        i0 i0Var = this.c;
        if (i0Var != null && i0Var.c != null) {
            n0.a(str, "删除文件 %s", this);
        }
        r1 r1Var = this.a;
        if (r1Var.b == 99) {
            i0 i0Var2 = this.c;
            if (i0Var2 == null || (file = i0Var2.c) == null) {
                return;
            }
            try {
                i0Var2.c = null;
                file.delete();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        Class cls = i1.a;
        try {
            if (!TextUtils.isEmpty(r1Var.d)) {
                e1.a.invoke(null, r1Var.d, null, null);
            }
        } catch (Throwable unused2) {
        }
        i0 i0Var3 = this.c;
        if (i0Var3 != null) {
            i0Var3.c = null;
        }
    }
}
