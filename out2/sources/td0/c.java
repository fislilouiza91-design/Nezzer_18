package td0;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Environment;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.Glide;
import java.io.File;
import java.io.FileOutputStream;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final String a(Activity activity, Bitmap bitmap, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "290039377")) {
                return (String) iSurgeon.surgeon$dispatch("290039377", new Object[]{c.a, activity, bitmap, str});
            }
            String strB = android.taobao.windvane.extra.uc.i.b("JPEG_", str, ".jpg");
            StringBuilder sb = new StringBuilder();
            File externalCacheDir = activity.getExternalCacheDir();
            sb.append(externalCacheDir != null ? externalCacheDir.getAbsolutePath() : null);
            sb.append(File.separator);
            File file = new File(a0.b(sb, Environment.DIRECTORY_PICTURES, "/temp"));
            if (!(file.exists() ? true : file.mkdirs())) {
                return null;
            }
            File file2 = new File(file, strB);
            String absolutePath = file2.getAbsolutePath();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
                return absolutePath;
            } catch (Exception e) {
                e.printStackTrace();
                return absolutePath;
            }
        }

        public final void b(@NotNull Activity activity, @NotNull String str, @NotNull com.aliexpress.component.photopickerv2.activity.d.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1832299388")) {
                iSurgeon.surgeon$dispatch("-1832299388", new Object[]{this, activity, str, aVar});
            } else {
                com.bumptech.glide.i iVarA0 = Glide.with(activity).b().a0(str);
                iVarA0.V(new b(activity, str, aVar), (com.bumptech.glide.request.e) null, iVarA0, uf1.e.a);
            }
        }
    }
}
