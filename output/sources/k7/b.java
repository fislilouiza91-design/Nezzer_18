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
    public String f57568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f57569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f57571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f57572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f57573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f57574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f57575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f57576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f57577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f57579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ViewGroup f57581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f57582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f57583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f57584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f57585r;

    public class a extends GLSurfaceView {
    }

    public static long c() {
        long j12;
        try {
            File file = new File("/sys/devices/platform/gpusysfs/gpu_max_clock");
            if (!file.exists()) {
                file = new File("/sys/devices/platform/gpusysfs/max_freq");
            }
            if (file.exists()) {
                FileReader fileReader = new FileReader(file);
                String line = new BufferedReader(fileReader).readLine();
                if (line != null) {
                    j12 = Long.parseLong(line);
                    if (j12 > 0) {
                        try {
                            j12 = (j12 / 1000) / 1000;
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    j12 = 0;
                }
                fileReader.close();
                if (j12 > 0) {
                    return j12;
                }
            } else {
                j12 = 0;
            }
            File file2 = new File("/sys/class/devfreq/");
            if (file2.exists() && file2.isDirectory()) {
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles == null) {
                    return 0L;
                }
                for (int i12 = 0; i12 < fileArrListFiles.length; i12++) {
                    if (fileArrListFiles[i12].getName().contains("kgsl")) {
                        File file3 = new File(fileArrListFiles[i12].getAbsolutePath() + "/max_freq");
                        if (!file3.exists()) {
                            file3 = new File(fileArrListFiles[i12].getAbsolutePath() + "/max_gpuclk");
                        }
                        if (!file3.exists()) {
                            break;
                        }
                        FileReader fileReader2 = new FileReader(file3);
                        String line2 = new BufferedReader(fileReader2).readLine();
                        if (line2 != null) {
                            j12 = Long.parseLong(line2);
                            if (j12 > 0) {
                                j12 = (j12 / 1000) / 1000;
                            }
                        }
                        fileReader2.close();
                        break;
                    }
                }
            }
        } catch (Exception unused2) {
            j12 = 0;
        }
        return j12 == 0 ? d("/sys/devices/") : j12;
    }

    public static long d(String str) {
        long jD;
        long j12 = 0;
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
                long j13 = Long.parseLong(line);
                if (j13 > 0) {
                    try {
                        jD = (j13 / 1000) / 1000;
                        j12 = jD;
                    } catch (Exception unused2) {
                        return j13;
                    }
                } else {
                    j12 = j13;
                }
            } else {
                j12 = jD;
            }
            fileReader.close();
            return j12;
        } catch (Exception unused3) {
            return j12;
        }
    }

    public final String a() {
        String strSubstring;
        String str = "UnKnown";
        if (!TextUtils.isEmpty(this.f57577j)) {
            return this.f57577j;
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
        this.f57577j = str;
        return str;
    }

    public final int b() {
        if (this.f57570c == 0) {
            this.f57570c = Runtime.getRuntime().availableProcessors();
        }
        return this.f57570c;
    }

    public final int e() {
        d dVar = this.f57585r;
        if (dVar.f57594e == 0) {
            dVar.a(this);
        }
        return dVar.f57594e;
    }

    public final void f() {
        if (this.f57584q || this.f57574g == null || !l7.d.a()) {
            return;
        }
        this.f57584q = true;
        File file = new File(this.f57583p);
        if (file.exists()) {
            file.delete();
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
                    try {
                        bufferedWriter2.write(this.f57568a);
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(this.f57569b);
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f57570c));
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f57571d));
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f57572e));
                        bufferedWriter2.newLine();
                        StringBuilder sb2 = new StringBuilder(50);
                        float[] fArr = this.f57573f;
                        if (fArr != null && fArr.length > 0) {
                            int i12 = 0;
                            while (true) {
                                float[] fArr2 = this.f57573f;
                                if (i12 >= fArr2.length) {
                                    break;
                                }
                                sb2.append(fArr2[i12]);
                                if (i12 < this.f57573f.length - 1) {
                                    sb2.append(',');
                                }
                                i12++;
                            }
                        }
                        bufferedWriter2.write(sb2.toString());
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(this.f57574g);
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(this.f57575h);
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f57576i));
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(String.valueOf(this.f57577j));
                        bufferedWriter2.newLine();
                        bufferedWriter2.flush();
                        bufferedWriter2.close();
                    } catch (Exception e12) {
                        e = e12;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        this.f57584q = false;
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
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e14) {
                    e = e14;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k7.b$b, reason: collision with other inner class name */
    public class C0676b implements GLSurfaceView.Renderer {
        public C0676b() {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            b bVar = b.this;
            try {
                bVar.f57574g = gl10.glGetString(7937);
                bVar.f57575h = gl10.glGetString(7936);
                bVar.f57582o = null;
                bVar.f57581n = null;
                try {
                    bVar.f57576i = b.c();
                } catch (Throwable unused) {
                }
                bVar.f57585r.a(bVar);
            } catch (Throwable unused2) {
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i12, int i13) {
        }
    }
}
