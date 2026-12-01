package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f5478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Paint f5479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f5480h;

    public static a c(a aVar, com.ahe.android.hybridengine.widget.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862868881")) {
            return (a) iSurgeon.surgeon$dispatch("-1862868881", new Object[]{aVar, dVar});
        }
        if (aVar != null) {
            aVar.f5473a = dVar.e();
            aVar.f5474b = dVar.f();
            aVar.f5475c = dVar.b();
            aVar.f5476d = dVar.c();
            aVar.f5477e = dVar.d();
            return aVar;
        }
        a aVar2 = new a();
        Paint paint = new Paint();
        aVar2.f5479g = paint;
        paint.setXfermode(null);
        aVar2.f5473a = dVar.e();
        aVar2.f5475c = dVar.b();
        aVar2.f5474b = dVar.f();
        aVar2.f5476d = dVar.c();
        aVar2.f5477e = dVar.d();
        return aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b4 A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:15:0x003a, B:17:0x005d, B:27:0x006d, B:44:0x00af, B:46:0x00b4, B:48:0x00bf, B:47:0x00bc, B:29:0x0072, B:31:0x007e, B:34:0x0089, B:35:0x008a, B:37:0x008e, B:38:0x0091, B:39:0x0093, B:40:0x009d, B:43:0x00a4), top: B:66:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:15:0x003a, B:17:0x005d, B:27:0x006d, B:44:0x00af, B:46:0x00b4, B:48:0x00bf, B:47:0x00bc, B:29:0x0072, B:31:0x007e, B:34:0x0089, B:35:0x008a, B:37:0x008e, B:38:0x0091, B:39:0x0093, B:40:0x009d, B:43:0x00a4), top: B:66:0x003a }] */
    public static void d(View view, Canvas canvas, a aVar) {
        AHERuntimeContext aHERuntimeContext;
        float f10;
        float f11;
        float fMin;
        float f12;
        float f13;
        RectF rectF;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895653724")) {
            iSurgeon.surgeon$dispatch("1895653724", new Object[]{view, canvas, aVar});
            return;
        }
        if (aVar == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1080449278")) {
            iSurgeon2.surgeon$dispatch("-1080449278", new Object[]{aVar, view, canvas});
            return;
        }
        if (aVar.f5478f == null) {
            return;
        }
        try {
            canvas.save();
            int width = view.getWidth();
            int height = view.getHeight();
            aVar.b(view.getContext(), width, height);
            int width2 = aVar.f5478f.getWidth();
            int height2 = aVar.f5478f.getHeight();
            int i11 = aVar.f5474b;
            if (i11 != -3 && (i10 = aVar.f5475c) != -3) {
                if (i11 == -2 || i10 == -2) {
                    f10 = width2;
                    f11 = height2;
                    fMin = Math.max(width / f10, height / f11);
                } else if (i11 == -1 && i10 == -1) {
                    f12 = width2;
                    f13 = height2;
                } else if (i11 == -1) {
                    float f14 = height2 / width2;
                    float f15 = i10;
                    float f16 = f15 / f14;
                    f13 = f15;
                    f12 = f16;
                } else if (i10 == -1) {
                    float f17 = i11;
                    f13 = (height2 / width2) * f17;
                    f12 = f17;
                } else {
                    if (i11 == -4) {
                        f12 = width;
                    } else if (i10 == -4) {
                        f12 = i11;
                        f13 = height;
                    } else {
                        f12 = i11;
                    }
                    f13 = i10;
                }
                rectF = aVar.f5480h;
                if (rectF == null) {
                    aVar.f5480h = new RectF(0.0f, 0.0f, f12, f13);
                } else {
                    rectF.set(0.0f, 0.0f, f12, f13);
                }
                aVar.a(aVar.f5480h, width, height, aVar.f5476d);
                canvas.drawBitmap(aVar.f5478f, (Rect) null, aVar.f5480h, aVar.f5479g);
                canvas.restore();
            }
            f10 = width2;
            f11 = height2;
            fMin = Math.min(width / f10, height / f11);
            f12 = f10 * fMin;
            f13 = f11 * fMin;
            rectF = aVar.f5480h;
            if (rectF == null) {
                aVar.f5480h = new RectF(0.0f, 0.0f, f12, f13);
            } else {
                rectF.set(0.0f, 0.0f, f12, f13);
            }
            aVar.a(aVar.f5480h, width, height, aVar.f5476d);
            canvas.drawBitmap(aVar.f5478f, (Rect) null, aVar.f5480h, aVar.f5479g);
            canvas.restore();
        } catch (Exception e10) {
            Object tag = view.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (!(tag instanceof AHEWidgetNode) || (aHERuntimeContext = ((AHEWidgetNode) tag).getAHERuntimeContext()) == null) {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AEHybridX");
                com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210002);
                aVar2.f5163e = n4.a.a(e10);
                if (hVar.f5156c == null) {
                    hVar.f5156c = new ArrayList();
                }
                hVar.f5156c.add(aVar2);
                AHEAppMonitor.h(hVar);
                return;
            }
            com.ahe.android.hybridengine.h hVar2 = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
            com.ahe.android.hybridengine.h.a aVar3 = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210001);
            if (hVar2.f5156c == null) {
                hVar2.f5156c = new ArrayList();
            }
            hVar2.f5156c.add(aVar3);
            aVar3.f5163e = n4.a.a(e10);
            hVar2.f5155b = aHERuntimeContext.k();
            if (aHERuntimeContext.f() != null) {
                hVar2.b(aHERuntimeContext.f().a());
            }
            AHEAppMonitor.h(hVar2);
        }
    }

    public static String e(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340386278")) {
            return (String) iSurgeon.surgeon$dispatch("340386278", new Object[]{aVar});
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f5473a;
    }

    public static void f(a aVar, Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "299958575")) {
            iSurgeon.surgeon$dispatch("299958575", new Object[]{aVar, bitmap});
            return;
        }
        if (aVar != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-936262027")) {
                iSurgeon2.surgeon$dispatch("-936262027", new Object[]{aVar, bitmap});
            } else {
                aVar.f5478f = bitmap;
            }
        }
    }

    public final void a(RectF rectF, int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723653668")) {
            iSurgeon.surgeon$dispatch("1723653668", new Object[]{this, rectF, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
        }
        float f10 = i10;
        float fWidth = (f10 - rectF.width()) / 2.0f;
        float f11 = i11;
        float fHeight = (f11 - rectF.height()) / 2.0f;
        switch (i12) {
            case 0:
                rectF.offsetTo(0.0f, 0.0f);
                break;
            case 1:
                rectF.offsetTo(0.0f, fHeight);
                break;
            case 2:
                rectF.offsetTo(0.0f, f11 - rectF.height());
                break;
            case 3:
                rectF.offsetTo(fWidth, 0.0f);
                break;
            case 4:
                rectF.offsetTo(fWidth, fHeight);
                break;
            case 5:
                rectF.offsetTo(fWidth, f11 - rectF.height());
                break;
            case 6:
                rectF.offsetTo(f10 - rectF.width(), 0.0f);
                break;
            case 7:
                rectF.offsetTo(f10 - rectF.width(), fHeight);
                break;
            case 8:
                rectF.offsetTo(f10 - rectF.width(), f11 - rectF.height());
                break;
        }
    }

    public final void b(Context context, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196962437")) {
            iSurgeon.surgeon$dispatch("1196962437", new Object[]{this, context, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (TextUtils.isEmpty(this.f5477e)) {
            return;
        }
        try {
            String[] strArrSplit = this.f5477e.split(" ");
            if (strArrSplit.length == 1) {
                String str = strArrSplit[0];
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if ("contain".equals(str)) {
                    this.f5474b = -3;
                    this.f5475c = -3;
                    return;
                }
                if ("cover".equals(str)) {
                    this.f5474b = -2;
                    this.f5475c = -2;
                    return;
                }
                if ("auto".equals(str)) {
                    this.f5474b = -1;
                    this.f5475c = -1;
                    return;
                }
                if ("100%".equals(str)) {
                    this.f5474b = -4;
                    this.f5475c = -4;
                    return;
                }
                if (str.endsWith("%")) {
                    this.f5474b = (Integer.parseInt(str.replace("%", CodeInputView.EMPTY_TEXT)) * i10) / 100;
                    this.f5475c = -1;
                    return;
                }
                if (str.endsWith("ap")) {
                    this.f5474b = o6.d.b(Float.parseFloat(str.replace("ap", CodeInputView.EMPTY_TEXT)), context);
                    this.f5475c = -1;
                    return;
                } else if (str.endsWith("np")) {
                    this.f5474b = o6.d.c(context, Float.parseFloat(str.replace("np", CodeInputView.EMPTY_TEXT)));
                    this.f5475c = -1;
                    return;
                } else if (str.endsWith("rpx")) {
                    this.f5474b = o6.d.o(Float.parseFloat(str.replace("rpx", CodeInputView.EMPTY_TEXT)), context);
                    this.f5475c = -1;
                    return;
                } else {
                    this.f5474b = o6.d.b(Float.parseFloat(str), context);
                    this.f5475c = -1;
                    return;
                }
            }
            if (strArrSplit.length == 2) {
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if ("auto".equals(str2)) {
                        this.f5474b = -1;
                    } else if ("100%".equals(str2)) {
                        this.f5474b = -4;
                    } else if ("%".equals(str2)) {
                        this.f5474b = (Integer.parseInt(str2.replace("%", CodeInputView.EMPTY_TEXT)) * i10) / 100;
                    } else if ("ap".equals(str2)) {
                        this.f5474b = o6.d.b(Float.parseFloat(str2.replace("ap", CodeInputView.EMPTY_TEXT)), context);
                    } else if ("np".equals(str2)) {
                        this.f5474b = o6.d.c(context, Float.parseFloat(str2.replace("np", CodeInputView.EMPTY_TEXT)));
                    } else if ("rpx".equals(str2)) {
                        this.f5474b = o6.d.o(Float.parseFloat(str2.replace("rpx", CodeInputView.EMPTY_TEXT)), context);
                    } else {
                        this.f5474b = o6.d.b(Float.parseFloat(str2), context);
                    }
                    if ("auto".equals(str3)) {
                        this.f5475c = -1;
                        return;
                    }
                    if ("100%".equals(str3)) {
                        this.f5475c = -4;
                        return;
                    }
                    if (str3.endsWith("%")) {
                        this.f5475c = (Integer.parseInt(str3.replace("%", CodeInputView.EMPTY_TEXT)) * i11) / 100;
                        return;
                    }
                    if (str3.endsWith("ap")) {
                        this.f5475c = o6.d.b(Float.parseFloat(str3.replace("ap", CodeInputView.EMPTY_TEXT)), context);
                        return;
                    }
                    if (str3.endsWith("np")) {
                        this.f5475c = o6.d.c(context, Float.parseFloat(str3.replace("np", CodeInputView.EMPTY_TEXT)));
                    } else if (str3.endsWith("rpx")) {
                        this.f5475c = o6.d.o(Float.parseFloat(str3.replace("rpx", CodeInputView.EMPTY_TEXT)), context);
                    } else {
                        this.f5475c = o6.d.b(Float.parseFloat(str3), context);
                    }
                }
            }
        } catch (Exception unused) {
            this.f5474b = -1;
            this.f5475c = -1;
        }
    }
}
