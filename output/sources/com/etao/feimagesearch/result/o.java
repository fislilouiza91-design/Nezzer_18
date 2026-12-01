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
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.ju.track.constants.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f42018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HorizontalScrollView f42019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f42020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f42021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f42022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f42023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f42024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f42025h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f42026i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f42027j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42028k = false;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f42029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RectF f42030b;

        public a(int i12, RectF rectF) {
            this.f42029a = i12;
            this.f42030b = rectF;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i12;
            o oVar = o.this;
            int i13 = oVar.f42025h;
            int i14 = this.f42029a;
            if (i14 != i13) {
                if ((i13 < oVar.f42024g.size() || i14 < oVar.f42024g.size()) && (i12 = oVar.f42025h) >= 0 && i14 >= 0) {
                    ((com.etao.feimagesearch.result.a) oVar.f42024g.get(i12)).a(false);
                    ((com.etao.feimagesearch.result.a) oVar.f42024g.get(i14)).a(true);
                    oVar.f42025h = i14;
                    if (oVar.f42022e != null) {
                        o.a(oVar, (com.etao.feimagesearch.result.a) oVar.f42024g.get(i14));
                        oVar.f42022e.a(this.f42030b);
                        o.b(oVar, i14);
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
            oVar.f42028k = false;
            HorizontalScrollView horizontalScrollView = oVar.f42019b;
            int scrollX = horizontalScrollView.getScrollX();
            LinearLayout linearLayout = oVar.f42020c;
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
        this.f42021d = viewInflate;
        this.f42019b = (HorizontalScrollView) viewInflate.findViewById(2131362384);
        this.f42020c = (LinearLayout) viewInflate.findViewById(2131362382);
        View viewFindViewById = viewInflate.findViewById(2131362811);
        this.f42018a = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
    }

    public static void a(o oVar, com.etao.feimagesearch.result.a aVar) {
        oVar.getClass();
        float x12 = aVar.f41963c.getX();
        int width = aVar.f41963c.getWidth();
        HorizontalScrollView horizontalScrollView = oVar.f42019b;
        int scrollX = horizontalScrollView.getScrollX();
        if (x12 + width > horizontalScrollView.getWidth() + scrollX) {
            int width2 = (oVar.f42020c.getWidth() - horizontalScrollView.getWidth()) - scrollX;
            if (width2 > width) {
                horizontalScrollView.smoothScrollBy(width, 0);
            } else if (width2 > 0) {
                horizontalScrollView.smoothScrollTo(width2, 0);
            }
        }
    }

    public static void b(o oVar, int i12) {
        oVar.getClass();
        try {
            String str = n.f42014d;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            xf1.f.b(str, "Multiple_ImageSearch_Click", "index", String.valueOf(i12), Constants.PARAM_OUTER_SPM_CNT, "a1z65.imagesearchproductlist.multiple." + i12);
        } catch (Exception unused) {
        }
    }

    public final void c(RectF rectF) {
        if (this.f42028k) {
            return;
        }
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.f42028k = true;
        LinearLayout linearLayout = this.f42020c;
        int childCount = linearLayout.getChildCount();
        int i12 = this.f42027j;
        if (childCount > i12) {
            linearLayout.removeViewAt(i12);
            this.f42024g.remove(this.f42027j);
        }
        com.etao.feimagesearch.result.a aVarD = d(rectF);
        if (aVarD != null) {
            View view = aVarD.f41963c;
            linearLayout.addView(view);
            this.f42024g.add(aVarD);
            ((com.etao.feimagesearch.result.a) this.f42024g.get(this.f42025h)).a(false);
            this.f42025h = this.f42024g.size() - 1;
            aVarD.a(true);
            if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMarginEnd(com.google.android.play.core.splitinstall.internal.p.b(6.0f));
            }
            int size = this.f42024g.size() - 1;
            try {
                String str = n.f42014d;
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Constants.PARAM_OUTER_SPM_CNT, (Object) ("a1z65.imagesearchproductlist.multiple." + size));
                    xf1.f.f72972a.f(SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM, str, "Add_ImageSearch_Exposure", jSONObject.toJSONString());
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
        LinearLayout linearLayout = this.f42020c;
        com.etao.feimagesearch.result.a aVar = new com.etao.feimagesearch.result.a(LayoutInflater.from(linearLayout.getContext()).inflate(2131559560, (ViewGroup) linearLayout, false));
        Bitmap bitmap = this.f42023f;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == 0 || height == 0) {
            bitmapCreateBitmap = null;
        } else {
            float f12 = width;
            float f13 = rectF.left * f12;
            int i12 = (int) f13;
            float f14 = height;
            float f15 = rectF.top * f14;
            int i13 = (int) f15;
            int i14 = (int) ((rectF.right * f12) - f13);
            int i15 = (int) ((rectF.bottom * f14) - f15);
            if (i14 <= 0 || i15 <= 0) {
                bitmapCreateBitmap = null;
            } else {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i12, i13, i14, i15);
                } catch (Exception e12) {
                    e12.printStackTrace();
                    bitmapCreateBitmap = null;
                }
            }
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        aVar.f41961a.setImageBitmap(bitmapCreateBitmap);
        return aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        j jVar = this.f42022e;
        if (jVar != null && view == this.f42018a) {
            jVar.f41988a.f41991b.i();
        }
    }
}
