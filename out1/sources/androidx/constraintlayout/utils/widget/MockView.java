package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f1420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1424j;
    protected String mText;

    public MockView(Context context) {
        super(context);
        this.f1415a = new Paint();
        this.f1416b = new Paint();
        this.f1417c = new Paint();
        this.f1418d = true;
        this.f1419e = true;
        this.mText = null;
        this.f1420f = new Rect();
        this.f1421g = Color.argb(255, 0, 0, 0);
        this.f1422h = Color.argb(255, 200, 200, 200);
        this.f1423i = Color.argb(255, 50, 50, 50);
        this.f1424j = 4;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.x2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.mText = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.f1418d = typedArrayObtainStyledAttributes.getBoolean(index, this.f1418d);
                } else if (index == 0) {
                    this.f1421g = typedArrayObtainStyledAttributes.getColor(index, this.f1421g);
                } else if (index == 2) {
                    this.f1423i = typedArrayObtainStyledAttributes.getColor(index, this.f1423i);
                } else if (index == 3) {
                    this.f1422h = typedArrayObtainStyledAttributes.getColor(index, this.f1422h);
                } else if (index == 5) {
                    this.f1419e = typedArrayObtainStyledAttributes.getBoolean(index, this.f1419e);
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
        int i11 = this.f1421g;
        Paint paint = this.f1415a;
        paint.setColor(i11);
        paint.setAntiAlias(true);
        int i12 = this.f1422h;
        Paint paint2 = this.f1416b;
        paint2.setColor(i12);
        paint2.setAntiAlias(true);
        this.f1417c.setColor(this.f1423i);
        this.f1424j = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f1424j);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f1418d) {
            width--;
            height--;
            float f10 = width;
            float f11 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f10, f11, this.f1415a);
            canvas2.drawLine(0.0f, f11, f10, 0.0f, this.f1415a);
            canvas2.drawLine(0.0f, 0.0f, f10, 0.0f, this.f1415a);
            canvas2.drawLine(f10, 0.0f, f10, f11, this.f1415a);
            canvas2.drawLine(f10, f11, 0.0f, f11, this.f1415a);
            canvas2.drawLine(0.0f, f11, 0.0f, 0.0f, this.f1415a);
        } else {
            canvas2 = canvas;
        }
        String str = this.mText;
        if (str == null || !this.f1419e) {
            return;
        }
        int length = str.length();
        Paint paint = this.f1416b;
        Rect rect = this.f1420f;
        paint.getTextBounds(str, 0, length, rect);
        float fWidth = (width - rect.width()) / 2.0f;
        float fHeight = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) fWidth, (int) fHeight);
        int i10 = rect.left;
        int i11 = this.f1424j;
        rect.set(i10 - i11, rect.top - i11, rect.right + i11, rect.bottom + i11);
        canvas2.drawRect(rect, this.f1417c);
        canvas2.drawText(this.mText, fWidth, fHeight, paint);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1415a = new Paint();
        this.f1416b = new Paint();
        this.f1417c = new Paint();
        this.f1418d = true;
        this.f1419e = true;
        this.mText = null;
        this.f1420f = new Rect();
        this.f1421g = Color.argb(255, 0, 0, 0);
        this.f1422h = Color.argb(255, 200, 200, 200);
        this.f1423i = Color.argb(255, 50, 50, 50);
        this.f1424j = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1415a = new Paint();
        this.f1416b = new Paint();
        this.f1417c = new Paint();
        this.f1418d = true;
        this.f1419e = true;
        this.mText = null;
        this.f1420f = new Rect();
        this.f1421g = Color.argb(255, 0, 0, 0);
        this.f1422h = Color.argb(255, 200, 200, 200);
        this.f1423i = Color.argb(255, 50, 50, 50);
        this.f1424j = 4;
        a(context, attributeSet);
    }
}
