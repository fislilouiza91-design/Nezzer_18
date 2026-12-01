package r0;

import android.app.Application;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import aq0.a0;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import q0.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f15567b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f15568a;

    public interface a {
        boolean needDegrade();
    }

    public static String a(String str, boolean z10, boolean z11) {
        String str2;
        Application application = y.a.f16949n;
        String strB = CodeInputView.EMPTY_TEXT;
        if (application == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(y.a.f16949n.getFilesDir().getAbsolutePath());
        String str3 = File.separator;
        sb2.append(str3);
        if (z10) {
            str2 = v0.b.ZIPAPP_ROOT_TMP_DIR;
        } else {
            str2 = z11 ? v0.b.ZIPAPP_ROOT_APPS_DIR : v0.b.ZIPAPP_ROOT_ZCACHE_DIR;
        }
        sb2.append(str2);
        if (str != null) {
            strB = android.taobao.windvane.jsbridge.api.d.b(str3, str);
        }
        sb2.append(strB);
        return sb2.toString();
    }

    public static g getInstance() {
        if (f15567b == null) {
            synchronized (g.class) {
                try {
                    if (f15567b == null) {
                        f15567b = new g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15567b;
    }

    public final boolean b(String str, byte[] bArr) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            if (str == null) {
                return false;
            }
            return m0.a.c(new File(str), byteBufferWrap);
        } catch (Exception e10) {
            e10.getMessage();
            n.g();
            return false;
        }
    }

    public boolean clearAppsDir() {
        return m0.a.a(new File(a(null, false, true)), false);
    }

    public boolean clearTmpDir(String str, boolean z10) {
        return m0.a.a(new File(a(str, true, true)), z10);
    }

    public boolean clearZCacheDir() {
        return m0.a.a(new File(a(null, false, false)), false);
    }

    public boolean copyZipApp(u0.a aVar) {
        return m0.c.b(getZipRootDir(aVar, true), a(aVar.name + "/" + aVar.f16282v, false, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == aVar.getAppType()));
    }

    public boolean createZipAppInitDir() {
        Application application = y.a.f16949n;
        if (application == null) {
            return false;
        }
        File fileD = m0.c.d(application, v0.b.ZIPAPP_ROOT_APPS_DIR);
        fileD.getAbsolutePath();
        fileD.exists();
        n.a();
        if (!fileD.exists()) {
            return false;
        }
        File fileD2 = m0.c.d(y.a.f16949n, v0.b.ZIPAPP_ROOT_TMP_DIR);
        fileD2.getAbsolutePath();
        fileD2.exists();
        n.a();
        return fileD2.exists();
    }

    public boolean deleteHisZipApp(u0.a aVar) {
        String strA = a(aVar.name, false, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == aVar.getAppType());
        String str = aVar.f16282v;
        try {
            File file = new File(strA);
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    if (!file2.isDirectory()) {
                        file2.delete();
                    } else if (!str.equals(file2.getName())) {
                        m0.a.a(file2, true);
                    }
                }
                return true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return false;
    }

    public boolean deleteZipApp(u0.a aVar, boolean z10) {
        File file = new File(a(aVar.name, z10, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == aVar.getAppType()));
        if (file.exists()) {
            return m0.a.a(file, true);
        }
        return true;
    }

    public String getDownLoadPath() {
        if (y.a.f16949n == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        return y.a.f16949n.getFilesDir().getAbsolutePath() + File.separator + v0.b.ZIPAPP_DOWNLOAD__DIR;
    }

    public String getGlobalConfigPath(boolean z10) {
        return a(v0.b.H5_APPS_NAME, z10, true);
    }

    public String getNewRootDir(u0.a aVar) {
        return a(aVar.genMidPath(true), false, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == aVar.getAppType());
    }

    public String getNewZipResAbsolutePath(u0.a aVar, String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aVar.genMidPath(true));
        return a(a0.b(sb2, File.separator, str), z10, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == aVar.getAppType());
    }

    public InputStream getPreloadInputStream(String str) {
        try {
            return y.a.f16949n.getResources().getAssets().open(str);
        } catch (FileNotFoundException unused) {
            n.f();
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    public String getRootPath() {
        if (y.a.f16949n == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        return y.a.f16949n.getFilesDir().getAbsolutePath() + File.separator + v0.b.ZIPAPP_ROOT_DIR;
    }

    public String getRootPathApps() {
        if (y.a.f16949n == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        return y.a.f16949n.getFilesDir().getAbsolutePath() + File.separator + v0.b.ZIPAPP_ROOT_APPS_DIR;
    }

    public String getRootPathTmp() {
        if (y.a.f16949n == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        return y.a.f16949n.getFilesDir().getAbsolutePath() + File.separator + v0.b.ZIPAPP_ROOT_TMP_DIR;
    }

    public String getZcacheConfigPath(boolean z10) {
        return a(v0.b.H5_ZCACHE_MAP, z10, false);
    }

    public String getZipResAbsolutePath(u0.a aVar, String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aVar.genMidPath(z10));
        return a(a0.b(sb2, File.separator, str), z10, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == aVar.getAppType());
    }

    public String getZipRootDir(u0.a aVar, boolean z10) {
        return a(aVar.genMidPath(z10), z10, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == aVar.getAppType());
    }

    public String readFile(String str) {
        boolean zExists;
        if (str == null) {
            zExists = false;
        } else {
            try {
                zExists = new File(str).exists();
            } catch (Exception e10) {
                e10.getMessage();
                n.g();
                return null;
            }
        }
        if (!zExists) {
            n.f();
            return null;
        }
        byte[] bArrB = str == null ? null : m0.a.b(new File(str));
        if (bArrB != null && bArrB.length >= 1) {
            return new String(bArrB, v0.b.DEFAULT_ENCODING);
        }
        n.h();
        return null;
    }

    public String readGlobalConfig(boolean z10) {
        return readFile(getGlobalConfigPath(z10));
    }

    public String readZcacheConfig(boolean z10) {
        return readFile(getZcacheConfigPath(z10));
    }

    public String readZipAppRes(u0.a aVar, String str, boolean z10) {
        return readFile(getZipResAbsolutePath(aVar, str, z10));
    }

    public byte[] readZipAppResByte(u0.a aVar, String str, boolean z10) {
        String zipResAbsolutePath = getZipResAbsolutePath(aVar, str, z10);
        if (zipResAbsolutePath == null) {
            return null;
        }
        return m0.a.b(new File(zipResAbsolutePath));
    }

    public synchronized boolean saveGlobalConfig(byte[] bArr, boolean z10) {
        return b(getGlobalConfigPath(z10), bArr);
    }

    public boolean saveZcacheConfig(byte[] bArr, boolean z10) {
        return b(getZcacheConfigPath(z10), bArr);
    }

    public boolean saveZipAppRes(u0.a aVar, String str, byte[] bArr, boolean z10) {
        return b(getZipResAbsolutePath(aVar, str, z10), bArr);
    }

    public void setZipDegradeDecider(a aVar) {
        this.f15568a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    public String unZipToTmp(u0.a aVar, String str) throws Throwable {
        boolean zF;
        String zipRootDir = getZipRootDir(aVar, true);
        if (zipRootDir != null) {
            m0.a.a(new File(zipRootDir), true);
        }
        String strE = CodeInputView.EMPTY_TEXT;
        try {
            File file = new File(str);
            a aVar2 = this.f15568a;
            if ((aVar2 != null ? aVar2.needDegrade() : false) || y.f.f16985a.f17010x) {
                String zipRootDir2 = getZipRootDir(aVar, true);
                if (str == null || zipRootDir2 == null) {
                    zF = false;
                    if (zF) {
                        strE = "success";
                    }
                } else {
                    try {
                        zF = m0.c.f(new FileInputStream(str), zipRootDir2);
                    } catch (FileNotFoundException e10) {
                        e10.printStackTrace();
                        zF = false;
                    }
                    if (zF) {
                        strE = "success";
                    }
                }
                return strE;
            }
            file.setReadOnly();
            strE = m0.c.e(str, getZipRootDir(aVar, true));
            file.setWritable(true);
            if (file.exists()) {
                file.delete();
                n.a();
            }
        } catch (Exception e11) {
            Object[] objArr = new Object[0];
            if (n.h() && n.f4590b != null) {
                n.d("unZipToTemp", objArr);
            }
            o.getPackageMonitorInterface().commitFail("UnzipError", y.f.f16985a.f17010x ? -1 : -2, e11.getMessage(), aVar.getZipUrl());
        }
        return strE;
    }
}
