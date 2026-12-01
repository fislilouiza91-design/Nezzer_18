package tl1;

import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static String a(String str) {
        int i12 = 0;
        if (str.length() > 0) {
            while (str.charAt(i12) == '/') {
                i12++;
            }
        }
        return MMYYInputEditText.Separator + str.substring(i12);
    }

    public static rl1.b b(String str, String str2) {
        rl1.b bVar = rl1.b.f67529c;
        rl1.b bVar2 = rl1.b.f67530d;
        rl1.b bVar3 = rl1.b.f67531e;
        rl1.b bVar4 = rl1.b.f67532f;
        if (str != null) {
            switch (str) {
                case "CN":
                    return bVar;
                case "DE":
                    return bVar2;
                case "RU":
                    return bVar3;
                case "SG":
                    return bVar4;
            }
        }
        if (str2 != null) {
            if (str2.contains("connect-drcn")) {
                return bVar;
            }
            if (str2.contains("connect-dre")) {
                return bVar2;
            }
            if (str2.contains("connect-drru")) {
                return bVar3;
            }
            if (str2.contains("connect-dra")) {
                return bVar4;
            }
        }
        return rl1.b.f67528b;
    }

    public static String c(InputStream inputStream) throws IOException {
        StringWriter stringWriter = new StringWriter();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
        char[] cArr = new char[4096];
        while (true) {
            int i12 = inputStreamReader.read(cArr);
            if (-1 == i12) {
                return stringWriter.toString();
            }
            stringWriter.write(cArr, 0, i12);
        }
    }
}
