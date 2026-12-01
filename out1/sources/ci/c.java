package ci;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.alibaba.android.umbrella.link.m;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.ta.utdid2.device.UTUtdid;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f4733a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f4734b;

    public static String a(@NonNull String str) {
        String strValueOf;
        String strC = m.b(str) ? android.taobao.windvane.embed.a.c("-", str) : CodeInputView.EMPTY_TEXT;
        StringBuilder sb2 = new StringBuilder();
        try {
            strValueOf = UTUtdid.instance((Context) null).getValue();
        } catch (Throwable unused) {
            strValueOf = String.valueOf(SystemClock.currentThreadTimeMillis());
        }
        sb2.append(strValueOf);
        sb2.append("-");
        sb2.append(String.valueOf(System.currentTimeMillis() - 1546272000433L));
        sb2.append(f4733a.nextInt(9999));
        sb2.append(strC);
        return sb2.toString();
    }
}
