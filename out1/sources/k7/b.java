package k7;

import android.opengl.GLSurfaceView;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f14373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f14374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f14375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f14377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f14378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f14379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f14382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ViewGroup f14383n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f14384o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f14385p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14386q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f14387r;

    public class a extends GLSurfaceView {
    }

    public static long c() {
        long j10;
        try {
            File file = new File("/sys/devices/platform/gpusysfs/gpu_max_clock");
            if (!file.exists()) {
                file = new File("/sys/devices/platform/gpusysfs/max_freq");
            }
            if (file.exists()) {
                FileReader fileReader = new FileReader(file);
                String line = new BufferedReader(fileReader).readLine();
                if (line != null) {
                    j10 = Long.parseLong(line);
                    if (j10 > 0) {
                        try {
                            j10 = (j10 / 1000) / 1000;
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    j10 = 0;
                }
                fileReader.close();
                if (j10 > 0) {
                    return j10;
                }
            } else {
                j10 = 0;
            }
            File file2 = new File("/sys/class/devfreq/");
            if (file2.exists() && file2.isDirectory()) {
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles == null) {
                    return 0L;
                }
                for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
                    if (fileArrListFiles[i10].getName().contains("kgsl")) {
                        File file3 = new File(fileArrListFiles[i10].getAbsolutePath() + "/max_freq");
                        if (!file3.exists()) {
                            file3 = new File(fileArrListFiles[i10].getAbsolutePath() + "/max_gpuclk");
                        }
                        if (!file3.exists()) {
                            break;
                        }
                        FileReader fileReader2 = new FileReader(file3);
                        String line2 = new BufferedReader(fileReader2).readLine();
                        if (line2 != null) {
                            j10 = Long.parseLong(line2);
                            if (j10 > 0) {
                                j10 = (j10 / 1000) / 1000;
                            }
                        }
                        fileReader2.close();
                        break;
                    }
                }
            }
        } catch (Exception unused2) {
            j10 = 0;
        }
        return j10 == 0 ? d("/sys/devices/") : j10;
    }

    public static long d(String str) {
        long jD;
        long j10 = 0;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    return 0L;
                }
                jD = 0;
                for (File file2 : fileArrListFiles) {
                    try {
                        if (file2 != null && file2.getName().contains("kgsl") && file2.isDirectory()) {
                            jD = d(file2.getAbsolutePath());
                            if (jD > 0) {
                                return jD;
                            }
                        }
                    } catch (Exception unused) {
                        return jD;
                    }
                }
            } else {
                jD = 0;
            }
            File file3 = new File(str + "/max_freq");
            if (!file3.exists()) {
                file3 = new File(str + "/max_gpuclk");
            }
            if (!file3.exists()) {
                return jD;
            }
            FileReader fileReader = new FileReader(file3);
            String line = new BufferedReader(fileReader).readLine();
            if (line != null) {
                long j11 = Long.parseLong(line);
                if (j11 > 0) {
                    try {
                        jD = (j11 / 1000) / 1000;
                        j10 = jD;
                    } catch (Exception unused2) {
                        return j11;
                    }
                } else {
                    j10 = j11;
                }
            } else {
                j10 = jD;
            }
            fileReader.close();
            return j10;
        } catch (Exception unused3) {
            return j10;
        }
    }

    public final String a() {
        String strSubstring;
        String str = "UnKnown";
        if (!TextUtils.isEmpty(this.f14379j)) {
            return this.f14379j;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            String line = bufferedReader.readLine();
            while (true) {
                if (line == null) {
                    strSubstring = "UnKnown";
                    break;
                }
                if (line.contains("AArch") || line.contains("ARM") || line.contains("Intel(R)") || line.contains("model name")) {
                    int iIndexOf = line.indexOf(": ");
                    if (iIndexOf >= 0) {
                        line = line.substring(iIndexOf + 2);
                        int iIndexOf2 = !line.contains("Intel(R)") ? line.indexOf(32) : line.lastIndexOf(41) + 1;
                        if (iIndexOf2 > 0) {
                            strSubstring = line.substring(0, iIndexOf2);
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    line = bufferedReader.readLine();
                }
            }
            bufferedReader.close();
            str = strSubstring;
        } catch (Exception unused) {
        }
        this.f14379j = str;
        return str;
    }

    public final int b() {
        if (this.f14372c == 0) {
            this.f14372c = Runtime.getRuntime().availableProcessors();
        }
        return this.f14372c;
    }

    public final int e() {
        d dVar = this.f14387r;
        if (dVar.f14396e == 0) {
            dVar.a(this);
        }
        return dVar.f14396e;
    }

    public final void f() {
        if (this.f14386q || this.f14376g == null || !l7.d.a()) {
            return;
        }
        this.f14386q = true;
        File file = new File(this.f14385p);
        if (file.exists()) {
            file.delete();
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
                    try {
                        bufferedWriter2.write(this.f14370a);
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(this.f14371b);
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f14372c));
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f14373d));
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f14374e));
                        bufferedWriter2.newLine();
                        StringBuilder sb2 = new StringBuilder(50);
                        float[] fArr = this.f14375f;
                        if (fArr != null && fArr.length > 0) {
                            int i10 = 0;
                            while (true) {
                                float[] fArr2 = this.f14375f;
                                if (i10 >= fArr2.length) {
                                    break;
                                }
                                sb2.append(fArr2[i10]);
                                if (i10 < this.f14375f.length - 1) {
                                    sb2.append(',');
                                }
                                i10++;
                            }
                        }
                        bufferedWriter2.write(sb2.toString());
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(this.f14376g);
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(this.f14377h);
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f14378i));
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f14379j));
                        bufferedWriter2.newLine();
                        bufferedWriter2.flush();
                        bufferedWriter2.close();
                    } catch (Exception e10) {
                        e = e10;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        this.f14386q = false;
                        if (bufferedWriter != null) {
                            bufferedWriter.flush();
                            bufferedWriter.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.flush();
                                bufferedWriter.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k7.b$b, reason: collision with other inner class name */
    public class C0150b implements GLSurfaceView.Renderer {
        public C0150b() {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            b bVar = b.this;
            try {
                bVar.f14376g = gl10.glGetString(7937);
                bVar.f14377h = gl10.glGetString(7936);
                bVar.f14384o = null;
                bVar.f14383n = null;
                try {
                    bVar.f14378i = b.c();
                } catch (Throwable unused) {
                }
                bVar.f14387r.a(bVar);
            } catch (Throwable unused2) {
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        }
    }
}
