package com.etao.feimagesearch.result;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnClickListener {
    public final View a;
    public final HorizontalScrollView b;
    public final LinearLayout c;
    public final View d;
    public j e;
    public Bitmap f;
    public ArrayList g;
    public int h = 0;
    public boolean i = false;
    public int j = 0;
    public boolean k = false;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ RectF b;

        public a(int i, RectF rectF) {
            this.a = i;
            this.b = rectF;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            o oVar = o.this;
            int i2 = oVar.h;
            int i3 = this.a;
            if (i3 != i2) {
                if ((i2 < oVar.g.size() || i3 < oVar.g.size()) && (i = oVar.h) >= 0 && i3 >= 0) {
                    ((com.etao.feimagesearch.result.a) oVar.g.get(i)).a(false);
                    ((com.etao.feimagesearch.result.a) oVar.g.get(i3)).a(true);
                    oVar.h = i3;
                    if (oVar.e != null) {
                        o.a(oVar, (com.etao.feimagesearch.result.a) oVar.g.get(i3));
                        oVar.e.a(this.b);
                        o.b(oVar, i3);
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o oVar = o.this;
            oVar.k = false;
            HorizontalScrollView horizontalScrollView = oVar.b;
            int scrollX = horizontalScrollView.getScrollX();
            LinearLayout linearLayout = oVar.c;
            int width = linearLayout.getWidth();
            int width2 = linearLayout.getWidth() - horizontalScrollView.getWidth();
            if (width > horizontalScrollView.getWidth() + scrollX) {
                try {
                    if (linearLayout.getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
                        horizontalScrollView.smoothScrollTo(0, 0);
                        return;
                    }
                } catch (Exception unused) {
                }
                horizontalScrollView.smoothScrollTo(width2, 0);
            }
        }
    }

    public o(Context context, LinearLayout linearLayout) {
        View viewInflate = LayoutInflater.from(context).inflate(2131559213, (ViewGroup) linearLayout, false);
        this.d = viewInflate;
        this.b = (HorizontalScrollView) viewInflate.findViewById(2131362384);
        this.c = (LinearLayout) viewInflate.findViewById(2131362382);
        View viewFindViewById = viewInflate.findViewById(2131362811);
        this.a = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
    }

    public static void a(o oVar, com.etao.feimagesearch.result.a aVar) {
        oVar.getClass();
        float x = aVar.c.getX();
        int width = aVar.c.getWidth();
        HorizontalScrollView horizontalScrollView = oVar.b;
        int scrollX = horizontalScrollView.getScrollX();
        if (x + width > horizontalScrollView.getWidth() + scrollX) {
            int width2 = (oVar.c.getWidth() - horizontalScrollView.getWidth()) - scrollX;
            if (width2 > width) {
                horizontalScrollView.smoothScrollBy(width, 0);
            } else if (width2 > 0) {
                horizontalScrollView.smoothScrollTo(width2, 0);
            }
        }
    }

    public static void b(o oVar, int i) {
        oVar.getClass();
        try {
            String str = n.d;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            xf1.f.b(str, "Multiple_ImageSearch_Click", "index", String.valueOf(i), "spm-cnt", "a1z65.imagesearchproductlist.multiple." + i);
        } catch (Exception unused) {
        }
    }

    public final void c(RectF rectF) {
        if (this.k) {
            return;
        }
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.k = true;
        LinearLayout linearLayout = this.c;
        int childCount = linearLayout.getChildCount();
        int i = this.j;
        if (childCount > i) {
            linearLayout.removeViewAt(i);
            this.g.remove(this.j);
        }
        com.etao.feimagesearch.result.a aVarD = d(rectF);
        if (aVarD != null) {
            View view = aVarD.c;
            linearLayout.addView(view);
            this.g.add(aVarD);
            ((com.etao.feimagesearch.result.a) this.g.get(this.h)).a(false);
            this.h = this.g.size() - 1;
            aVarD.a(true);
            if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMarginEnd(com.google.android.play.core.splitinstall.internal.p.b(6.0f));
            }
            int size = this.g.size() - 1;
            try {
                String str = n.d;
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("spm-cnt", "a1z65.imagesearchproductlist.multiple." + size);
                    xf1.f.a.f(2201, str, "Add_ImageSearch_Exposure", jSONObject.toJSONString());
                }
            } catch (Exception unused) {
            }
            view.setOnClickListener(new a(size, rectF2));
            linearLayout.postDelayed(new b(), 200L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    public final com.etao.feimagesearch.result.a d(RectF rectF) {
        Bitmap bitmapCreateBitmap;
        LinearLayout linearLayout = this.c;
        com.etao.feimagesearch.result.a aVar = new com.etao.feimagesearch.result.a(LayoutInflater.from(linearLayout.getContext()).inflate(2131559560, (ViewGroup) linearLayout, false));
        Bitmap bitmap = this.f;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == 0 || height == 0) {
            bitmapCreateBitmap = null;
        } else {
            float f = width;
            float f2 = rectF.left * f;
            int i = (int) f2;
            float f3 = height;
            float f4 = rectF.top * f3;
            int i2 = (int) f4;
            int i3 = (int) ((rectF.right * f) - f2);
            int i4 = (int) ((rectF.bottom * f3) - f4);
            if (i3 <= 0 || i4 <= 0) {
                bitmapCreateBitmap = null;
            } else {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i, i2, i3, i4);
                } catch (Exception e) {
                    e.printStackTrace();
                    bitmapCreateBitmap = null;
                }
            }
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        aVar.a.setImageBitmap(bitmapCreateBitmap);
        return aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        j jVar = this.e;
        if (jVar != null && view == this.a) {
            jVar.a.b.i();
        }
    }
}
