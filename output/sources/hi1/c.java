package hi1;

import com.google.android.play.core.splitinstall.model.zza;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import xj1.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f55027a;

    public void a(b bVar) {
        a aVar = (a) this.f55027a;
        aVar.f55023a = bVar;
        Iterator it = aVar.f55025c.iterator();
        while (it.hasNext()) {
            ((h) it.next()).zab();
        }
        aVar.f55025c.clear();
        aVar.f55024b = null;
    }

    @Override // xj1.s
    public void zza() throws XmlPullParserException {
        xj1.c cVar;
        XmlPullParser xmlPullParser;
        int i12 = 0;
        String attributeValue = null;
        String attributeValue2 = null;
        while (true) {
            cVar = (xj1.c) this.f55027a;
            xmlPullParser = cVar.f73138a;
            if (i12 >= xmlPullParser.getAttributeCount()) {
                break;
            }
            if ("module".equals(xmlPullParser.getAttributeName(i12))) {
                attributeValue = xmlPullParser.getAttributeValue(i12);
            }
            if ("errorCode".equals(xmlPullParser.getAttributeName(i12))) {
                attributeValue2 = xmlPullParser.getAttributeValue(i12);
            }
            i12++;
        }
        if (attributeValue == null || attributeValue2 == null) {
            throw new XmlPullParserException("'split-install-error' element does not contain 'module'/'errorCode' attributes.", xmlPullParser, null);
        }
        int iZza = zza.zza(attributeValue2);
        Map map = cVar.f73139b.f73136b;
        if (map == null) {
            throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
        }
        map.put(attributeValue, Integer.valueOf(iZza));
        while (xmlPullParser.next() != 3) {
        }
    }
}
