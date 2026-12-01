package com.taobao.message.opensdk.view;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TextDrawable extends Drawable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    private Resources mResources;
    private ColorStateList mTextColors;
    private StaticLayout mTextLayout;
    private TextPaint mTextPaint;
    private Path mTextPath;
    private static final int[] themeAttributes = {R.attr.textAppearance};
    private static final int[] appearanceAttributes = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor};
    private Layout.Alignment mTextAlignment = Layout.Alignment.ALIGN_NORMAL;
    private CharSequence mText = "";
    private Rect mTextBounds = new Rect();

    public TextDrawable(Context context) {
        this.mResources = context.getResources();
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.density = this.mResources.getDisplayMetrics().density;
        this.mTextPaint.setDither(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(themeAttributes);
        int i12 = -1;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        Typeface typeface = null;
        TypedArray typedArrayObtainStyledAttributes2 = resourceId != -1 ? context.obtainStyledAttributes(resourceId, appearanceAttributes) : null;
        ColorStateList colorStateList = null;
        int i13 = -1;
        int dimensionPixelSize = 15;
        if (typedArrayObtainStyledAttributes2 != null) {
            for (int i14 = 0; i14 < typedArrayObtainStyledAttributes2.getIndexCount(); i14++) {
                int index = typedArrayObtainStyledAttributes2.getIndex(i14);
                if (index == 0) {
                    try {
                        dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(index, dimensionPixelSize);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                } else if (index == 1) {
                    i12 = typedArrayObtainStyledAttributes2.getInt(index, i12);
                } else if (index == 2) {
                    i13 = typedArrayObtainStyledAttributes2.getInt(index, i13);
                } else if (index == 3) {
                    colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(index);
                }
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        setTextColor(colorStateList == null ? ColorStateList.valueOf(-16777216) : colorStateList);
        setRawTextSize(dimensionPixelSize);
        if (i12 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i12 == 2) {
            typeface = Typeface.SERIF;
        } else if (i12 == 3) {
            typeface = Typeface.MONOSPACE;
        }
        setTypeface(typeface, i13);
    }

    private void measureContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202935917")) {
            iSurgeon.surgeon$dispatch("202935917", new Object[]{this});
            return;
        }
        if (this.mTextPath != null) {
            this.mTextLayout = null;
            this.mTextBounds.setEmpty();
        } else {
            StaticLayout staticLayout = new StaticLayout(this.mText, this.mTextPaint, (int) Layout.getDesiredWidth(this.mText, this.mTextPaint), this.mTextAlignment, 1.0f, 0.0f, false);
            this.mTextLayout = staticLayout;
            this.mTextBounds.set(0, 0, staticLayout.getWidth(), this.mTextLayout.getHeight());
        }
        invalidateSelf();
    }

    private void setRawTextSize(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "354900620")) {
            iSurgeon.surgeon$dispatch("354900620", new Object[]{this, Float.valueOf(f12)});
        } else if (f12 != this.mTextPaint.getTextSize()) {
            this.mTextPaint.setTextSize(f12);
            measureContent();
        }
    }

    private boolean updateTextColors(int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077217524")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2077217524", new Object[]{this, iArr})).booleanValue();
        }
        int colorForState = this.mTextColors.getColorForState(iArr, -1);
        if (this.mTextPaint.getColor() == colorForState) {
            return false;
        }
        this.mTextPaint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "686772321")) {
            iSurgeon.surgeon$dispatch("686772321", new Object[]{this, canvas});
        } else if (this.mTextPath == null) {
            this.mTextLayout.draw(canvas);
        } else {
            canvas.drawTextOnPath(this.mText.toString(), this.mTextPath, 0.0f, 0.0f, this.mTextPaint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528088037")) {
            return ((Integer) iSurgeon.surgeon$dispatch("528088037", new Object[]{this})).intValue();
        }
        if (this.mTextBounds.isEmpty()) {
            return -1;
        }
        Rect rect = this.mTextBounds;
        return rect.bottom - rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71137186")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-71137186", new Object[]{this})).intValue();
        }
        if (this.mTextBounds.isEmpty()) {
            return -1;
        }
        Rect rect = this.mTextBounds;
        return rect.right - rect.left;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1767055110") ? ((Integer) iSurgeon.surgeon$dispatch("1767055110", new Object[]{this})).intValue() : this.mTextPaint.getAlpha();
    }

    public CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-861746021") ? (CharSequence) iSurgeon.surgeon$dispatch("-861746021", new Object[]{this}) : this.mText;
    }

    public Layout.Alignment getTextAlign() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660775564") ? (Layout.Alignment) iSurgeon.surgeon$dispatch("660775564", new Object[]{this}) : this.mTextAlignment;
    }

    public float getTextScaleX() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1959511679") ? ((Float) iSurgeon.surgeon$dispatch("-1959511679", new Object[]{this})).floatValue() : this.mTextPaint.getTextScaleX();
    }

    public float getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1005208722") ? ((Float) iSurgeon.surgeon$dispatch("-1005208722", new Object[]{this})).floatValue() : this.mTextPaint.getTextSize();
    }

    public Typeface getTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "903109835") ? (Typeface) iSurgeon.surgeon$dispatch("903109835", new Object[]{this}) : this.mTextPaint.getTypeface();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "966554806") ? ((Boolean) iSurgeon.surgeon$dispatch("966554806", new Object[]{this})).booleanValue() : this.mTextColors.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72026795")) {
            iSurgeon.surgeon$dispatch("-72026795", new Object[]{this, rect});
        } else {
            this.mTextBounds.set(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1019208046") ? ((Boolean) iSurgeon.surgeon$dispatch("-1019208046", new Object[]{this, iArr})).booleanValue() : updateTextColors(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390262185")) {
            iSurgeon.surgeon$dispatch("-1390262185", new Object[]{this, Integer.valueOf(i12)});
        } else if (this.mTextPaint.getAlpha() != i12) {
            this.mTextPaint.setAlpha(i12);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1621544441")) {
            iSurgeon.surgeon$dispatch("-1621544441", new Object[]{this, colorFilter});
        } else if (this.mTextPaint.getColorFilter() != colorFilter) {
            this.mTextPaint.setColorFilter(colorFilter);
        }
    }

    public Shader setShader(Shader shader) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "432169669") ? (Shader) iSurgeon.surgeon$dispatch("432169669", new Object[]{this, shader}) : this.mTextPaint.setShader(shader);
    }

    public void setText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147852631")) {
            iSurgeon.surgeon$dispatch("147852631", new Object[]{this, charSequence});
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        this.mText = charSequence;
        measureContent();
    }

    public void setTextAlign(Layout.Alignment alignment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-849616124")) {
            iSurgeon.surgeon$dispatch("-849616124", new Object[]{this, alignment});
        } else if (this.mTextAlignment != alignment) {
            this.mTextAlignment = alignment;
            measureContent();
        }
    }

    public void setTextColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66501551")) {
            iSurgeon.surgeon$dispatch("66501551", new Object[]{this, Integer.valueOf(i12)});
        } else {
            setTextColor(ColorStateList.valueOf(i12));
        }
    }

    public void setTextPath(Path path) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660376406")) {
            iSurgeon.surgeon$dispatch("-660376406", new Object[]{this, path});
        } else if (this.mTextPath != path) {
            this.mTextPath = path;
            measureContent();
        }
    }

    public void setTextScaleX(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1555445669")) {
            iSurgeon.surgeon$dispatch("-1555445669", new Object[]{this, Float.valueOf(f12)});
        } else if (f12 != this.mTextPaint.getTextScaleX()) {
            this.mTextPaint.setTextScaleX(f12);
            measureContent();
        }
    }

    public void setTextSize(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185919730")) {
            iSurgeon.surgeon$dispatch("-185919730", new Object[]{this, Float.valueOf(f12)});
        } else {
            setTextSize(2, f12);
        }
    }

    public void setTypeface(Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121786973")) {
            iSurgeon.surgeon$dispatch("121786973", new Object[]{this, typeface});
        } else if (this.mTextPaint.getTypeface() != typeface) {
            this.mTextPaint.setTypeface(typeface);
            measureContent();
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1917794734")) {
            iSurgeon.surgeon$dispatch("-1917794734", new Object[]{this, colorStateList});
        } else {
            this.mTextColors = colorStateList;
            updateTextColors(getState());
        }
    }

    public void setTextSize(int i12, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468428401")) {
            iSurgeon.surgeon$dispatch("-1468428401", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12)});
        } else {
            setRawTextSize(TypedValue.applyDimension(i12, f12, this.mResources.getDisplayMetrics()));
        }
    }

    public void setTypeface(Typeface typeface, int i12) {
        Typeface typefaceCreate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519541690")) {
            iSurgeon.surgeon$dispatch("-519541690", new Object[]{this, typeface, Integer.valueOf(i12)});
            return;
        }
        if (i12 > 0) {
            if (typeface == null) {
                typefaceCreate = Typeface.defaultFromStyle(i12);
            } else {
                typefaceCreate = Typeface.create(typeface, i12);
            }
            setTypeface(typefaceCreate);
            int i13 = (~(typefaceCreate != null ? typefaceCreate.getStyle() : 0)) & i12;
            this.mTextPaint.setFakeBoldText((i13 & 1) != 0);
            this.mTextPaint.setTextSkewX((i13 & 2) != 0 ? -0.25f : 0.0f);
            return;
        }
        this.mTextPaint.setFakeBoldText(false);
        this.mTextPaint.setTextSkewX(0.0f);
        setTypeface(typeface);
    }
}
