package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.app.q;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHESaleTextProgressBar extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int LAYOUT_MODE_NORMAL = 0;
    public static final int LAYOUT_MODE_R2L = 1;
    public static final int STATUS_COMPLETE = 2;
    public static final int STATUS_ING = 1;
    public static final int STATUS_INIT = 0;
    public static final String TAG = "AHESaleTextProgressBar";
    public static final int VISIBLE = 0;
    public int A;
    public final a B;
    public int C;
    public final int a;
    public final int b;
    public final int c;
    public int d;
    public final int e;
    public final int f;
    public final int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public final float m;
    public String n;
    public final boolean o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final RectF s;
    public final Rect t;
    public float totalAnimDuration;
    public int u;
    public int v;
    public int w;
    public Bitmap x;
    public String y;
    public Bitmap z;

    public class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.component.ahe.view.AHESaleTextProgressBar$a$a, reason: collision with other inner class name */
        public class RunnableC0084a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0084a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "79804995")) {
                    iSurgeon.surgeon$dispatch("79804995", new Object[]{this});
                } else {
                    AHESaleTextProgressBar.this.d();
                }
            }
        }

        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-758719467")) {
                iSurgeon.surgeon$dispatch("-758719467", new Object[]{this, message});
                return;
            }
            super.handleMessage(message);
            AHESaleTextProgressBar aHESaleTextProgressBar = AHESaleTextProgressBar.this;
            if (aHESaleTextProgressBar.C == 0 || message.arg1 > aHESaleTextProgressBar.C) {
                return;
            }
            aHESaleTextProgressBar.setProgress(message.arg1);
            aHESaleTextProgressBar.B.post(new RunnableC0084a());
        }
    }

    public AHESaleTextProgressBar(Context context) {
        this(context, null);
    }

    private void setRectF(int i) {
        RectF rectF = this.s;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-76693396")) {
            iSurgeon.surgeon$dispatch("-76693396", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        int i2 = this.a;
        if (i2 == 0) {
            rectF.left = getPaddingLeft();
            rectF.top = getPaddingTop();
            rectF.right = i - getPaddingRight();
            rectF.bottom = this.u - getPaddingBottom();
            return;
        }
        if (i2 == 1) {
            rectF.left = i - getPaddingRight();
            rectF.top = getPaddingTop();
            rectF.right = getPaddingLeft();
            rectF.bottom = this.u - getPaddingBottom();
        }
    }

    public final void a(Canvas canvas, int i, int i2, Paint paint) {
        RectF rectF = this.s;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334068056")) {
            iSurgeon.surgeon$dispatch("334068056", new Object[]{this, canvas, 0, Integer.valueOf(i), Integer.valueOf(i2), paint});
            return;
        }
        paint.setColor(i2);
        canvas.save();
        int i3 = this.a;
        if (i3 == 0) {
            rectF.left = 0;
            rectF.right = i;
        } else if (i3 == 1) {
            rectF.left = getWidth();
            rectF.right = getWidth() - i;
        }
        float f = this.v;
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.restore();
    }

    public void animToProgress(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340689029")) {
            iSurgeon.surgeon$dispatch("340689029", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.A = (int) (this.totalAnimDuration / i);
        StringBuilder sbA = q.a(i, " targetProgress = ", ", drawGap = ");
        sbA.append(this.A);
        ph.e.j("progressbar", new Object[]{sbA.toString()});
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2118934992")) {
            iSurgeon2.surgeon$dispatch("-2118934992", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.C = i;
        if (i > this.i) {
            d();
        }
    }

    public final void b(Canvas canvas, int i, int i2, int i3, String str, Paint paint) {
        Rect rect = this.t;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296855581")) {
            iSurgeon.surgeon$dispatch("-296855581", new Object[]{this, canvas, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str, paint});
            return;
        }
        paint.setColor(i);
        canvas.save();
        int i4 = this.a;
        if (i4 == 0) {
            canvas.clipRect(i2, 0, i3, getMeasuredHeight());
            canvas.drawText(str, this.v, (rect.height() / 2) + (getHeight() / 2), paint);
        } else if (i4 == 1) {
            canvas.clipRect(getWidth() - i2, 0, getWidth() - i3, getMeasuredHeight());
            canvas.drawText(str, (getWidth() - rect.width()) - this.v, (rect.height() / 2) + (getHeight() / 2), paint);
        }
        canvas.restore();
    }

    public final Bitmap c() {
        Bitmap bitmap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038982925")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-2038982925", new Object[]{this});
        }
        if (!TextUtils.isEmpty(this.y) && (bitmap = this.z) != null && !bitmap.isRecycled()) {
            return this.z;
        }
        if (this.x == null) {
            if (this.a == 0) {
                this.x = BitmapFactory.decodeResource(getResources(), 2131231854);
            } else {
                this.x = BitmapFactory.decodeResource(getResources(), 2131231855);
            }
        }
        return this.x;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10573954")) {
            iSurgeon.surgeon$dispatch("-10573954", new Object[]{this});
            return;
        }
        a aVar = this.B;
        Message messageObtainMessage = aVar.obtainMessage();
        int i = this.i + 1;
        this.i = i;
        messageObtainMessage.arg1 = i;
        aVar.sendMessageDelayed(messageObtainMessage, this.A);
    }

    public Bitmap getProgressBitmap(Bitmap bitmap, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898415573")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1898415573", new Object[]{this, bitmap, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect = new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        RectF rectF = new RectF(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        if (this.a == 0) {
            new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
            new RectF(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        } else {
            new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
            new RectF(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        }
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        float f = this.u / 2;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint = this.r;
        Paint paint2 = this.p;
        Paint paint3 = this.q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440640241")) {
            iSurgeon.surgeon$dispatch("1440640241", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        int i = this.i;
        if (i <= 0) {
            this.w = 0;
        } else if (i >= this.h) {
            this.w = 2;
        } else {
            this.w = 1;
        }
        int width = (int) ((i / this.h) * getWidth());
        if (width >= getWidth()) {
            width = getWidth();
        }
        int i2 = this.w;
        if (i2 == 1) {
            a(canvas, getWidth(), this.k, paint);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-376231793")) {
                iSurgeon2.surgeon$dispatch("-376231793", new Object[]{this, canvas, Integer.valueOf(width)});
            } else {
                a(canvas, width, this.j, paint3);
            }
            try {
                Bitmap progressBitmap = getProgressBitmap(c(), width, this.u);
                if (this.a == 0) {
                    canvas.drawBitmap(progressBitmap, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, paint3);
                } else {
                    canvas.drawBitmap(progressBitmap, getWidth() - width, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, paint3);
                }
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else if (i2 == 0) {
            a(canvas, getWidth(), this.k, paint3);
        } else {
            a(canvas, getWidth(), this.k, paint);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-376231793")) {
                iSurgeon3.surgeon$dispatch("-376231793", new Object[]{this, canvas, Integer.valueOf(width)});
            } else {
                a(canvas, width, this.j, paint3);
            }
            try {
                canvas.drawBitmap(getProgressBitmap(c(), width, this.u), CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, paint3);
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-642401985")) {
            iSurgeon4.surgeon$dispatch("-642401985", new Object[]{this, canvas});
            return;
        }
        if (this.o) {
            int i3 = this.w;
            if (i3 != 1) {
                if (i3 != 2) {
                    paint2.setColor(this.j);
                } else {
                    paint2.setColor(-1);
                }
            }
            String str = this.n;
            paint2.getTextBounds(str, 0, str.length(), this.t);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-369764371")) {
                iSurgeon5.surgeon$dispatch("-369764371", new Object[]{this, canvas});
            } else {
                b(canvas, -1, this.v, (int) ((this.i / this.h) * getWidth()), this.n, this.p);
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "483049547")) {
                iSurgeon6.surgeon$dispatch("483049547", new Object[]{this, canvas});
            } else {
                b(canvas, this.d, (int) ((this.i / this.h) * getWidth()), getWidth() + this.v, this.n, this.p);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336201068")) {
            iSurgeon.surgeon$dispatch("-336201068", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.f;
        if (mode != 1073741824) {
            size = this.g + i3;
        }
        if (mode2 == 1073741824) {
            this.u = size2;
        } else {
            this.u = i3;
        }
        this.v = this.u / 2;
        setRectF(size);
        setMeasuredDimension(size, this.u);
    }

    public void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321669276")) {
            iSurgeon.surgeon$dispatch("-1321669276", new Object[]{this});
            return;
        }
        this.i = 0;
        this.w = 0;
        invalidate();
    }

    public void setBgTextColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2077587333")) {
            iSurgeon.surgeon$dispatch("-2077587333", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.d = i;
        }
    }

    public void setMaxProgress(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632456891")) {
            iSurgeon.surgeon$dispatch("1632456891", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.h = i;
        }
    }

    public void setProgress(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911680511")) {
            iSurgeon.surgeon$dispatch("911680511", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.i = i;
            invalidate();
        }
    }

    public void setProgressBgColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797133765")) {
            iSurgeon.surgeon$dispatch("-1797133765", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.k = i;
            this.r.setColor(i);
        }
    }

    public void setProgressColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397536576")) {
            iSurgeon.surgeon$dispatch("-1397536576", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.j = i;
            this.q.setColor(i);
        }
    }

    public void setProgressImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049127322")) {
            iSurgeon.surgeon$dispatch("2049127322", new Object[]{this, str});
            return;
        }
        if (TextUtils.equals(str, this.y)) {
            return;
        }
        this.y = str;
        if (TextUtils.isEmpty(str)) {
            this.z = null;
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "513607242")) {
            iSurgeon2.surgeon$dispatch("513607242", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            te.g.n().q(new i(this, str), RequestParams.p().O0(str).e(true));
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-608371890")) {
            iSurgeon.surgeon$dispatch("-608371890", new Object[]{this, str});
        } else {
            this.n = str;
        }
    }

    public void setTextColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277236800")) {
            iSurgeon.surgeon$dispatch("-277236800", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.l = i;
            this.p.setColor(i);
        }
    }

    public AHESaleTextProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AHESaleTextProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.b = Color.parseColor("#FF6600");
        this.c = Color.parseColor("#F2F2F2");
        this.d = Color.parseColor("#FF6600");
        this.e = (int) TypedValue.applyDimension(2, 10.0f, getResources().getDisplayMetrics());
        this.f = (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
        this.g = (int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics());
        this.h = 100;
        this.i = 0;
        this.n = InitSecurityBridge.BLANK_STRING;
        this.totalAnimDuration = 700.0f;
        this.A = 10;
        this.B = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650821994")) {
            iSurgeon.surgeon$dispatch("-1650821994", new Object[]{this, attributeSet, Integer.valueOf(i)});
        } else {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.K3, i, 0);
            for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 1) {
                    this.h = typedArrayObtainStyledAttributes.getInteger(index, this.h);
                } else {
                    int i3 = this.b;
                    if (index == 2) {
                        this.j = typedArrayObtainStyledAttributes.getColor(index, i3);
                    } else if (index == 6) {
                        this.k = typedArrayObtainStyledAttributes.getColor(index, this.c);
                    } else if (index == 3) {
                        this.l = typedArrayObtainStyledAttributes.getColor(index, i3);
                    } else if (index == 4) {
                        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.e);
                    } else if (index == 5) {
                        this.o = typedArrayObtainStyledAttributes.getInteger(index, 0) == 0;
                    } else if (index == 0) {
                        int integer = typedArrayObtainStyledAttributes.getInteger(index, this.i);
                        if (integer <= 0) {
                            this.w = 0;
                        } else {
                            int i4 = this.h;
                            if (integer < i4) {
                                this.i = integer;
                            } else {
                                this.i = i4;
                            }
                        }
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "482459173")) {
            iSurgeon2.surgeon$dispatch("482459173", new Object[]{this});
        } else {
            int i5 = this.b;
            this.j = i5;
            this.k = this.c;
            this.l = i5;
            this.m = this.e;
            this.o = true;
            Paint paint = new Paint();
            this.p = paint;
            paint.setTextSize(this.m);
            this.p.setAntiAlias(true);
            this.p.setColor(this.l);
            this.p.setFakeBoldText(true);
            this.t = new Rect();
            Paint paint2 = new Paint();
            this.q = paint2;
            paint2.setColor(this.j);
            this.q.setStrokeWidth(this.u);
            Paint paint3 = this.q;
            Paint.Style style = Paint.Style.FILL;
            paint3.setStyle(style);
            this.q.setAntiAlias(true);
            this.s = new RectF();
            Paint paint4 = new Paint();
            this.r = paint4;
            paint4.setColor(this.k);
            this.r.setStrokeWidth(this.u);
            this.r.setStyle(style);
            this.r.setAntiAlias(true);
        }
        this.w = 0;
        this.i = 0;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1248596937") ? ((Boolean) iSurgeon3.surgeon$dispatch("-1248596937", new Object[0])).booleanValue() : ((com.aidc.immortal.a.a.getApplicationInfo().flags & 4194304) == 4194304) && (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1)) {
            this.a = 1;
        } else {
            this.a = 0;
        }
    }
}
