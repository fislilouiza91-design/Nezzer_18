package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import androidx.credentials.d1;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.taobao.tao.log.TLogConstant;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class FontCharacter {
    private final char character;
    private final String fontFamily;
    private final List<ShapeGroup> shapes;
    private final double size;
    private final String style;
    private final double width;

    public FontCharacter(List<ShapeGroup> list, char c12, double d12, double d13, String str, String str2) {
        this.shapes = list;
        this.character = c12;
        this.size = d12;
        this.width = d13;
        this.style = str;
        this.fontFamily = str2;
    }

    public static int hashFor(char c12, String str, String str2) {
        return str2.hashCode() + d1.a(c12 * TLogConstant.CONTENT_FIELD_SEPARATOR, 31, str);
    }

    public List<ShapeGroup> getShapes() {
        return this.shapes;
    }

    public double getSize() {
        return this.size;
    }

    public String getStyle() {
        return this.style;
    }

    public double getWidth() {
        return this.width;
    }

    public int hashCode() {
        return hashFor(this.character, this.fontFamily, this.style);
    }
}
