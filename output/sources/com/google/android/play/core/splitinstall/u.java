package com.google.android.play.core.splitinstall;

import android.content.res.XmlResourceParser;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u {
    @Nullable
    public static final String a(String str, XmlResourceParser xmlResourceParser) {
        for (int i12 = 0; i12 < xmlResourceParser.getAttributeCount(); i12++) {
            if (xmlResourceParser.getAttributeName(i12).equals(str)) {
                return xmlResourceParser.getAttributeValue(i12);
            }
        }
        return null;
    }

    public static final void b(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i12 = 1;
        while (i12 != 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i12++;
            } else if (next == 3) {
                i12--;
            }
        }
    }
}
