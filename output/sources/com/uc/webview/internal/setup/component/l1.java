package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.ju.track.impl.TrackImpl;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.GlobalSettings;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ boolean f49549d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f49550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f49551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i0 f49552c;

    public l1(r1 r1Var) {
        this.f49550a = r1Var;
        this.f49551b = false;
    }

    public static l1 a(int i12) {
        String str;
        int i13;
        r1 r1Var;
        if (c(i12)) {
            r1Var = s1.f49600a[i12];
            i13 = i12;
        } else if (i12 == 100) {
            i13 = i12;
            r1Var = new r1("U4Lite", i13, 0, "U4Lite", "");
        } else {
            String str2 = s1.f49600a[1].f49596e;
            String strSubstring = str2.substring(0, str2.lastIndexOf(47));
            if (i12 == 101) {
                str = "U4PatchOnBase";
            } else if (i12 == 102) {
                str = "U4Patch1OnBase";
            } else if (i12 != 108) {
                str = i12 != 109 ? "U4Unknown" : "U4PatchOnLite";
            } else {
                str = "U4Patch1OnLite";
            }
            i13 = i12;
            r1Var = new r1(str, i12, 1, b(i12), strSubstring);
        }
        if (c(i13)) {
            return new l1(r1Var, null, false);
        }
        if (i13 != 100) {
            return new l1(r1Var);
        }
        i0 i0Var = new i0(r1Var);
        i0Var.f49513c = null;
        if (f49549d) {
            return new l1(r1Var, i0Var, true);
        }
        throw new AssertionError();
    }

    public static String b(int i12) {
        String str;
        if (c(i12)) {
            return s1.f49600a[i12].f49595d;
        }
        if (i12 == 101) {
            str = "U4Patch${ARCH}1";
        } else if (i12 == 102) {
            str = "U4Patch${ARCH}3";
        } else if (i12 != 108) {
            str = i12 != 109 ? "Unknown" : "U4Patch${ARCH}0";
        } else {
            str = "U4Patch${ARCH}2";
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("${NAME}", "").replace("${ARCH}", EnvInfo.is64Bit() ? "Arm64" : "Arm32");
    }

    public static boolean c(int i12) {
        int[] iArr = {1, 2};
        for (int i13 = 0; i13 < 2; i13++) {
            if (iArr[i13] == i12) {
                return true;
            }
        }
        int[] iArr2 = {3, 4};
        for (int i14 = 0; i14 < 2; i14++) {
            if (iArr2[i14] == i12) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f49550a.f49592a);
        if (this.f49552c != null) {
            sb2.append('(');
            i0 i0Var = this.f49552c;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i0Var.f49519i);
            sb3.append(TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
            sb3.append(TextUtils.isEmpty(i0Var.f49521k) ? i0Var.f49520j : i0Var.f49521k);
            sb2.append(sb3.toString());
            if (this.f49552c.f49513c != null) {
                sb2.append((char) 8595);
            }
            sb2.append(')');
        }
        return sb2.toString();
    }

    public l1(r1 r1Var, i0 i0Var, boolean z12) {
        this.f49550a = r1Var;
        this.f49551b = z12;
        this.f49552c = i0Var;
    }

    public final void b(String str) {
        File file;
        if (this.f49550a.f49593b == 100) {
            return;
        }
        if (this.f49552c != null) {
            n0.a(str, "删除文件及信息 %s", this);
        }
        r1 r1Var = this.f49550a;
        try {
            if (r1Var.f49593b == 99) {
                i0 i0Var = this.f49552c;
                if (i0Var != null && (file = i0Var.f49513c) != null) {
                    i0Var.f49513c = null;
                    file.delete();
                }
                this.f49552c = null;
            }
            Class cls = i1.f49522a;
            if (!TextUtils.isEmpty(r1Var.f49595d)) {
                e1.f49483a.invoke(null, r1Var.f49595d, null, null);
                e1.f49484b.invoke(null, r1Var.f49595d);
            }
        } catch (Throwable unused) {
        }
        this.f49552c = null;
    }

    public final int a(String str, i0 i0Var, j0 j0Var) {
        int iA;
        int i12 = 2;
        if (!f49549d && !this.f49550a.f49595d.equals(i0Var.f49515e)) {
            throw new AssertionError("want " + this.f49550a.f49595d + ", got: " + i0Var.f49515e);
        }
        i0 i0Var2 = this.f49552c;
        if (i0Var2 == null || !i0Var2.equals(i0Var)) {
            i0 i0Var3 = this.f49552c;
            if (i0Var3 == null) {
                this.f49552c = i0Var;
                i12 = 1;
            } else {
                n0.a(str, "FileInfo changed: %s <- %s", i0Var, i0Var3);
                this.f49552c.a(i0Var);
            }
        } else {
            i12 = 0;
        }
        File file = this.f49552c.f49513c;
        if (file == null || !file.exists()) {
            r1 r1Var = this.f49550a;
            g1 g1VarA = i1.a(r1Var.f49596e, r1Var.f49595d);
            if (g1VarA != null && !TextUtils.isEmpty(g1VarA.f49503a) && (iA = a(g1VarA)) != -9) {
                if (j0Var == null) {
                    return -1;
                }
                j0Var.a(iA, new v(this.f49550a, i0Var));
                return -1;
            }
        }
        return i12;
    }

    public final boolean a() {
        i0 i0Var = this.f49552c;
        return (i0Var == null || i0Var.f49513c == null) ? false : true;
    }

    public final int a(g1 g1Var) {
        if (!f49549d && this.f49552c.f49513c != null) {
            throw new AssertionError("fpath: " + this.f49552c.f49513c);
        }
        if (g1Var == null || TextUtils.isEmpty(g1Var.f49503a)) {
            return -6;
        }
        if (!new File(g1Var.f49503a).exists()) {
            return -401;
        }
        r1 r1Var = this.f49550a;
        if (!i0.f49510l && TextUtils.isEmpty(g1Var.f49503a)) {
            throw new AssertionError();
        }
        File file = new File(g1Var.f49503a);
        i0 i0Var = new i0(r1Var, !TextUtils.isEmpty(g1Var.f49504b) ? g1Var.f49504b : file.getName(), g1Var.f49505c);
        i0Var.f49513c = file;
        if (!this.f49552c.b().equals(i0Var.b())) {
            return -251;
        }
        this.f49552c.a(i0Var);
        if (this.f49550a.f49597f == -1) {
            return -9;
        }
        String absolutePath = this.f49552c.f49513c.getAbsolutePath();
        if (GlobalSettings.get(this.f49550a.f49597f, "").equals(absolutePath)) {
            return -9;
        }
        GlobalSettings.set(this.f49550a.f49597f, absolutePath);
        return -9;
    }

    public final void a(String str) {
        File file;
        if (this.f49550a.f49593b == 100) {
            return;
        }
        i0 i0Var = this.f49552c;
        if (i0Var != null && i0Var.f49513c != null) {
            n0.a(str, "删除文件 %s", this);
        }
        r1 r1Var = this.f49550a;
        if (r1Var.f49593b == 99) {
            i0 i0Var2 = this.f49552c;
            if (i0Var2 == null || (file = i0Var2.f49513c) == null) {
                return;
            }
            try {
                i0Var2.f49513c = null;
                file.delete();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        Class cls = i1.f49522a;
        try {
            if (!TextUtils.isEmpty(r1Var.f49595d)) {
                e1.f49483a.invoke(null, r1Var.f49595d, null, null);
            }
        } catch (Throwable unused2) {
        }
        i0 i0Var3 = this.f49552c;
        if (i0Var3 != null) {
            i0Var3.f49513c = null;
        }
    }
}
