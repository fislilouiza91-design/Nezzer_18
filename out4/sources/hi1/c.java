package hi1;

import com.google.android.play.core.splitinstall.model.zza;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import xj1.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements s {
    public final /* synthetic */ Object a;

    public void a(b bVar) {
        a aVar = (a) this.a;
        aVar.a = bVar;
        Iterator it = aVar.c.iterator();
        while (it.hasNext()) {
            ((h) it.next()).zab();
        }
        aVar.c.clear();
        aVar.b = null;
    }

    @Override // xj1.s
    public void zza() throws XmlPullParserException {
        xj1.c cVar;
        XmlPullParser xmlPullParser;
        int i = 0;
        String attributeValue = null;
        String attributeValue2 = null;
        while (true) {
            cVar = (xj1.c) this.a;
            xmlPullParser = cVar.a;
            if (i >= xmlPullParser.getAttributeCount()) {
                break;
            }
            if ("module".equals(xmlPullParser.getAttributeName(i))) {
                attributeValue = xmlPullParser.getAttributeValue(i);
            }
            if ("errorCode".equals(xmlPullParser.getAttributeName(i))) {
                attributeValue2 = xmlPullParser.getAttributeValue(i);
            }
            i++;
        }
        if (attributeValue == null || attributeValue2 == null) {
            throw new XmlPullParserException("'split-install-error' element does not contain 'module'/'errorCode' attributes.", xmlPullParser, null);
        }
        int iZza = zza.zza(attributeValue2);
        Map map = cVar.b.b;
        if (map == null) {
            throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
        }
        map.put(attributeValue, Integer.valueOf(iZza));
        while (xmlPullParser.next() != 3) {
        }
    }
}
