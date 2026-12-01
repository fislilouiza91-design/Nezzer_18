package n1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.felin.optional.gestrueimageview.GestureImageView;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Shader f14778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f14779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14780c;

    public d(Shader shader, ColorStateList colorStateList, @ColorInt int i10) {
        this.f14778a = shader;
        this.f14779b = colorStateList;
        this.f14780c = i10;
    }

    @NonNull
    public static d a(@NonNull Resources resources, @ColorRes int i10, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f10;
        float f11;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = c.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new d(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayD = i.d(resources, theme, attributeSetAsAttributeSet, com.aliexpress.app.d.t1);
        float f12 = !(xml.getAttributeValue(GestureImageView.GLOBAL_NS, "startX") != null) ? 0.0f : typedArrayD.getFloat(8, 0.0f);
        float f13 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "startY") != null ? typedArrayD.getFloat(9, 0.0f) : 0.0f;
        float f14 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "endX") != null ? typedArrayD.getFloat(10, 0.0f) : 0.0f;
        float f15 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "endY") != null ? typedArrayD.getFloat(11, 0.0f) : 0.0f;
        float f16 = !(xml.getAttributeValue(GestureImageView.GLOBAL_NS, "centerX") != null) ? 0.0f : typedArrayD.getFloat(3, 0.0f);
        float f17 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "centerY") != null ? typedArrayD.getFloat(4, 0.0f) : 0.0f;
        int i11 = !(xml.getAttributeValue(GestureImageView.GLOBAL_NS, "type") != null) ? 0 : typedArrayD.getInt(2, 0);
        int color = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "startColor") != null ? typedArrayD.getColor(0, 0) : 0;
        boolean z10 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "centerColor") != null;
        int color2 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "centerColor") != null ? typedArrayD.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "endColor") != null ? typedArrayD.getColor(1, 0) : 0;
        int i12 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "tileMode") != null ? typedArrayD.getInt(6, 0) : 0;
        float f18 = xml.getAttributeValue(GestureImageView.GLOBAL_NS, "gradientRadius") != null ? typedArrayD.getFloat(5, 0.0f) : 0.0f;
        typedArrayD.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f19 = f18;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f10 = f13;
            if (next2 == 1) {
                f11 = f14;
                break;
            }
            int depth2 = xml.getDepth();
            f11 = f14;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayD2 = i.d(resources, theme, attributeSetAsAttributeSet, com.aliexpress.app.d.u1);
                boolean zHasValue = typedArrayD2.hasValue(0);
                boolean zHasValue2 = typedArrayD2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayD2.getColor(0, 0);
                float f20 = typedArrayD2.getFloat(1, 0.0f);
                typedArrayD2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f20));
            }
            f13 = f10;
            f14 = f11;
        }
        e eVar = arrayList2.size() > 0 ? new e(arrayList2, arrayList) : null;
        if (eVar == null) {
            eVar = z10 ? new e(color, color2, color3) : new e(color, color3);
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i12 != 1) {
                    tileMode2 = i12 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f12, f10, f11, f15, eVar.f14781a, eVar.f14782b, tileMode2);
            } else {
                radialGradient = new SweepGradient(f16, f17, eVar.f14781a, eVar.f14782b);
            }
        } else {
            if (f19 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            if (i12 != 1) {
                tileMode = i12 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f16, f17, f19, eVar.f14781a, eVar.f14782b, tileMode);
        }
        return new d(radialGradient, null, 0);
    }

    public final boolean b() {
        ColorStateList colorStateList;
        return this.f14778a == null && (colorStateList = this.f14779b) != null && colorStateList.isStateful();
    }
}
