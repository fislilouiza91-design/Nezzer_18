package com.aliexpress.adc.sre.white;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final float b;
    public int c = 1;

    @Nullable
    public WeakReference<Bitmap> d;

    public b(int i, float f) {
        this.a = i;
        this.b = f;
    }

    public static void a(b bVar, View view, com.aliexpress.adc.utils.l.b bVar2, WhiteScreenDetectorV2.b bVar3) {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap;
        c cVar;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870980177")) {
            iSurgeon.surgeon$dispatch("870980177", new Object[]{bVar, view, bVar2, bVar3});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "this$0");
        kotlin.jvm.internal.i.f(bVar2, "$perf");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1343720456")) {
            bitmap = (Bitmap) iSurgeon2.surgeon$dispatch("-1343720456", new Object[]{bVar, view, bVar2});
        } else {
            float measuredHeight = view.getMeasuredHeight() * bVar.b;
            float measuredWidth = view.getMeasuredWidth() * bVar.b;
            if (measuredHeight * measuredWidth <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                bitmap = null;
            } else {
                bVar2.g("captureScaledView");
                int i2 = (int) measuredWidth;
                int i3 = (int) measuredHeight;
                synchronized (bVar) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1045490984")) {
                        bitmapCreateBitmap = (Bitmap) iSurgeon3.surgeon$dispatch("1045490984", new Object[]{bVar, Integer.valueOf(i2), Integer.valueOf(i3)});
                    } else {
                        WeakReference<Bitmap> weakReference = bVar.d;
                        bitmapCreateBitmap = weakReference != null ? weakReference.get() : null;
                        if (bitmapCreateBitmap == null) {
                            bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                            bVar.d = new WeakReference<>(bitmapCreateBitmap);
                        } else if (bitmapCreateBitmap.getHeight() != i3 || bitmapCreateBitmap.getWidth() != i2) {
                            bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                            bVar.d = new WeakReference<>(bitmapCreateBitmap);
                        }
                    }
                }
                bVar2.g("createBitmap");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                float f = bVar.b;
                canvas.scale(f, f);
                view.draw(canvas);
                bVar2.g("doDraw");
                bitmap = bitmapCreateBitmap;
            }
        }
        bVar2.g("captureScaledView");
        if (bitmap == null) {
            bVar3.a(null);
            bVar2.d();
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1437518184")) {
            cVar = (c) iSurgeon4.surgeon$dispatch("1437518184", new Object[]{bVar, bitmap});
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i4 = width * height;
            int[] iArr = new int[i4];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int i5 = (height / 2) * width;
            int i6 = i4 - i5;
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < i4; i9++) {
                int i11 = iArr[i9];
                int iRed = Color.red(i11);
                int iGreen = Color.green(i11);
                int iBlue = Color.blue(i11);
                int iAlpha = Color.alpha(i11);
                if ((((double) iBlue) * 0.11d) + (((double) iGreen) * 0.59d) + (((double) iRed) * 0.3d) > bVar.a) {
                    i = CommonSearchBar.STROKE_ALPHA_OPAQUE;
                    if (i9 < i5) {
                        i7++;
                    } else {
                        i8++;
                    }
                } else {
                    i = 0;
                }
                iArr[i9] = Color.argb(iAlpha, i, i, i);
            }
            double d = ((double) i7) / ((double) i5);
            double d2 = 1;
            double d3 = d2 - d;
            double d4 = d2 - (((double) i8) / ((double) i6));
            WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
            boolean z = ((d3 > ((double) whiteDetectConfig.v()) ? 1 : (d3 == ((double) whiteDetectConfig.v()) ? 0 : -1)) >= 0) && ((d4 > ((double) whiteDetectConfig.t()) ? 1 : (d4 == ((double) whiteDetectConfig.t()) ? 0 : -1)) >= 0);
            int i12 = bVar.c;
            bVar.c = i12 + 1;
            c cVar2 = new c();
            DetectType detectType = DetectType.TYPE_CV;
            cVar2.e = detectType;
            DetectTiming detectTiming = DetectTiming.TIME_ON_PAGE_RENDER_END;
            cVar2.h = detectTiming;
            cVar2.i = detectTiming;
            cVar2.u = InitSecurityBridge.BLANK_STRING;
            cVar2.a = d3;
            cVar2.b = d4;
            cVar2.e = detectType;
            cVar2.j = z;
            cVar2.q = i12;
            cVar = cVar2;
        }
        bVar2.g("binaryAndScoreBitmap");
        bVar2.d();
        bVar3.a(cVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(@Nullable final View view, @NotNull final WhiteScreenDetectorV2.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535608021")) {
            iSurgeon.surgeon$dispatch("-1535608021", new Object[]{this, view, bVar});
            return;
        }
        bVar.b();
        if (view != 0) {
            as.g gVar = view instanceof as.g ? (as.g) view : null;
            if (gVar == null || !gVar.isDestroied()) {
                final com.aliexpress.adc.utils.l.b bVarH = new com.aliexpress.adc.utils.l.b().h("VCDetectAlgorithm");
                TaskUtil.h(new Runnable() { // from class: com.aliexpress.adc.sre.white.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.a(this.a, view, bVarH, bVar);
                    }
                }, "CVDetectAlgorithm");
                return;
            }
        }
        bVar.a(null);
    }

    @Nullable
    public final WeakReference<Bitmap> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-523689173") ? (WeakReference) iSurgeon.surgeon$dispatch("-523689173", new Object[]{this}) : this.d;
    }
}
