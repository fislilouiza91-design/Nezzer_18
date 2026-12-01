package hr1;

import android.app.Application;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.t.u.datasource.local.UpdateInfo;
import dr1.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static a c;
    public String a;
    public UpdateInfo b;

    public static a b(Application application) {
        if (c == null) {
            if (application == null) {
                application = i.g;
            }
            a aVar = new a();
            PreferenceManager.getDefaultSharedPreferences(application);
            File file = new File(application.getCacheDir().getPath(), "mtl_update.json");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            aVar.a = file.getAbsolutePath();
            c = aVar;
        }
        return c;
    }

    public static void d(String str, String str2) {
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(str2)));
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (IOException e) {
            e.toString();
        }
    }

    public final UpdateInfo a() {
        if (this.b == null) {
            String str = "";
            try {
                File file = new File(this.a);
                if (file.exists()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append("\n");
                    }
                    bufferedReader.close();
                    String string = sb.toString();
                    fileInputStream.close();
                    str = string;
                }
            } catch (Throwable th) {
                th.toString();
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.b = (UpdateInfo) JSON.parseObject(str, UpdateInfo.class);
                } catch (Throwable unused) {
                }
            }
        }
        return this.b;
    }

    public final void c(UpdateInfo updateInfo) {
        this.b = updateInfo;
        updateInfo.lastUpdateTime = System.currentTimeMillis();
        d(JSON.toJSONString(this.b), this.a);
    }
}
