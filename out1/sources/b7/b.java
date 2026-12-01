package b7;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.util.Pair;
import com.airbnb.lottie.d;
import com.airbnb.lottie.n;
import com.airbnb.lottie.network.FileExtension;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import d7.e;
import d7.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final a f4491b;

    public b(Context context, String str, @Nullable String str2) {
        Context applicationContext = context.getApplicationContext();
        this.f4490a = str;
        if (str2 == null) {
            this.f4491b = null;
        } else {
            this.f4491b = new a(applicationContext);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static n<d> b(Context context, String str, @Nullable String str2) {
        Pair pair;
        n<d> nVarC;
        b bVar = new b(context, str, str2);
        String str3 = bVar.f4490a;
        d dVar = null;
        a aVar = bVar.f4491b;
        if (aVar != null) {
            try {
                File fileB = aVar.b();
                FileExtension fileExtension = FileExtension.JSON;
                File file = new File(fileB, a.a(str3, fileExtension, false));
                if (!file.exists()) {
                    file = new File(aVar.b(), a.a(str3, FileExtension.ZIP, false));
                    if (!file.exists()) {
                        file = null;
                    }
                }
                if (file == null) {
                    pair = null;
                } else {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    if (file.getAbsolutePath().endsWith(".zip")) {
                        fileExtension = FileExtension.ZIP;
                    }
                    file.getAbsolutePath();
                    e.a();
                    pair = new Pair(fileExtension, fileInputStream);
                }
            } catch (FileNotFoundException unused) {
            }
            if (pair != null) {
                FileExtension fileExtension2 = (FileExtension) pair.f1868a;
                InputStream inputStream = (InputStream) pair.f1869b;
                if (fileExtension2 == FileExtension.ZIP) {
                    ZipInputStream zipInputStream = new ZipInputStream(inputStream);
                    try {
                        nVarC = com.airbnb.lottie.e.f(zipInputStream, str3);
                        i.b(zipInputStream);
                    } catch (Throwable th2) {
                        i.b(zipInputStream);
                        throw th2;
                    }
                } else {
                    nVarC = com.airbnb.lottie.e.c(inputStream, str3);
                }
                d dVar2 = nVarC.f6518a;
                if (dVar2 != null) {
                    dVar = dVar2;
                }
            }
        }
        if (dVar != null) {
            return new n<>(dVar);
        }
        e.a();
        try {
            return bVar.a();
        } catch (IOException e10) {
            return new n<>((Throwable) e10);
        }
    }

    public static String c(HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                        sb2.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th2;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    @WorkerThread
    public final n<d> a() throws IOException {
        e.a();
        String str = this.f4490a;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null && httpURLConnection.getResponseCode() == 200) {
                n<d> nVarD = d(httpURLConnection);
                e.a();
                return nVarD;
            }
            return new n<>((Throwable) new IllegalArgumentException("Unable to fetch " + str + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + c(httpURLConnection)));
        } catch (Exception e10) {
            return new n<>((Throwable) e10);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    @Nullable
    public final n<d> d(HttpURLConnection httpURLConnection) throws IOException {
        FileExtension fileExtension;
        n<d> nVarC;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = "application/json";
        }
        boolean zContains = contentType.contains("application/zip");
        a aVar = this.f4491b;
        String str = this.f4490a;
        if (zContains) {
            e.a();
            fileExtension = FileExtension.ZIP;
            if (aVar == null) {
                ZipInputStream zipInputStream = new ZipInputStream(httpURLConnection.getInputStream());
                try {
                    nVarC = com.airbnb.lottie.e.f(zipInputStream, null);
                    i.b(zipInputStream);
                } catch (Throwable th2) {
                    i.b(zipInputStream);
                    throw th2;
                }
            } else {
                ZipInputStream zipInputStream2 = new ZipInputStream(new FileInputStream(aVar.c(str, httpURLConnection.getInputStream(), fileExtension)));
                try {
                    nVarC = com.airbnb.lottie.e.f(zipInputStream2, str);
                    i.b(zipInputStream2);
                } catch (Throwable th3) {
                    i.b(zipInputStream2);
                    throw th3;
                }
            }
        } else {
            e.a();
            fileExtension = FileExtension.JSON;
            nVarC = aVar == null ? com.airbnb.lottie.e.c(httpURLConnection.getInputStream(), null) : com.airbnb.lottie.e.c(new FileInputStream(new File(aVar.c(str, httpURLConnection.getInputStream(), fileExtension).getAbsolutePath())), str);
        }
        if (aVar != null && nVarC.f6518a != null) {
            File file = new File(aVar.b(), a.a(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", CodeInputView.EMPTY_TEXT));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            e.a();
            if (!zRenameTo) {
                e.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return nVarC;
    }
}
