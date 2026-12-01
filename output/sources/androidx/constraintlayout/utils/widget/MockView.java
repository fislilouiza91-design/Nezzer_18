package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f1948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1952j;
    protected String mText;

    public MockView(Context context) {
        super(context);
        this.f1943a = new Paint();
        this.f1944b = new Paint();
        this.f1945c = new Paint();
        this.f1946d = true;
        this.f1947e = true;
        this.mText = null;
        this.f1948f = new Rect();
        this.f1949g = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 0, 0, 0);
        this.f1950h = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 200, 200, 200);
        this.f1951i = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 50, 50, 50);
        this.f1952j = 4;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25109x2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == 1) {
                    this.mText = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.f1946d = typedArrayObtainStyledAttributes.getBoolean(index, this.f1946d);
                } else if (index == 0) {
                    this.f1949g = typedArrayObtainStyledAttributes.getColor(index, this.f1949g);
                } else if (index == 2) {
                    this.f1951i = typedArrayObtainStyledAttributes.getColor(index, this.f1951i);
                } else if (index == 3) {
                    this.f1950h = typedArrayObtainStyledAttributes.getColor(index, this.f1950h);
                } else if (index == 5) {
                    this.f1947e = typedArrayObtainStyledAttributes.getBoolean(index, this.f1947e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mText == null) {
            try {
                this.mText = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i13 = this.f1949g;
        Paint paint = this.f1943a;
        paint.setColor(i13);
        paint.setAntiAlias(true);
        int i14 = this.f1950h;
        Paint paint2 = this.f1944b;
        paint2.setColor(i14);
        paint2.setAntiAlias(true);
        this.f1945c.setColor(this.f1951i);
        this.f1952j = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f1952j);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f1946d) {
            width--;
            height--;
            float f12 = width;
            float f13 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f12, f13, this.f1943a);
            canvas2.drawLine(0.0f, f13, f12, 0.0f, this.f1943a);
            canvas2.drawLine(0.0f, 0.0f, f12, 0.0f, this.f1943a);
            canvas2.drawLine(f12, 0.0f, f12, f13, this.f1943a);
            canvas2.drawLine(f12, f13, 0.0f, f13, this.f1943a);
            canvas2.drawLine(0.0f, f13, 0.0f, 0.0f, this.f1943a);
        } else {
            canvas2 = canvas;
        }
        String str = this.mText;
        if (str == null || !this.f1947e) {
            return;
        }
        int length = str.length();
        Paint paint = this.f1944b;
        Rect rect = this.f1948f;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i12 = rect.left;
        int i13 = this.f1952j;
        rect.set(i12 - i13, rect.top - i13, rect.right + i13, rect.bottom + i13);
        canvas2.drawRect(rect, this.f1945c);
        canvas2.drawText(this.mText, fWidth, fHeight, paint);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1943a = new Paint();
        this.f1944b = new Paint();
        this.f1945c = new Paint();
        this.f1946d = true;
        this.f1947e = true;
        this.mText = null;
        this.f1948f = new Rect();
        this.f1949g = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 0, 0, 0);
        this.f1950h = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 200, 200, 200);
        this.f1951i = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 50, 50, 50);
        this.f1952j = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f1943a = new Paint();
        this.f1944b = new Paint();
        this.f1945c = new Paint();
        this.f1946d = true;
        this.f1947e = true;
        this.mText = null;
        this.f1948f = new Rect();
        this.f1949g = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 0, 0, 0);
        this.f1950h = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 200, 200, 200);
        this.f1951i = Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, 50, 50, 50);
        this.f1952j = 4;
        a(context, attributeSet);
    }
}
