package xj1;

import com.google.android.play.core.splitinstall.internal.z0;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static final z0 c = new z0("LocalTestingConfigParser");
    public final XmlPullParser a;
    public final b b;

    public c(XmlPullParser xmlPullParser) {
        this.a = xmlPullParser;
        d dVar = p.a;
        b bVar = new b();
        bVar.b = new HashMap();
        this.b = bVar;
    }

    public final void a(String str, s sVar) throws XmlPullParserException, IOException {
        while (true) {
            XmlPullParser xmlPullParser = this.a;
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if (!xmlPullParser.getName().equals(str)) {
                    throw new XmlPullParserException(android.taobao.windvane.extra.uc.m.a("Expected '", str, "' tag but found '", xmlPullParser.getName(), "'."), xmlPullParser, null);
                }
                sVar.zza();
            }
        }
    }
}
