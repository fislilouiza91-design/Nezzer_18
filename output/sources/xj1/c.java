package xj1;

import com.google.android.play.core.splitinstall.internal.z0;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z0 f73137c = new z0("LocalTestingConfigParser");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlPullParser f73138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f73139b;

    public c(XmlPullParser xmlPullParser) {
        this.f73138a = xmlPullParser;
        d dVar = p.f73175a;
        b bVar = new b();
        bVar.f73136b = new HashMap();
        this.f73139b = bVar;
    }

    public final void a(String str, s sVar) throws XmlPullParserException, IOException {
        while (true) {
            XmlPullParser xmlPullParser = this.f73138a;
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
