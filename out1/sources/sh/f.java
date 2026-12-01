package sh;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.android.bindingx.core.internal.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f15827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f15828b = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0190f f15829c = new C0190f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<String> f15830d = Arrays.asList("width", "height", "margin-left", "margin-right", "margin-top", "margin-bottom", "padding-left", "padding-right", "padding-top", "padding-bottom");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f15831e = new Handler(Looper.getMainLooper());

    public static final class a implements sh.b {

        /* JADX INFO: renamed from: sh.f$a$a, reason: collision with other inner class name */
        public class RunnableC0187a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15832a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15833b;

            public RunnableC0187a(View view, int i10) {
                this.f15832a = view;
                this.f15833b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15832a;
                Drawable background = view.getBackground();
                int i10 = this.f15833b;
                if (background == null) {
                    view.setBackgroundColor(i10);
                } else if (background instanceof ColorDrawable) {
                    ((ColorDrawable) background).setColor(i10);
                }
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Integer) {
                f.a(new RunnableC0187a(view, ((Integer) obj).intValue()));
            }
        }
    }

    public static final class b implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15834a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15835b;

            public a(View view, int i10) {
                this.f15834a = view;
                this.f15835b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15834a;
                if (view instanceof TextView) {
                    ((TextView) view).setTextColor(this.f15835b);
                }
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Integer) {
                f.a(new a(view, ((Integer) obj).intValue()));
            }
        }
    }

    public static final class c implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15836a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f15837b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f15838c;

            public a(View view, double d10, rh.h.a aVar) {
                this.f15836a = view;
                this.f15837b = d10;
                this.f15838c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f15827a;
                ((sh.c) this.f15838c).getClass();
                this.f15836a.setScrollX((int) this.f15837b);
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, ((Double) obj).doubleValue(), aVar));
            }
        }
    }

    public static final class d implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15839a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f15840b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f15841c;

            public a(View view, double d10, rh.h.a aVar) {
                this.f15839a = view;
                this.f15840b = d10;
                this.f15841c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f15827a;
                ((sh.c) this.f15841c).getClass();
                this.f15839a.setScrollY((int) this.f15840b);
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, ((Double) obj).doubleValue(), aVar));
            }
        }
    }

    public static final class e implements sh.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15842a;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15843a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15844b;

            public a(View view, int i10) {
                this.f15843a = view;
                this.f15844b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15843a;
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), this.f15844b);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15846b;

            public b(View view, int i10) {
                this.f15845a = view;
                this.f15846b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15845a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = this.f15846b;
                view.setLayoutParams(layoutParams);
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15847a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15848b;

            public c(View view, int i10) {
                this.f15847a = view;
                this.f15848b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15847a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = this.f15848b;
                view.setLayoutParams(layoutParams);
            }
        }

        public class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15849a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15850b;

            public d(View view, int i10) {
                this.f15849a = view;
                this.f15850b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15849a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = this.f15850b;
                    view.setLayoutParams(layoutParams);
                }
            }
        }

        /* JADX INFO: renamed from: sh.f$e$e, reason: collision with other inner class name */
        public class RunnableC0188e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15851a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15852b;

            public RunnableC0188e(View view, int i10) {
                this.f15851a = view;
                this.f15852b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15851a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = this.f15852b;
                    view.setLayoutParams(layoutParams);
                }
            }
        }

        /* JADX INFO: renamed from: sh.f$e$f, reason: collision with other inner class name */
        public class RunnableC0189f implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15853a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15854b;

            public RunnableC0189f(View view, int i10) {
                this.f15853a = view;
                this.f15854b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15853a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f15854b;
                    view.setLayoutParams(layoutParams);
                }
            }
        }

        public class g implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15855a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15856b;

            public g(View view, int i10) {
                this.f15855a = view;
                this.f15856b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15855a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f15856b;
                    view.setLayoutParams(layoutParams);
                }
            }
        }

        public class h implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15857a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15858b;

            public h(View view, int i10) {
                this.f15857a = view;
                this.f15858b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15857a;
                view.setPadding(this.f15858b, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        public class i implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15859a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15860b;

            public i(View view, int i10) {
                this.f15859a = view;
                this.f15860b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15859a;
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), this.f15860b, view.getPaddingBottom());
            }
        }

        public class j implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15861a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f15862b;

            public j(View view, int i10) {
                this.f15861a = view;
                this.f15862b = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f15861a;
                view.setPadding(view.getPaddingLeft(), this.f15862b, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (!(obj instanceof Double) || TextUtils.isEmpty(this.f15842a)) {
                return;
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            ((sh.c) aVar).getClass();
            int i10 = (int) dDoubleValue;
            String str2 = this.f15842a;
            str2.getClass();
            switch (str2) {
                case "padding-top":
                    f.a(new j(view, i10));
                    break;
                case "height":
                    f.a(new c(view, i10));
                    break;
                case "margin-right":
                    f.a(new RunnableC0188e(view, i10));
                    break;
                case "padding-right":
                    f.a(new i(view, i10));
                    break;
                case "width":
                    f.a(new b(view, i10));
                    break;
                case "padding-bottom":
                    f.a(new a(view, i10));
                    break;
                case "padding-left":
                    f.a(new h(view, i10));
                    break;
                case "margin-left":
                    f.a(new d(view, i10));
                    break;
                case "margin-top":
                    f.a(new RunnableC0189f(view, i10));
                    break;
                case "margin-bottom":
                    f.a(new g(view, i10));
                    break;
            }
            this.f15842a = null;
        }
    }

    public static final class g implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15863a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ float f15864b;

            public a(View view, float f10) {
                this.f15863a = view;
                this.f15864b = f10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f15863a.setAlpha(this.f15864b);
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, (float) ((Double) obj).doubleValue()));
            }
        }
    }

    public static final class h implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Map f15865a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f15866b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f15867c;

            public a(View view, Object obj, Map map) {
                this.f15865a = map;
                this.f15866b = view;
                this.f15867c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map map = this.f15865a;
                int iB = f.b(map);
                View view = this.f15866b;
                int iE = v.e(iB, view.getContext());
                Pair pairF = v.f(view, v.d("transformOrigin", map));
                if (iE != 0) {
                    view.setCameraDistance(iE);
                }
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setRotation((float) ((Double) this.f15867c).doubleValue());
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, obj, map));
            }
        }
    }

    public static final class i implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Map f15868a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f15869b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f15870c;

            public a(View view, Object obj, Map map) {
                this.f15868a = map;
                this.f15869b = view;
                this.f15870c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map map = this.f15868a;
                int iB = f.b(map);
                View view = this.f15869b;
                int iE = v.e(iB, view.getContext());
                Pair pairF = v.f(view, v.d("transformOrigin", map));
                if (iE != 0) {
                    view.setCameraDistance(iE);
                }
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setRotationX((float) ((Double) this.f15870c).doubleValue());
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, obj, map));
            }
        }
    }

    public static final class j implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Map f15871a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f15872b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f15873c;

            public a(View view, Object obj, Map map) {
                this.f15871a = map;
                this.f15872b = view;
                this.f15873c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map map = this.f15871a;
                int iB = f.b(map);
                View view = this.f15872b;
                int iE = v.e(iB, view.getContext());
                Pair pairF = v.f(view, v.d("transformOrigin", map));
                if (iE != 0) {
                    view.setCameraDistance(iE);
                }
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setRotationY((float) ((Double) this.f15873c).doubleValue());
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, obj, map));
            }
        }
    }

    public static final class k implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Map f15874a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f15875b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f15876c;

            public a(View view, Object obj, Map map) {
                this.f15874a = map;
                this.f15875b = view;
                this.f15876c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String strD = v.d("transformOrigin", this.f15874a);
                View view = this.f15875b;
                Pair pairF = v.f(view, strD);
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                Object obj = this.f15876c;
                if (obj instanceof Double) {
                    float fDoubleValue = (float) ((Double) obj).doubleValue();
                    view.setScaleX(fDoubleValue);
                    view.setScaleY(fDoubleValue);
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() >= 2 && (arrayList.get(0) instanceof Double) && (arrayList.get(1) instanceof Double)) {
                        double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
                        double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
                        view.setScaleX((float) dDoubleValue);
                        view.setScaleY((float) dDoubleValue2);
                    }
                }
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            f.a(new a(view, obj, map));
        }
    }

    public static final class l implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Map f15877a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f15878b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f15879c;

            public a(View view, Object obj, Map map) {
                this.f15877a = map;
                this.f15878b = view;
                this.f15879c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String strD = v.d("transformOrigin", this.f15877a);
                View view = this.f15878b;
                Pair pairF = v.f(view, strD);
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setScaleX((float) ((Double) this.f15879c).doubleValue());
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, obj, map));
            }
        }
    }

    public static final class m implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Map f15880a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f15881b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f15882c;

            public a(View view, Object obj, Map map) {
                this.f15880a = map;
                this.f15881b = view;
                this.f15882c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String strD = v.d("transformOrigin", this.f15880a);
                View view = this.f15881b;
                Pair pairF = v.f(view, strD);
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setScaleY((float) ((Double) this.f15882c).doubleValue());
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, obj, map));
            }
        }
    }

    public static final class n implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15883a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f15884b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f15885c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ double f15886d;

            public a(View view, double d10, rh.h.a aVar, double d11) {
                this.f15883a = view;
                this.f15884b = d10;
                this.f15885c = aVar;
                this.f15886d = d11;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f15827a;
                rh.h.a aVar = this.f15885c;
                ((sh.c) aVar).getClass();
                float f10 = (float) this.f15884b;
                View view = this.f15883a;
                view.setTranslationX(f10);
                ((sh.c) aVar).getClass();
                view.setTranslationY((float) this.f15886d);
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList.size() >= 2 && (arrayList.get(0) instanceof Double) && (arrayList.get(1) instanceof Double)) {
                    f.a(new a(view, ((Double) arrayList.get(0)).doubleValue(), aVar, ((Double) arrayList.get(1)).doubleValue()));
                }
            }
        }
    }

    public static final class o implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15887a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f15888b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f15889c;

            public a(View view, double d10, rh.h.a aVar) {
                this.f15887a = view;
                this.f15888b = d10;
                this.f15889c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f15827a;
                ((sh.c) this.f15889c).getClass();
                this.f15887a.setTranslationX((float) this.f15888b);
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, ((Double) obj).doubleValue(), aVar));
            }
        }
    }

    public static final class p implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f15890a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f15891b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f15892c;

            public a(View view, double d10, rh.h.a aVar) {
                this.f15890a = view;
                this.f15891b = d10;
                this.f15892c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f15827a;
                ((sh.c) this.f15892c).getClass();
                this.f15890a.setTranslationY((float) this.f15891b);
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                f.a(new a(view, ((Double) obj).doubleValue(), aVar));
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f15827a = map;
        map.put("opacity", new g());
        map.put("transform.translate", new n());
        map.put("transform.translateX", new o());
        map.put("transform.translateY", new p());
        map.put("transform.scale", new k());
        map.put("transform.scaleX", new l());
        map.put("transform.scaleY", new m());
        map.put("transform.rotate", new h());
        map.put("transform.rotateZ", new h());
        map.put("transform.rotateX", new i());
        map.put("transform.rotateY", new j());
        map.put("background-color", new a());
        map.put(Constants.DefType.DEF_TYPE_COLOR, new b());
        map.put("scroll.contentOffsetX", new c());
        map.put("scroll.contentOffsetY", new d());
    }

    public static void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f15831e.post(new rh.i(runnable));
        }
    }

    public static int b(Map map) {
        Object obj;
        if (map == null || TextUtils.isEmpty("perspective") || (obj = map.get("perspective")) == null) {
            return 0;
        }
        try {
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: sh.f$f, reason: collision with other inner class name */
    public static final class C0190f implements sh.b {
        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
        }
    }
}
