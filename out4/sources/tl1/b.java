package tl1;

import com.taobao.accs.data.Message;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static String a(String str) {
        int i = 0;
        if (str.length() > 0) {
            while (str.charAt(i) == '/') {
                i++;
            }
        }
        return "/" + str.substring(i);
    }

    public static rl1.b b(String str, String str2) {
        rl1.b bVar = rl1.b.c;
        rl1.b bVar2 = rl1.b.d;
        rl1.b bVar3 = rl1.b.e;
        rl1.b bVar4 = rl1.b.f;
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
        return rl1.b.b;
    }

    public static String c(InputStream inputStream) throws IOException {
        StringWriter stringWriter = new StringWriter();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
        char[] cArr = new char[Message.FLAG_ERR];
        while (true) {
            int i = inputStreamReader.read(cArr);
            if (-1 == i) {
                return stringWriter.toString();
            }
            stringWriter.write(cArr, 0, i);
        }
    }
}
