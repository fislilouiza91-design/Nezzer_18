package he;

import com.aliexpress.service.utils.l;
import java.io.StringReader;
import java.io.StringWriter;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements l.a {
    @Override // com.aliexpress.service.utils.l.a
    public final void a(String str, String str2, String str3) {
        String strA = com.aliexpress.framework.base.a.a(str, "#", str2);
        wq1.b bVar = wq1.a.f72307a;
        bVar.f72311d.getClass();
        if (strA != null) {
            bVar.f72309b.set(strA);
        }
        bVar.f72310c.set(2);
        if (str3 == null || str3.length() == 0) {
            bVar.a("Empty/Null json content");
            return;
        }
        try {
            String strTrim = str3.trim();
            if (strTrim.startsWith("{")) {
                bVar.a(new JSONObject(strTrim).toString(2));
            } else if (strTrim.startsWith("[")) {
                bVar.a(new JSONArray(strTrim).toString(2));
            } else {
                bVar.c(6, "Invalid Json", new Object[0]);
            }
        } catch (JSONException unused) {
            bVar.c(6, "Invalid Json", new Object[0]);
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void b(String str, String str2) {
        wq1.b bVar = wq1.a.f72307a;
        bVar.f72311d.getClass();
        if (str != null) {
            bVar.f72309b.set(str);
        }
        bVar.f72310c.set(2);
        if (str2 == null || str2.length() == 0) {
            bVar.a("Empty/Null xml content");
            return;
        }
        try {
            StreamSource streamSource = new StreamSource(new StringReader(str2));
            StreamResult streamResult = new StreamResult(new StringWriter());
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty("indent", "yes");
            transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            transformerNewTransformer.transform(streamSource, streamResult);
            bVar.a(streamResult.getWriter().toString().replaceFirst(">", ">\n"));
        } catch (TransformerException unused) {
            bVar.c(6, "Invalid xml", new Object[0]);
        }
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void c(String str, String str2, Throwable th2, Object... objArr) {
        d.a(str2, objArr);
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void d(String str, String str2, Throwable th2, Object... objArr) {
        d.a(str2, objArr);
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void e(String str, String str2, Object... objArr) {
        d.a(str2, objArr);
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void f(String str, Throwable th2, Object... objArr) {
        d.a("", objArr);
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void i(String str, String str2, Object... objArr) {
        d.a(str2, objArr);
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void v(String str, String str2, Object... objArr) {
        d.a(str2, objArr);
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void w(String str, String str2, Object... objArr) {
        d.a(str2, objArr);
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void d(String str, String str2, Object... objArr) {
        d.a(str2, objArr);
    }

    @Override // com.aliexpress.service.utils.l.a
    public final void e(String str, String str2, Throwable th2, Object... objArr) {
        d.a(str2, objArr);
    }
}
