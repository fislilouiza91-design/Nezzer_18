package c1;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    public static String a() {
        try {
            StringBuilder sb2 = new StringBuilder();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = Long.toString(jCurrentTimeMillis);
            sb2.append(string.substring(string.length() - 5));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Build.MODEL.replaceAll(" ", CodeInputView.EMPTY_TEXT));
            while (sb3.length() < 6) {
                sb3.append('0');
            }
            sb2.append(sb3.substring(0, 6));
            Random random = new Random(jCurrentTimeMillis);
            long jNextLong = 0;
            while (jNextLong < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
                jNextLong = random.nextLong();
            }
            sb2.append(Long.toHexString(jNextLong).substring(0, 4));
            return sb2.toString();
        } catch (Throwable unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static String b(Application application) {
        try {
            SharedPreferences sharedPreferences = application.getSharedPreferences("imei", 0);
            String string = sharedPreferences.getString("imei", null);
            if (string == null || string.length() == 0) {
                string = a().replaceAll(" ", CodeInputView.EMPTY_TEXT).trim();
                while (string.length() < 15) {
                    string = SplashScreen.track.spmD + string;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("imei", string);
                editorEdit.commit();
            }
            return string.trim();
        } catch (Throwable unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }
}
