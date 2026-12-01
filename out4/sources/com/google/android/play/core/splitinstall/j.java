package com.google.android.play.core.splitinstall;

import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.internal.o0;
import com.google.android.play.core.splitinstall.internal.z0;
import com.google.android.play.core.splitinstall.model.zza;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements o0 {
    public final o0 a;

    public j(o0 o0Var) {
        this.a = o0Var;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    @Nullable
    public final Object zza() {
        File file = (File) this.a.zza();
        if (file == null) {
            return null;
        }
        z0 z0Var = xj1.c.c;
        File file2 = new File(file, "local_testing_config.xml");
        if (!file2.exists()) {
            return xj1.p.a;
        }
        try {
            FileReader fileReader = new FileReader(file2);
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(fileReader);
                final xj1.c cVar = new xj1.c(xmlPullParserNewPullParser);
                cVar.a("local-testing-config", new xj1.s() { // from class: xj1.r
                    @Override // xj1.s
                    public final void zza() throws XmlPullParserException, IOException {
                        final c cVar2 = cVar;
                        cVar2.a("split-install-errors", new s() { // from class: xj1.q
                            @Override // xj1.s
                            public final void zza() throws XmlPullParserException, IOException {
                                int i = 0;
                                while (true) {
                                    c cVar3 = cVar2;
                                    XmlPullParser xmlPullParser = cVar3.a;
                                    if (i >= xmlPullParser.getAttributeCount()) {
                                        cVar3.a("split-install-error", new hi1.c(cVar3));
                                        return;
                                    } else {
                                        if ("defaultErrorCode".equals(xmlPullParser.getAttributeName(i))) {
                                            cVar3.b.a = Integer.valueOf(zza.zza(xmlPullParser.getAttributeValue(i)));
                                        }
                                        i++;
                                    }
                                }
                            }
                        });
                    }
                });
                xj1.d dVarJ = cVar.b.j();
                fileReader.close();
                return dVarJ;
            } catch (Throwable th) {
                try {
                    fileReader.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (IOException | RuntimeException | XmlPullParserException e) {
            xj1.c.c.e("%s can not be parsed, using default. Error: %s", "local_testing_config.xml", e.getMessage());
            return xj1.p.a;
        }
    }
}
