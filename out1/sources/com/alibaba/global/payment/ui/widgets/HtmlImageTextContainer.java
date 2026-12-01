package com.alibaba.global.payment.ui.widgets;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HtmlImageTextContainer extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f12042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f12043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f12044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f12047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f12048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f12049h;

    public class a implements Html.ImageGetter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.alibaba.global.payment.ui.widgets.HtmlImageTextContainer$a$a, reason: collision with other inner class name */
        public class C0098a implements yj.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f12051a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f12052b;

            public C0098a(String str, String str2) {
                this.f12051a = str;
                this.f12052b = str2;
            }

            @Override // yj.b
            public final void a(@NotNull Bitmap bitmap) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "626468841")) {
                    iSurgeon.surgeon$dispatch("626468841", new Object[]{this, bitmap});
                    return;
                }
                HtmlImageTextContainer htmlImageTextContainer = HtmlImageTextContainer.this;
                if (TextUtils.equals(this.f12051a, htmlImageTextContainer.f12046e)) {
                    int width = bitmap.getWidth();
                    String str = this.f12052b;
                    if (width <= 0 || bitmap.getHeight() <= 0) {
                        htmlImageTextContainer.f12043b.remove(str);
                        return;
                    }
                    htmlImageTextContainer.f12043b.put(str, bitmap);
                    if (!TextUtils.isEmpty(htmlImageTextContainer.f12045d)) {
                        htmlImageTextContainer.f12048g.setText(Html.fromHtml(htmlImageTextContainer.f12045d, htmlImageTextContainer.f12049h, null));
                    }
                    if (htmlImageTextContainer.f12042a != null) {
                        htmlImageTextContainer.f12042a.a(htmlImageTextContainer.f12048g);
                    }
                }
            }
        }

        public a() {
        }

        @Override // android.text.Html.ImageGetter
        public final Drawable getDrawable(String str) {
            dp0.d dVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-692296760")) {
                return (Drawable) iSurgeon.surgeon$dispatch("-692296760", new Object[]{this, str});
            }
            HtmlImageTextContainer htmlImageTextContainer = HtmlImageTextContainer.this;
            Bitmap bitmap = (Bitmap) htmlImageTextContainer.f12043b.get(str);
            Bitmap bitmap2 = (Bitmap) htmlImageTextContainer.f12044c.get(str);
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap2);
                bitmapDrawable.setBounds(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
                return bitmapDrawable;
            }
            htmlImageTextContainer.f12044c.remove(str);
            if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
                if (bitmap != null) {
                    htmlImageTextContainer.f12043b.remove(str);
                }
                if (yj.a.f17348b != null) {
                    yj.a.f17348b.c(str, new C0098a(htmlImageTextContainer.f12046e, str));
                }
            } else {
                Bitmap bitmapCreateBitmap = null;
                for (int i10 = 0; i10 < 2 && bitmapCreateBitmap == null; i10++) {
                    try {
                        int width = (int) (htmlImageTextContainer.f12047f.getWidth() * 0.95f);
                        if (width == 0 && (dVar = yj.a.f17349c) != null && dVar.b() != null) {
                            width = yj.a.f17349c.b().intValue();
                        }
                        int height = (int) ((((((double) bitmap.getHeight()) * 1.0d) * ((double) width)) / ((double) bitmap.getWidth())) + 0.5d);
                        int iA = com.alibaba.global.payment.sdk.util.h.a(htmlImageTextContainer.getContext(), 18.0f);
                        int i11 = (iA * 2) + height;
                        bitmapCreateBitmap = Bitmap.createBitmap(width, i11, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        canvas.drawARGB(0, 255, 255, 255);
                        canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, iA, width, i11 - iA), (Paint) null);
                        htmlImageTextContainer.f12044c.put(str, bitmapCreateBitmap);
                        htmlImageTextContainer.f12043b.remove(str);
                    } catch (OutOfMemoryError e10) {
                        e10.printStackTrace();
                        Context context = sj.f.f15910b;
                        if (context != null && (context instanceof Application)) {
                            ((Application) context).onLowMemory();
                        }
                    }
                }
                if (bitmapCreateBitmap != null) {
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
                    bitmapDrawable2.setBounds(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                    return bitmapDrawable2;
                }
            }
            return null;
        }
    }

    public interface b {
        void a(TextView textView);
    }

    public HtmlImageTextContainer(@NonNull Context context) {
        this(context, null);
    }

    public void clearBitmap() {
        HashMap map = this.f12044c;
        HashMap map2 = this.f12043b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605691859")) {
            iSurgeon.surgeon$dispatch("605691859", new Object[]{this});
            return;
        }
        for (Bitmap bitmap : map2.values()) {
            if (!bitmap.isRecycled()) {
                bitmap.isRecycled();
            }
        }
        map2.clear();
        for (Bitmap bitmap2 : map.values()) {
            if (!bitmap2.isRecycled()) {
                bitmap2.isRecycled();
            }
        }
        map.clear();
    }

    public void setHtml(String str) {
        TextView textView = this.f12048g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095490772")) {
            iSurgeon.surgeon$dispatch("-1095490772", new Object[]{this, str});
            return;
        }
        if (TextUtils.equals(this.f12045d, str)) {
            return;
        }
        this.f12045d = str;
        this.f12046e = UUID.randomUUID().toString();
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
            textView.setText((CharSequence) null);
        } else {
            textView.setVisibility(0);
            textView.setText(Html.fromHtml(str, this.f12049h, null));
        }
        b bVar = this.f12042a;
        if (bVar != null) {
            bVar.a(textView);
        }
    }

    public void setHtmlHandler(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627316807")) {
            iSurgeon.surgeon$dispatch("1627316807", new Object[]{this, bVar});
        } else {
            this.f12042a = bVar;
        }
    }

    public HtmlImageTextContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HtmlImageTextContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12049h = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233498603")) {
            iSurgeon.surgeon$dispatch("1233498603", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560415, (ViewGroup) this, true);
        this.f12047f = findViewById(2131368258);
        this.f12048g = (TextView) findViewById(2131367211);
        this.f12043b = new HashMap(1);
        this.f12044c = new HashMap(1);
        this.f12046e = UUID.randomUUID().toString();
    }
}
