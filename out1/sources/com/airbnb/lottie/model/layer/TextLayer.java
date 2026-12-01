package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.e;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.d;
import com.airbnb.lottie.m;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.s;
import d7.i;
import e7.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import z6.a;
import z6.n;
import z6.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TextLayer extends BaseLayer {
    private final e<String> codePointCache;

    @Nullable
    private a<Integer, Integer> colorAnimation;

    @Nullable
    private a<Integer, Integer> colorCallbackAnimation;
    private final d composition;
    private final Map<FontCharacter, List<y6.d>> contentsForCharacter;
    private final Paint fillPaint;
    private final LottieDrawable lottieDrawable;
    private final Matrix matrix;
    private final RectF rectF;
    private final StringBuilder stringBuilder;

    @Nullable
    private a<Integer, Integer> strokeColorAnimation;

    @Nullable
    private a<Integer, Integer> strokeColorCallbackAnimation;
    private final Paint strokePaint;

    @Nullable
    private a<Float, Float> strokeWidthAnimation;

    @Nullable
    private a<Float, Float> strokeWidthCallbackAnimation;
    private final n textAnimation;

    @Nullable
    private a<Float, Float> textSizeAnimation;

    @Nullable
    private a<Float, Float> textSizeCallbackAnimation;

    @Nullable
    private a<Float, Float> trackingAnimation;

    @Nullable
    private a<Float, Float> trackingCallbackAnimation;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.TextLayer$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TextLayer(LottieDrawable lottieDrawable, Layer layer) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableColorValue animatableColorValue;
        AnimatableColorValue animatableColorValue2;
        super(lottieDrawable, layer);
        this.stringBuilder = new StringBuilder(2);
        this.rectF = new RectF();
        this.matrix = new Matrix();
        int i10 = 1;
        this.fillPaint = new Paint(i10) { // from class: com.airbnb.lottie.model.layer.TextLayer.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.strokePaint = new Paint(i10) { // from class: com.airbnb.lottie.model.layer.TextLayer.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.contentsForCharacter = new HashMap();
        this.codePointCache = new e<>();
        this.lottieDrawable = lottieDrawable;
        this.composition = layer.getComposition();
        n nVarCreateAnimation = layer.getText().createAnimation();
        this.textAnimation = nVarCreateAnimation;
        nVarCreateAnimation.a(this);
        addAnimation(nVarCreateAnimation);
        AnimatableTextProperties textProperties = layer.getTextProperties();
        if (textProperties != null && (animatableColorValue2 = textProperties.color) != null) {
            a<Integer, Integer> aVarCreateAnimation = animatableColorValue2.createAnimation();
            this.colorAnimation = aVarCreateAnimation;
            aVarCreateAnimation.a(this);
            addAnimation(this.colorAnimation);
        }
        if (textProperties != null && (animatableColorValue = textProperties.stroke) != null) {
            a<Integer, Integer> aVarCreateAnimation2 = animatableColorValue.createAnimation();
            this.strokeColorAnimation = aVarCreateAnimation2;
            aVarCreateAnimation2.a(this);
            addAnimation(this.strokeColorAnimation);
        }
        if (textProperties != null && (animatableFloatValue2 = textProperties.strokeWidth) != null) {
            a<Float, Float> aVarCreateAnimation3 = animatableFloatValue2.createAnimation();
            this.strokeWidthAnimation = aVarCreateAnimation3;
            aVarCreateAnimation3.a(this);
            addAnimation(this.strokeWidthAnimation);
        }
        if (textProperties == null || (animatableFloatValue = textProperties.tracking) == null) {
            return;
        }
        a<Float, Float> aVarCreateAnimation4 = animatableFloatValue.createAnimation();
        this.trackingAnimation = aVarCreateAnimation4;
        aVarCreateAnimation4.a(this);
        addAnimation(this.trackingAnimation);
    }

    private void applyJustification(DocumentData.Justification justification, Canvas canvas, float f10) {
        int i10 = AnonymousClass3.$SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[justification.ordinal()];
        if (i10 == 2) {
            canvas.translate(-f10, 0.0f);
        } else {
            if (i10 != 3) {
                return;
            }
            canvas.translate((-f10) / 2.0f, 0.0f);
        }
    }

    private String codePointToString(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!isModifier(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.codePointCache.indexOfKey(j10) >= 0) {
            return this.codePointCache.get(j10);
        }
        this.stringBuilder.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.stringBuilder.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.stringBuilder.toString();
        this.codePointCache.put(j10, string);
        return string;
    }

    private void drawCharacter(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void drawCharacterAsGlyph(FontCharacter fontCharacter, Matrix matrix, float f10, DocumentData documentData, Canvas canvas) {
        List<y6.d> contentsForCharacter = getContentsForCharacter(fontCharacter);
        for (int i10 = 0; i10 < contentsForCharacter.size(); i10++) {
            Path path = contentsForCharacter.get(i10).getPath();
            path.computeBounds(this.rectF, false);
            this.matrix.set(matrix);
            this.matrix.preTranslate(0.0f, i.c() * (-documentData.baselineShift));
            this.matrix.preScale(f10, f10);
            path.transform(this.matrix);
            if (documentData.strokeOverFill) {
                drawGlyph(path, this.fillPaint, canvas);
                drawGlyph(path, this.strokePaint, canvas);
            } else {
                drawGlyph(path, this.strokePaint, canvas);
                drawGlyph(path, this.fillPaint, canvas);
            }
        }
    }

    private void drawCharacterFromFont(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.strokeOverFill) {
            drawCharacter(str, this.fillPaint, canvas);
            drawCharacter(str, this.strokePaint, canvas);
        } else {
            drawCharacter(str, this.strokePaint, canvas);
            drawCharacter(str, this.fillPaint, canvas);
        }
    }

    private void drawFontTextLine(String str, DocumentData documentData, Canvas canvas, float f10) {
        float fFloatValue;
        int length = 0;
        while (length < str.length()) {
            String strCodePointToString = codePointToString(str, length);
            length += strCodePointToString.length();
            drawCharacterFromFont(strCodePointToString, documentData, canvas);
            float fMeasureText = this.fillPaint.measureText(strCodePointToString, 0, 1);
            float f11 = documentData.tracking / 10.0f;
            a<Float, Float> aVar = this.trackingCallbackAnimation;
            if (aVar != null) {
                fFloatValue = aVar.f().floatValue();
            } else {
                a<Float, Float> aVar2 = this.trackingAnimation;
                if (aVar2 != null) {
                    fFloatValue = aVar2.f().floatValue();
                }
                canvas.translate((f11 * f10) + fMeasureText, 0.0f);
            }
            f11 += fFloatValue;
            canvas.translate((f11 * f10) + fMeasureText, 0.0f);
        }
    }

    private void drawGlyph(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void drawGlyphTextLine(String str, DocumentData documentData, Matrix matrix, Font font, Canvas canvas, float f10, float f11) {
        DocumentData documentData2;
        Matrix matrix2;
        Canvas canvas2;
        float f12;
        float fFloatValue;
        int i10 = 0;
        while (i10 < str.length()) {
            FontCharacter fontCharacter = (FontCharacter) this.composition.f6464g.e(FontCharacter.hashFor(str.charAt(i10), font.getFamily(), font.getStyle()), null);
            if (fontCharacter == null) {
                documentData2 = documentData;
                matrix2 = matrix;
                canvas2 = canvas;
                f12 = f11;
            } else {
                documentData2 = documentData;
                matrix2 = matrix;
                canvas2 = canvas;
                f12 = f11;
                drawCharacterAsGlyph(fontCharacter, matrix2, f12, documentData2, canvas2);
                float fC = i.c() * ((float) fontCharacter.getWidth()) * f12 * f10;
                float f13 = documentData2.tracking / 10.0f;
                a<Float, Float> aVar = this.trackingCallbackAnimation;
                if (aVar != null) {
                    fFloatValue = aVar.f().floatValue();
                } else {
                    a<Float, Float> aVar2 = this.trackingAnimation;
                    if (aVar2 != null) {
                        fFloatValue = aVar2.f().floatValue();
                    }
                    canvas2.translate((f13 * f10) + fC, 0.0f);
                }
                f13 += fFloatValue;
                canvas2.translate((f13 * f10) + fC, 0.0f);
            }
            i10++;
            matrix = matrix2;
            f11 = f12;
            documentData = documentData2;
            canvas = canvas2;
        }
    }

    private void drawTextGlyphs(DocumentData documentData, Matrix matrix, Font font, Canvas canvas) {
        float fFloatValue;
        a<Float, Float> aVar = this.textSizeCallbackAnimation;
        if (aVar != null) {
            fFloatValue = aVar.f().floatValue();
        } else {
            a<Float, Float> aVar2 = this.textSizeAnimation;
            fFloatValue = aVar2 != null ? aVar2.f().floatValue() : documentData.size;
        }
        float f10 = fFloatValue / 100.0f;
        float fD = i.d(matrix);
        String str = documentData.text;
        float fC = i.c() * documentData.lineHeight;
        List<String> textLines = getTextLines(str);
        int size = textLines.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str2 = textLines.get(i10);
            float textLineWidthForGlyphs = getTextLineWidthForGlyphs(str2, font, f10, fD);
            canvas.save();
            applyJustification(documentData.justification, canvas, textLineWidthForGlyphs);
            canvas.translate(0.0f, (i10 * fC) - (((size - 1) * fC) / 2.0f));
            drawGlyphTextLine(str2, documentData, matrix, font, canvas, fD, f10);
            canvas.restore();
        }
    }

    private void drawTextWithFont(DocumentData documentData, Font font, Matrix matrix, Canvas canvas) {
        float fFloatValue;
        float fD = i.d(matrix);
        Typeface typefaceH = this.lottieDrawable.h(font.getFamily(), font.getStyle());
        if (typefaceH == null) {
            return;
        }
        String str = documentData.text;
        s textDelegate = this.lottieDrawable.getTextDelegate();
        if (textDelegate != null) {
            HashMap map = textDelegate.f6566a;
            boolean z10 = textDelegate.f6568c;
            if (z10 && map.containsKey(str)) {
                str = (String) map.get(str);
            } else if (z10) {
                map.put(str, str);
            }
        }
        this.fillPaint.setTypeface(typefaceH);
        a<Float, Float> aVar = this.textSizeCallbackAnimation;
        if (aVar != null) {
            fFloatValue = aVar.f().floatValue();
        } else {
            a<Float, Float> aVar2 = this.textSizeAnimation;
            fFloatValue = aVar2 != null ? aVar2.f().floatValue() : documentData.size;
        }
        this.fillPaint.setTextSize(i.c() * fFloatValue);
        this.strokePaint.setTypeface(this.fillPaint.getTypeface());
        this.strokePaint.setTextSize(this.fillPaint.getTextSize());
        float fC = i.c() * documentData.lineHeight;
        List<String> textLines = getTextLines(str);
        int size = textLines.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str2 = textLines.get(i10);
            applyJustification(documentData.justification, canvas, this.strokePaint.measureText(str2));
            canvas.translate(0.0f, (i10 * fC) - (((size - 1) * fC) / 2.0f));
            drawFontTextLine(str2, documentData, canvas, fD);
            canvas.setMatrix(matrix);
        }
    }

    private List<y6.d> getContentsForCharacter(FontCharacter fontCharacter) {
        if (this.contentsForCharacter.containsKey(fontCharacter)) {
            return this.contentsForCharacter.get(fontCharacter);
        }
        List<ShapeGroup> shapes = fontCharacter.getShapes();
        int size = shapes.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new y6.d(this.lottieDrawable, this, shapes.get(i10)));
        }
        this.contentsForCharacter.put(fontCharacter, arrayList);
        return arrayList;
    }

    private float getTextLineWidthForGlyphs(String str, Font font, float f10, float f11) {
        float width = 0.0f;
        for (int i10 = 0; i10 < str.length(); i10++) {
            FontCharacter fontCharacter = (FontCharacter) this.composition.f6464g.e(FontCharacter.hashFor(str.charAt(i10), font.getFamily(), font.getStyle()), null);
            if (fontCharacter != null) {
                width = (float) ((fontCharacter.getWidth() * ((double) f10) * ((double) i.c()) * ((double) f11)) + ((double) width));
            }
        }
        return width;
    }

    private List<String> getTextLines(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private boolean isModifier(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 19;
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t7, @Nullable c<T> cVar) {
        super.addValueCallback(t7, cVar);
        PointF pointF = m.f6492a;
        if (t7 == 1) {
            a<Integer, Integer> aVar = this.colorCallbackAnimation;
            if (aVar != null) {
                removeAnimation(aVar);
            }
            if (cVar == null) {
                this.colorCallbackAnimation = null;
                return;
            }
            p pVar = new p(null, cVar);
            this.colorCallbackAnimation = pVar;
            pVar.a(this);
            addAnimation(this.colorCallbackAnimation);
            return;
        }
        if (t7 == 2) {
            a<Integer, Integer> aVar2 = this.strokeColorCallbackAnimation;
            if (aVar2 != null) {
                removeAnimation(aVar2);
            }
            if (cVar == null) {
                this.strokeColorCallbackAnimation = null;
                return;
            }
            p pVar2 = new p(null, cVar);
            this.strokeColorCallbackAnimation = pVar2;
            pVar2.a(this);
            addAnimation(this.strokeColorCallbackAnimation);
            return;
        }
        if (t7 == m.f6502k) {
            a<Float, Float> aVar3 = this.strokeWidthCallbackAnimation;
            if (aVar3 != null) {
                removeAnimation(aVar3);
            }
            if (cVar == null) {
                this.strokeWidthCallbackAnimation = null;
                return;
            }
            p pVar3 = new p(null, cVar);
            this.strokeWidthCallbackAnimation = pVar3;
            pVar3.a(this);
            addAnimation(this.strokeWidthCallbackAnimation);
            return;
        }
        if (t7 == m.f6503l) {
            a<Float, Float> aVar4 = this.trackingCallbackAnimation;
            if (aVar4 != null) {
                removeAnimation(aVar4);
            }
            if (cVar == null) {
                this.trackingCallbackAnimation = null;
                return;
            }
            p pVar4 = new p(null, cVar);
            this.trackingCallbackAnimation = pVar4;
            pVar4.a(this);
            addAnimation(this.trackingCallbackAnimation);
            return;
        }
        if (t7 == m.f6515x) {
            a<Float, Float> aVar5 = this.textSizeCallbackAnimation;
            if (aVar5 != null) {
                removeAnimation(aVar5);
            }
            if (cVar == null) {
                this.textSizeCallbackAnimation = null;
                return;
            }
            p pVar5 = new p(null, cVar);
            this.textSizeCallbackAnimation = pVar5;
            pVar5.a(this);
            addAnimation(this.textSizeCallbackAnimation);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void drawLayer(Canvas canvas, Matrix matrix, int i10) {
        canvas.save();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (lottieDrawable.f6414o != null || lottieDrawable.f6401b.f6464g.j() <= 0) {
            canvas.setMatrix(matrix);
        }
        DocumentData documentDataF = this.textAnimation.f();
        Font font = (Font) this.composition.f6462e.get(documentDataF.fontName);
        if (font == null) {
            canvas.restore();
            return;
        }
        a<Integer, Integer> aVar = this.colorCallbackAnimation;
        if (aVar != null) {
            this.fillPaint.setColor(aVar.f().intValue());
        } else {
            a<Integer, Integer> aVar2 = this.colorAnimation;
            if (aVar2 != null) {
                this.fillPaint.setColor(aVar2.f().intValue());
            } else {
                this.fillPaint.setColor(documentDataF.color);
            }
        }
        a<Integer, Integer> aVar3 = this.strokeColorCallbackAnimation;
        if (aVar3 != null) {
            this.strokePaint.setColor(aVar3.f().intValue());
        } else {
            a<Integer, Integer> aVar4 = this.strokeColorAnimation;
            if (aVar4 != null) {
                this.strokePaint.setColor(aVar4.f().intValue());
            } else {
                this.strokePaint.setColor(documentDataF.strokeColor);
            }
        }
        a<Integer, Integer> aVar5 = this.transform.f17423j;
        int iIntValue = ((aVar5 == null ? 100 : aVar5.f().intValue()) * 255) / 100;
        this.fillPaint.setAlpha(iIntValue);
        this.strokePaint.setAlpha(iIntValue);
        a<Float, Float> aVar6 = this.strokeWidthCallbackAnimation;
        if (aVar6 != null) {
            this.strokePaint.setStrokeWidth(aVar6.f().floatValue());
        } else {
            a<Float, Float> aVar7 = this.strokeWidthAnimation;
            if (aVar7 != null) {
                this.strokePaint.setStrokeWidth(aVar7.f().floatValue());
            } else {
                this.strokePaint.setStrokeWidth(i.c() * documentDataF.strokeWidth * i.d(matrix));
            }
        }
        LottieDrawable lottieDrawable2 = this.lottieDrawable;
        if (lottieDrawable2.f6414o != null || lottieDrawable2.f6401b.f6464g.j() <= 0) {
            drawTextWithFont(documentDataF, font, matrix, canvas);
        } else {
            drawTextGlyphs(documentDataF, matrix, font, canvas);
        }
        canvas.restore();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, y6.e
    public void getBounds(RectF rectF, Matrix matrix, boolean z10) {
        super.getBounds(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.composition.f6467j.width(), this.composition.f6467j.height());
    }
}
