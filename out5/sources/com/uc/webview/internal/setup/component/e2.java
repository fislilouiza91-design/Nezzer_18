package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.base.cyclone.BSPatch;
import com.uc.webview.base.cyclone.BSPatchResult;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.export.extension.ICoreVersion;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e2 implements p1 {
    public final /* synthetic */ i2 a;

    public e2(i2 i2Var) {
        this.a = i2Var;
    }

    @Override // com.uc.webview.internal.setup.component.p1
    public final void a(HashSet hashSet) {
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0247  */
    /* JADX WARN: Code duplicated, block: B:82:0x0255  */
    /* JADX WARN: Code duplicated, block: B:83:0x025b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x025d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0261  */
    /* JADX WARN: Code duplicated, block: B:88:0x0278  */
    /* JADX WARN: Code duplicated, block: B:90:0x0288  */
    /* JADX WARN: Code duplicated, block: B:93:0x029a  */
    /* JADX WARN: Code duplicated, block: B:96:0x02a1  */
    @Override // com.uc.webview.internal.setup.component.p1
    public final void a(boolean z, Set set) {
        o0 o0Var;
        int i;
        int iErrCode;
        int i2;
        int i3;
        String str;
        l1 l1Var;
        l1 l1Var2;
        i2 i2Var = this.a;
        j0 j0Var = i2Var.c;
        ICoreVersion iCoreVersionA = null;
        d0 d0Var = new d0(i2Var.j, -100000, -100000, null);
        d0Var.a[4] = Long.toString(z ? 1L : 0L);
        j0Var.a(BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB, d0Var);
        if (i2Var.j.a(3, i2Var.f, i2Var.c)) {
            c2 c2Var = i2Var.j;
            j0 j0Var2 = i2Var.c;
            com.uc.webview.internal.setup.n1 n1Var = i2Var.e;
            i0 i0Var = c2Var.c.c;
            n1Var.getClass();
            File file = new File(PathUtils.a(EnvInfo.getContext()), String.valueOf(i0Var.b().hashCode()).replace('-', '_'));
            p0 p0Var = c2Var.b.d;
            if (p0Var.b == null) {
                o0Var = new o0(p0Var.a.c.c.getAbsolutePath());
            } else {
                String absolutePath = p0Var.a.c.c.getAbsolutePath();
                String absolutePath2 = p0Var.b.c.c.getAbsolutePath();
                i0 i0Var2 = p0Var.b.c;
                String str2 = b.a;
                o0Var = new o0(absolutePath, absolutePath2, new File(new File(PathUtils.getDirRoot(EnvInfo.getContext()), ".u4patch"), b.a + "-" + i0Var2.i + "-" + i0Var2.j).getAbsolutePath());
            }
            String absolutePath3 = c2Var.c.c.c.getAbsolutePath();
            if (file.exists()) {
                com.uc.webview.base.io.h.a(c2Var.a, file, false, (ArrayList) null);
            }
            if (c2Var.h == null) {
                c2Var.h = new y(c2Var);
            }
            j0Var2.a(BSError.BSDIFF_PATCH_OPEN_DIR_FAILED, c2Var.h);
            if (!c2Var.g) {
                i = -7;
                BSPatchResult bSPatchResultPatch = BSPatch.patch(o0Var.a, o0Var.b, absolutePath3, file.getAbsolutePath(), c2Var.f, o0Var.c);
                if (c2Var.h == null) {
                    c2Var.h = new y(c2Var);
                }
                y yVar = c2Var.h;
                yVar.getClass();
                yVar.a[4] = Long.toString(System.currentTimeMillis() - yVar.f);
                i0 i0Var3 = yVar.b.c.c;
                if (i0Var3 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i0Var3.i);
                    sb.append(".");
                    sb.append(TextUtils.isEmpty(i0Var3.k) ? i0Var3.j : i0Var3.k);
                    yVar.a[5] = sb.toString();
                }
                int i4 = bSPatchResultPatch.res;
                if (!bSPatchResultPatch.success()) {
                    iErrCode = bSPatchResultPatch.ec;
                    if (iErrCode == -123) {
                        iCoreVersionA = null;
                        i2 = i4;
                        i3 = -270;
                    } else {
                        iCoreVersionA = null;
                        i2 = i4;
                        i3 = -271;
                    }
                } else if (c2Var.g) {
                    i2 = i4;
                    iErrCode = 0;
                } else {
                    j0Var2.a(BSError.BSDIFF_PATCH_FILE_NOT_EXISTS, new t(file.getName(), null));
                    try {
                        i0 i0Var4 = c2Var.c.c;
                        String str3 = i0Var4.i;
                        TextUtils.isEmpty(i0Var4.k);
                        try {
                            iCoreVersionA = com.uc.webview.internal.setup.o1.a(file.getAbsolutePath());
                            if (iCoreVersionA == null) {
                                th = null;
                                if (th == null) {
                                    th = new Throwable();
                                }
                                if (!(th instanceof UCKnownException)) {
                                    throw new UCKnownException(ErrorCode.INIT_CORE_ENGINE_FAILED, "checkU4Compatible", th);
                                }
                                throw ((UCKnownException) th);
                            }
                            try {
                                if (o0Var.c != null) {
                                    File file2 = new File(o0Var.c);
                                    if (file2.exists()) {
                                        String str4 = b.a;
                                        try {
                                            com.uc.webview.base.w.a().a(b.a, file2.getName()).a();
                                            if (file2.isDirectory()) {
                                                new File(file2, Long.toString(k2.a(file2))).createNewFile();
                                            }
                                        } catch (Throwable unused) {
                                        }
                                        p0 p0Var2 = c2Var.b.d;
                                        String str5 = c2Var.a;
                                        l1 l1Var3 = p0Var2.a;
                                        if (l1Var3 != null) {
                                            l1Var3.a(str5);
                                        }
                                        l1 l1Var4 = p0Var2.b;
                                        if (l1Var4 != null) {
                                            l1Var4.a(str5);
                                        }
                                        j0Var2.a(BSError.BSDIFF_PATCH_FILE_DEC_FAILED);
                                    } else {
                                        j0Var2.a(BSError.BSDIFF_PATCH_UNZIP_FAILED);
                                    }
                                }
                                i2 = i4;
                                iErrCode = 0;
                                i3 = BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM;
                            } catch (UCKnownException e) {
                                e = e;
                                iErrCode = e.errCode();
                                i2 = i4;
                                i3 = -272;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (UCKnownException e2) {
                        e = e2;
                        iCoreVersionA = null;
                    }
                }
                if (c2Var.g) {
                    j0Var2.a(i, new d0(c2Var, i2, iErrCode, file));
                    if (file.exists()) {
                        com.uc.webview.base.io.h.a(c2Var.a, file, false, (ArrayList) null);
                        return;
                    }
                    return;
                }
                if (i3 == -143) {
                    if (c2Var.h == null) {
                        c2Var.h = new y(c2Var);
                    }
                    j0Var2.a(BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM, c2Var.h);
                    j0Var2.a(iCoreVersionA);
                    c2Var.c.a(c2Var.a);
                    return;
                }
                j0Var2.a(BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED, new d0(c2Var, i2, iErrCode, file));
                if (file.exists()) {
                    com.uc.webview.base.io.h.a(c2Var.a, file, false, (ArrayList) null);
                }
                j0Var2.a(i3, i2, iErrCode);
                p0 p0Var3 = c2Var.b.d;
                str = c2Var.a;
                l1Var = p0Var3.a;
                if (l1Var != null) {
                    l1Var.b(str);
                }
                l1Var2 = p0Var3.b;
                if (l1Var2 != null) {
                    l1Var2.b(str);
                }
                c2Var.c.b(c2Var.a);
            }
            i = -7;
            iErrCode = 0;
            i2 = -1;
            i3 = -7;
            if (c2Var.g) {
                j0Var2.a(i, new d0(c2Var, i2, iErrCode, file));
                if (file.exists()) {
                    com.uc.webview.base.io.h.a(c2Var.a, file, false, (ArrayList) null);
                    return;
                }
                return;
            }
            if (i3 == -143) {
                if (c2Var.h == null) {
                    c2Var.h = new y(c2Var);
                }
                j0Var2.a(BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM, c2Var.h);
                j0Var2.a(iCoreVersionA);
                c2Var.c.a(c2Var.a);
                return;
            }
            j0Var2.a(BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED, new d0(c2Var, i2, iErrCode, file));
            if (file.exists()) {
                com.uc.webview.base.io.h.a(c2Var.a, file, false, (ArrayList) null);
            }
            j0Var2.a(i3, i2, iErrCode);
            p0 p0Var4 = c2Var.b.d;
            str = c2Var.a;
            l1Var = p0Var4.a;
            if (l1Var != null) {
                l1Var.b(str);
            }
            l1Var2 = p0Var4.b;
            if (l1Var2 != null) {
                l1Var2.b(str);
            }
            c2Var.c.b(c2Var.a);
        }
    }

    @Override // com.uc.webview.internal.setup.component.p1
    public final void a(int i, v vVar) {
        this.a.c.a(i, vVar);
        if (i == -406) {
            this.a.c.a(-149, vVar);
        }
    }
}
