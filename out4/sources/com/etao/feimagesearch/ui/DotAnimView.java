package com.etao.feimagesearch.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.play.core.splitinstall.internal.p;
import com.google.android.play.core.splitinstall.internal.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DotAnimView extends FrameLayout {
    public static final int MODE_APPEAR = 1;
    public static final int MODE_DISAPPEAR = 3;
    public static final int MODE_HIGHLIGHT = 2;
    public static final int MODE_WAIT = 0;
    public final i[] a;
    public final RectF b;
    public i c;
    public float[] d;
    public final LinkedList e;
    public boolean f;
    public boolean g;
    public long h;
    public final LinkedList i;
    public b j;
    public final LinkedList k;
    public String l;
    public int m;
    public long n;
    public long o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final TextView t;
    public final View u;
    public boolean v;
    public RectF w;
    public static final int x = p.b(8.0f);
    public static final int y = p.b(6.0f);
    public static final int z = p.b(8.0f);
    public static final int A = p.b(2.0f);
    public static final int B = p.b(7.0f);
    public static final int C = p.b(32.0f);
    public static final Random D = new Random(32234);

    public static abstract class a implements i {
        public final ArrayList a = new ArrayList();
        public int b = 0;
        public final ArrayList c = new ArrayList();

        public final void a(int i, int i2) {
            this.c.add(Pair.create(Integer.valueOf(i), Integer.valueOf(i2)));
        }

        public final void b(int i, int i2, int i3, int i4) {
            this.a.add(new RectF(i / 100.0f, i2 / 100.0f, i3 / 100.0f, i4 / 100.0f));
        }

        public abstract int c(int i);

        public final void d(float[] fArr, Rect rect, DotAnimView dotAnimView) {
            LinkedList linkedList = new LinkedList();
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(null);
            }
            int iWidth = rect.width();
            int iHeight = rect.height();
            for (int i2 = 1; i2 < fArr.length; i2 += 2) {
                float f = (fArr[i2 - 1] - rect.left) / iWidth;
                float f2 = (fArr[i2] - rect.top) / iHeight;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                        break;
                    } else if (((RectF) arrayList.get(i3)).contains(f, f2)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    RectF rectF = (RectF) arrayList.get(i3);
                    PointF pointF = (PointF) linkedList.get(i3);
                    if (pointF == null) {
                        linkedList.set(i3, new PointF(f, f2));
                    } else {
                        float f3 = pointF.x;
                        if (Math.abs(f2 - rectF.centerY()) + Math.abs(f - rectF.centerX()) < Math.abs(pointF.y - rectF.centerY()) + Math.abs(f3 - rectF.centerX())) {
                            pointF.x = f;
                            pointF.y = f2;
                        }
                    }
                }
            }
            for (int i4 = 0; i4 < linkedList.size(); i4++) {
                if (((PointF) linkedList.get(i4)) == null) {
                    RectF rectF2 = (RectF) arrayList.get(i4);
                    linkedList.set(i4, new PointF(rectF2.centerX(), rectF2.centerY()));
                }
            }
            int iWidth2 = rect.width();
            int iHeight2 = rect.height();
            dotAnimView.k.clear();
            dotAnimView.i.clear();
            ArrayList arrayList2 = new ArrayList();
            for (int i5 = 0; i5 < linkedList.size(); i5++) {
                PointF pointF2 = (PointF) linkedList.get(i5);
                int i6 = (int) ((iWidth2 * pointF2.x) + rect.left);
                int i7 = (int) ((iHeight2 * pointF2.y) + rect.top);
                int iC = c(i5);
                b bVar = new b();
                bVar.a = i6;
                bVar.b = i7;
                bVar.c = iC;
                arrayList2.add(bVar);
                if (i5 == this.b) {
                    dotAnimView.j = bVar;
                } else {
                    dotAnimView.i.add(bVar);
                }
            }
            for (Pair pair : this.c) {
                dotAnimView.k.add(Pair.create((b) arrayList2.get(((Integer) pair.first).intValue()), (b) arrayList2.get(((Integer) pair.second).intValue())));
            }
        }
    }

    public static class b {
        public int a;
        public int b;
        public int c;
        public long d;
    }

    public static class c extends a {
        @Override // com.etao.feimagesearch.ui.DotAnimView.a
        public final int c(int i) {
            if (i == 2 || i == 7 || i == 10) {
                return DotAnimView.B;
            }
            return i == 4 ? DotAnimView.z : DotAnimView.getRandomDotSize();
        }
    }

    public static class d extends a {
        @Override // com.etao.feimagesearch.ui.DotAnimView.a
        public final int c(int i) {
            if (i == 2 || i == 5 || i == 6 || i == 10) {
                return DotAnimView.B;
            }
            return i == this.b ? DotAnimView.z : DotAnimView.getRandomDotSize();
        }
    }

    public static class e extends a {
        @Override // com.etao.feimagesearch.ui.DotAnimView.a
        public final int c(int i) {
            if (i == 3 || i == 4 || i == 5 || i == 10) {
                return DotAnimView.B;
            }
            return i == this.b ? DotAnimView.z : DotAnimView.getRandomDotSize();
        }
    }

    public static class f extends a {
        @Override // com.etao.feimagesearch.ui.DotAnimView.a
        public final int c(int i) {
            if (i == 3 || i == 4 || i == 7) {
                return DotAnimView.B;
            }
            return i == this.b ? DotAnimView.z : DotAnimView.getRandomDotSize();
        }
    }

    public static class g extends a {
        @Override // com.etao.feimagesearch.ui.DotAnimView.a
        public final int c(int i) {
            if (i == 2 || i == 6 || i == 7) {
                return DotAnimView.B;
            }
            return i == this.b ? DotAnimView.z : DotAnimView.getRandomDotSize();
        }
    }

    public static class h extends a {
        @Override // com.etao.feimagesearch.ui.DotAnimView.a
        public final int c(int i) {
            if (i == 0 || i == 4 || i == 5 || i == 8 || i == 10) {
                return DotAnimView.B;
            }
            return i == this.b ? DotAnimView.z : DotAnimView.getRandomDotSize();
        }
    }

    public interface i {
    }

    public DotAnimView(Context context) {
        this(context, null);
    }

    public static void a(b bVar, Canvas canvas, int i2, int i3, Paint paint) {
        paint.setAlpha(i2);
        canvas.drawCircle(bVar.a, bVar.b, i3, paint);
    }

    public static int access$000(long j) {
        int i2 = 200 - ((int) ((((long) 200) * j) / 800));
        if (i2 < 0) {
            return 0;
        }
        if (i2 > 200) {
            return 200;
        }
        return i2;
    }

    public static int getAppearAlpha(long j) {
        int i2 = (int) ((((long) 200) * j) / 800);
        if (i2 < 0) {
            return 0;
        }
        if (i2 > 200) {
            return 200;
        }
        return i2;
    }

    public static float getAppearAlphaF(long j) {
        float f2 = (j * 1.0f) / 800.0f;
        if (f2 < BitmapDescriptorFactory.HUE_RED) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (f2 > 1.0f) {
            return 1.0f;
        }
        return f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getRandomDotSize() {
        Random random = D;
        int i2 = x;
        int i3 = y;
        return random.nextInt(i2 - i3) + i3;
    }

    public final void b(long j) {
        ListIterator listIterator = this.e.listIterator();
        while (listIterator.hasNext()) {
            b bVar = (b) listIterator.next();
            long j2 = bVar.d + j;
            bVar.d = j2;
            if (j2 >= 600) {
                listIterator.remove();
            }
        }
    }

    public final void c() {
        if (this.j == null) {
            return;
        }
        TextView textView = this.t;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        b bVar = this.j;
        layoutParams.topMargin = bVar.b - (layoutParams.height / 2);
        int i2 = bVar.a;
        int width = getWidth() / 2;
        int i3 = z;
        if (i2 > width) {
            layoutParams.rightMargin = (i3 * 2) + (getWidth() - this.j.a);
            layoutParams.leftMargin = 0;
            layoutParams.gravity = 5;
        } else {
            layoutParams.leftMargin = (i3 * 2) + this.j.a;
            layoutParams.rightMargin = 0;
            layoutParams.gravity = 3;
        }
        textView.setLayoutParams(layoutParams);
        View view = this.u;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (this.w == null) {
            this.w = new RectF(0.25f, 0.3f, 0.75f, 0.7f);
        }
        Rect rect = new Rect(0, 0, getWidth(), getHeight());
        Rect rect2 = new Rect();
        q.e(rect, this.w, rect2);
        layoutParams2.width = rect2.width();
        layoutParams2.height = rect2.height();
        layoutParams2.leftMargin = rect2.left;
        layoutParams2.topMargin = rect2.top;
        view.setLayoutParams(layoutParams2);
    }

    public int getMode() {
        return this.m;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f2;
        float f3;
        Paint paint;
        int appearAlpha;
        int appearAlpha2;
        int i2;
        int appearAlpha3;
        float f4;
        float f5;
        float f6;
        float f7;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.n;
        this.n = jCurrentTimeMillis;
        int i3 = this.m;
        long j2 = 800;
        if (i3 != 0) {
            float f8 = BitmapDescriptorFactory.HUE_RED;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        b(j);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        boolean z2 = this.g;
                        LinkedList linkedList = this.i;
                        if (z2) {
                            f2 = 1.0f;
                            long j3 = jCurrentTimeMillis2 - this.h;
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                ((b) it.next()).d = j3;
                            }
                            this.j.d = j3;
                            TextView textView = this.t;
                            float f9 = 1.0f - ((j3 * 1.0f) / 800.0f);
                            if (f9 >= BitmapDescriptorFactory.HUE_RED) {
                                f8 = f9 > 1.0f ? 1.0f : f9;
                            }
                            textView.setAlpha(f8);
                            if (j3 > 800) {
                                switchMode(0);
                            }
                        } else {
                            this.h = jCurrentTimeMillis2;
                            this.g = true;
                            Iterator it2 = linkedList.iterator();
                            while (it2.hasNext()) {
                                ((b) it2.next()).d = 0L;
                            }
                            this.j.d = 0L;
                        }
                    }
                    f2 = 1.0f;
                    f3 = 800.0f;
                } else {
                    f2 = 1.0f;
                    b(j);
                }
                f3 = 800.0f;
            } else {
                f2 = 1.0f;
                b(j);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (this.f) {
                    j2 = 800;
                    f3 = 800.0f;
                    long j4 = jCurrentTimeMillis3 - this.h;
                    Iterator it3 = this.i.iterator();
                    while (it3.hasNext()) {
                        ((b) it3.next()).d = j4;
                    }
                    this.j.d = j4;
                    this.t.setAlpha(getAppearAlphaF(j4));
                    if (j4 > 800) {
                        switchMode(2);
                    }
                } else {
                    this.f = true;
                    this.h = jCurrentTimeMillis3;
                    synchronized (this) {
                        try {
                            Rect rect = new Rect(0, 0, getWidth(), getHeight());
                            Rect rect2 = new Rect();
                            Rect rect3 = new Rect();
                            if (this.w == null) {
                                f3 = 800.0f;
                                this.w = new RectF(0.25f, 0.3f, 0.75f, 0.7f);
                            } else {
                                f3 = 800.0f;
                            }
                            q.e(rect, this.b, rect2);
                            q.e(rect, this.w, rect3);
                            i iVar = this.a[D.nextInt(6)];
                            this.c = iVar;
                            float[] fArr = this.d;
                            if (fArr == null) {
                                fArr = new float[0];
                            }
                            ((a) iVar).d(fArr, rect3, this);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    TextView textView2 = this.t;
                    textView2.setVisibility(0);
                    this.u.setVisibility(0);
                    textView2.setAlpha(BitmapDescriptorFactory.HUE_RED);
                    textView2.setText(this.l);
                    c();
                }
            }
        } else {
            j2 = 800;
            f2 = 1.0f;
            f3 = 800.0f;
            b(j);
            if (this.n - this.o >= 50) {
                if (!this.v) {
                    LinkedList linkedList2 = this.e;
                    if (linkedList2.size() < 4) {
                        int width = getWidth();
                        int height = getHeight();
                        Random random = D;
                        int iNextInt = random.nextInt(width);
                        int iNextInt2 = random.nextInt((height * 3) / 5) + (height / 5);
                        int randomDotSize = getRandomDotSize();
                        b bVar = new b();
                        bVar.a = iNextInt;
                        bVar.b = iNextInt2;
                        bVar.c = randomDotSize;
                        linkedList2.add(bVar);
                    }
                }
                this.o = this.n;
            }
        }
        Iterator it4 = this.e.iterator();
        while (true) {
            boolean zHasNext = it4.hasNext();
            paint = this.p;
            appearAlpha = 255;
            if (!zHasNext) {
                break;
            }
            b bVar2 = (b) it4.next();
            long j5 = bVar2.d;
            int i4 = (int) ((255 * j5) / 600);
            int i5 = i4 < 127 ? i4 * 2 : (255 - i4) * 2;
            if (i5 < 0) {
                appearAlpha = 0;
            } else if (i5 <= 255) {
                appearAlpha = i5;
            }
            a(bVar2, canvas, appearAlpha, (int) ((((long) bVar2.c) * j5) / 600), paint);
        }
        if (this.m != 0 && this.f) {
            for (Pair pair : this.k) {
                b bVar3 = (b) pair.first;
                float fA = bVar3.a;
                float fA2 = bVar3.b;
                b bVar4 = (b) pair.second;
                float fA3 = bVar4.a;
                float fA4 = bVar4.b;
                int i6 = this.m;
                if (i6 != 1) {
                    if (i6 != 3) {
                        f4 = fA;
                        f5 = fA2;
                        f6 = fA4;
                        paint = paint;
                        f7 = fA3;
                        appearAlpha3 = 255;
                    } else {
                        appearAlpha3 = (access$000(((b) pair.second).d) + access$000(bVar3.d)) / 2;
                        float f10 = ((b) pair.second).d / f3;
                        if (f10 > f2) {
                            f10 = 1.0f;
                        }
                        fA = androidx.appcompat.graphics.drawable.a.a(fA3, fA, f10, fA);
                        fA2 = androidx.appcompat.graphics.drawable.a.a(fA4, fA2, f10, fA2);
                    }
                    Paint paint2 = this.s;
                    paint2.setAlpha(appearAlpha3);
                    canvas.drawLine(f4, f5, f7, f6, paint2);
                    paint = paint;
                } else {
                    appearAlpha3 = (getAppearAlpha(((b) pair.second).d) + getAppearAlpha(bVar3.d)) / 2;
                    float f11 = ((b) pair.second).d / f3;
                    if (f11 > f2) {
                        f11 = 1.0f;
                    }
                    fA3 = androidx.appcompat.graphics.drawable.a.a(fA3, fA, f11, fA);
                    fA4 = androidx.appcompat.graphics.drawable.a.a(fA4, fA2, f11, fA2);
                }
                f4 = fA;
                f5 = fA2;
                f6 = fA4;
                f7 = fA3;
                Paint paint3 = this.s;
                paint3.setAlpha(appearAlpha3);
                canvas.drawLine(f4, f5, f7, f6, paint3);
                paint = paint;
            }
            Paint paint4 = paint;
            for (b bVar5 : this.i) {
                int i7 = bVar5.c;
                int i8 = this.m;
                if (i8 != 1) {
                    if (i8 != 3) {
                        i2 = i7;
                        appearAlpha2 = 255;
                    } else {
                        appearAlpha2 = access$000(bVar5.d);
                        int i9 = bVar5.c;
                        i2 = i9 - ((int) ((((long) i9) * bVar5.d) / j2));
                    }
                    a(bVar5, canvas, appearAlpha2, i2, paint4);
                    paint4 = paint4;
                } else {
                    appearAlpha2 = getAppearAlpha(bVar5.d);
                    i2 = (int) ((((long) bVar5.c) * bVar5.d) / j2);
                }
                a(bVar5, canvas, appearAlpha2, i2, paint4);
                paint4 = paint4;
            }
            b bVar6 = this.j;
            int i10 = bVar6.c;
            int i11 = this.m;
            if (i11 == 1) {
                appearAlpha = getAppearAlpha(bVar6.d);
                b bVar7 = this.j;
                i10 = (int) ((((long) bVar7.c) * bVar7.d) / j2);
            } else if (i11 == 3) {
                appearAlpha = access$000(bVar6.d);
                b bVar8 = this.j;
                int i12 = bVar8.c;
                i10 = i12 - ((int) ((((long) i12) * bVar8.d) / j2));
            }
            a(this.j, canvas, appearAlpha, i10, this.q);
            a(this.j, canvas, appearAlpha, i10, this.r);
        }
        invalidate();
    }

    public void setLabel(String str) {
        this.l = str;
        this.t.setText(str);
    }

    public void setOnLableClickedListener(View.OnClickListener onClickListener) {
        this.u.setOnClickListener(onClickListener);
        this.t.setOnClickListener(onClickListener);
    }

    public void setStopFire(boolean z2) {
        this.v = z2;
    }

    public synchronized void setupDots(float[] fArr, RectF rectF, RectF rectF2) {
        this.b.set(rectF);
        this.d = fArr;
        this.w = rectF2;
    }

    public void switchMode(int i2) {
        this.m = i2;
        if (i2 == 1) {
            this.f = false;
            this.g = false;
        }
        if (i2 == 0) {
            this.f = false;
            this.g = false;
            this.t.setVisibility(8);
            this.u.setVisibility(8);
        }
    }

    public void updateHighlightPosition() {
        Rect rect = new Rect(0, 0, getWidth(), getHeight());
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        if (this.w == null) {
            this.w = new RectF(0.25f, 0.3f, 0.75f, 0.7f);
        }
        q.e(rect, this.b, rect2);
        q.e(rect, this.w, rect3);
        i iVar = this.c;
        if (iVar != null) {
            float[] fArr = this.d;
            if (fArr == null) {
                fArr = new float[0];
            }
            ((a) iVar).d(fArr, rect3, this);
        }
        c();
    }

    public DotAnimView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DotAnimView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        c cVar = new c();
        cVar.b(0, 0, 32, 32);
        cVar.b(45, 0, 82, 23);
        cVar.b(83, 12, 100, 33);
        cVar.b(77, 32, 93, 44);
        cVar.b(54, 38, 73, 52);
        cVar.b(76, 50, 86, 58);
        cVar.b(14, 50, 32, 62);
        cVar.b(33, 52, 50, 65);
        cVar.b(18, 69, 39, 82);
        cVar.b(31, 84, 52, 100);
        cVar.b(64, 65, 94, 88);
        cVar.b = 4;
        cVar.a(0, 1);
        cVar.a(1, 2);
        cVar.a(2, 4);
        cVar.a(4, 5);
        cVar.a(5, 3);
        cVar.a(7, 4);
        cVar.a(6, 8);
        cVar.a(8, 7);
        cVar.a(7, 9);
        cVar.a(9, 10);
        cVar.a(10, 7);
        d dVar = new d();
        dVar.b(0, 0, 18, 19);
        dVar.b(58, 0, 79, 12);
        dVar.b(81, 9, 100, 27);
        dVar.b(39, 13, 58, 32);
        dVar.b(19, 35, 37, 53);
        dVar.b(40, 41, 58, 59);
        dVar.b(66, 41, 84, 60);
        dVar.b(35, 53, 46, 63);
        dVar.b(24, 67, 36, 77);
        dVar.b(27, 79, 45, 98);
        dVar.b(66, 62, 84, 80);
        dVar.b = 3;
        dVar.a(0, 1);
        dVar.a(1, 2);
        dVar.a(2, 6);
        dVar.a(6, 5);
        dVar.a(5, 4);
        dVar.a(4, 3);
        dVar.a(7, 8);
        dVar.a(9, 10);
        e eVar = new e();
        eVar.b(56, 23, 77, 38);
        eVar.b(31, 0, 44, 11);
        eVar.b(16, 11, 30, 22);
        eVar.b(15, 34, 35, 50);
        eVar.b(50, 62, 71, 77);
        eVar.b(80, 40, 100, 53);
        eVar.b(78, 81, 98, 96);
        eVar.b(35, 81, 55, 96);
        eVar.b(5, 89, 26, 100);
        eVar.b(22, 59, 43, 73);
        eVar.b(0, 60, 10, 75);
        eVar.b = 0;
        eVar.a(1, 2);
        eVar.a(2, 3);
        eVar.a(0, 4);
        eVar.a(5, 4);
        eVar.a(4, 6);
        eVar.a(6, 7);
        eVar.a(7, 8);
        eVar.a(7, 9);
        eVar.a(9, 10);
        f fVar = new f();
        fVar.b(18, 21, 38, 35);
        fVar.b(41, 8, 61, 22);
        fVar.b(59, 23, 80, 37);
        fVar.b(52, 47, 72, 62);
        fVar.b(20, 41, 40, 56);
        fVar.b(33, 70, 52, 84);
        fVar.b(84, 82, 99, 96);
        fVar.b(3, 84, 22, 99);
        fVar.b = 5;
        fVar.a(0, 1);
        fVar.a(1, 2);
        fVar.a(2, 3);
        fVar.a(3, 4);
        fVar.a(5, 4);
        fVar.a(5, 6);
        fVar.a(3, 6);
        fVar.a(5, 7);
        g gVar = new g();
        gVar.b(34, 2, 56, 15);
        gVar.b(17, 13, 39, 26);
        gVar.b(29, 27, 50, 40);
        gVar.b(69, 23, 90, 37);
        gVar.b(41, 40, 63, 54);
        gVar.b(29, 57, 51, 70);
        gVar.b(0, 58, 14, 72);
        gVar.b(15, 80, 36, 93);
        gVar.b(50, 72, 72, 85);
        gVar.b(84, 46, 100, 59);
        gVar.b = 3;
        gVar.a(0, 1);
        gVar.a(1, 2);
        gVar.a(3, 4);
        gVar.a(4, 5);
        gVar.a(5, 6);
        gVar.a(6, 7);
        gVar.a(8, 9);
        h hVar = new h();
        hVar.b(43, 0, 63, 13);
        hVar.b(27, 17, 47, 36);
        hVar.b(41, 43, 61, 55);
        hVar.b(60, 27, 80, 44);
        hVar.b(0, 41, 22, 62);
        hVar.b(10, 74, 31, 89);
        hVar.b(33, 66, 53, 83);
        hVar.b(55, 67, 73, 82);
        hVar.b(80, 35, 100, 55);
        hVar.b(53, 88, 65, 100);
        hVar.b(65, 83, 82, 99);
        hVar.b(74, 66, 95, 82);
        hVar.b = 2;
        hVar.a(0, 1);
        hVar.a(1, 2);
        hVar.a(3, 2);
        hVar.a(0, 3);
        hVar.a(4, 5);
        hVar.a(5, 6);
        hVar.a(6, 7);
        hVar.a(7, 8);
        hVar.a(11, 10);
        hVar.a(9, 10);
        this.a = new i[]{cVar, dVar, eVar, fVar, gVar, hVar};
        this.b = new RectF(0.25f, 0.25f, 0.75f, 0.75f);
        this.e = new LinkedList();
        this.f = false;
        this.g = false;
        this.h = 0L;
        this.i = new LinkedList();
        this.k = new LinkedList();
        this.m = 0;
        this.n = 0L;
        this.o = 0L;
        Paint paint = new Paint();
        this.p = paint;
        Paint paint2 = new Paint();
        this.q = paint2;
        Paint paint3 = new Paint();
        this.r = paint3;
        Paint paint4 = new Paint();
        this.s = paint4;
        this.v = false;
        setWillNotDraw(false);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(-17146);
        paint2.setStyle(style);
        paint3.setAntiAlias(true);
        paint3.setColor(-1);
        paint3.setStrokeWidth(A);
        paint3.setStyle(Paint.Style.STROKE);
        paint4.setAntiAlias(true);
        paint4.setColor(-1);
        paint4.setStrokeWidth(2.0f);
        paint4.setStyle(style);
        TextView textView = new TextView(context);
        this.t = textView;
        View view = new View(context);
        this.u = view;
        int i3 = C;
        addView(textView, -2, i3);
        addView(view, 0, 0);
        textView.setVisibility(8);
        view.setVisibility(8);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        int i4 = i3 / 2;
        textView.setPadding(i4, 0, i4, 0);
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setBackgroundResource(2131231959);
    }
}
