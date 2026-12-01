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
import com.alibaba.android.bindingx.core.internal.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f68161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f68162b = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0924f f68163c = new C0924f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<String> f68164d = Arrays.asList("width", "height", "margin-left", "margin-right", "margin-top", "margin-bottom", "padding-left", "padding-right", "padding-top", "padding-bottom");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f68165e = new Handler(Looper.getMainLooper());

    public static final class a implements sh.b {

        /* JADX INFO: renamed from: sh.f$a$a, reason: collision with other inner class name */
        public class RunnableC0921a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68166a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68167b;

            public RunnableC0921a(View view, int i12) {
                this.f68166a = view;
                this.f68167b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68166a;
                Drawable background = view.getBackground();
                int i12 = this.f68167b;
                if (background == null) {
                    view.setBackgroundColor(i12);
                } else if (background instanceof ColorDrawable) {
                    ((ColorDrawable) background).setColor(i12);
                }
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (obj instanceof Integer) {
                f.a(new RunnableC0921a(view, ((Integer) obj).intValue()));
            }
        }
    }

    public static final class b implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68168a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68169b;

            public a(View view, int i12) {
                this.f68168a = view;
                this.f68169b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68168a;
                if (view instanceof TextView) {
                    ((TextView) view).setTextColor(this.f68169b);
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
            public final /* synthetic */ View f68170a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f68171b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f68172c;

            public a(View view, double d12, rh.h.a aVar) {
                this.f68170a = view;
                this.f68171b = d12;
                this.f68172c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f68161a;
                ((sh.c) this.f68172c).getClass();
                this.f68170a.setScrollX((int) this.f68171b);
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
            public final /* synthetic */ View f68173a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f68174b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f68175c;

            public a(View view, double d12, rh.h.a aVar) {
                this.f68173a = view;
                this.f68174b = d12;
                this.f68175c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f68161a;
                ((sh.c) this.f68175c).getClass();
                this.f68173a.setScrollY((int) this.f68174b);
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
        public String f68176a;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68177a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68178b;

            public a(View view, int i12) {
                this.f68177a = view;
                this.f68178b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68177a;
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), this.f68178b);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68179a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68180b;

            public b(View view, int i12) {
                this.f68179a = view;
                this.f68180b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68179a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = this.f68180b;
                view.setLayoutParams(layoutParams);
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68181a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68182b;

            public c(View view, int i12) {
                this.f68181a = view;
                this.f68182b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68181a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = this.f68182b;
                view.setLayoutParams(layoutParams);
            }
        }

        public class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68183a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68184b;

            public d(View view, int i12) {
                this.f68183a = view;
                this.f68184b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68183a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = this.f68184b;
                    view.setLayoutParams(layoutParams);
                }
            }
        }

        /* JADX INFO: renamed from: sh.f$e$e, reason: collision with other inner class name */
        public class RunnableC0922e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68185a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68186b;

            public RunnableC0922e(View view, int i12) {
                this.f68185a = view;
                this.f68186b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68185a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = this.f68186b;
                    view.setLayoutParams(layoutParams);
                }
            }
        }

        /* JADX INFO: renamed from: sh.f$e$f, reason: collision with other inner class name */
        public class RunnableC0923f implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68187a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68188b;

            public RunnableC0923f(View view, int i12) {
                this.f68187a = view;
                this.f68188b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68187a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f68188b;
                    view.setLayoutParams(layoutParams);
                }
            }
        }

        public class g implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68189a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68190b;

            public g(View view, int i12) {
                this.f68189a = view;
                this.f68190b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68189a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f68190b;
                    view.setLayoutParams(layoutParams);
                }
            }
        }

        public class h implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68191a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68192b;

            public h(View view, int i12) {
                this.f68191a = view;
                this.f68192b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68191a;
                view.setPadding(this.f68192b, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        public class i implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68193a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68194b;

            public i(View view, int i12) {
                this.f68193a = view;
                this.f68194b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68193a;
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), this.f68194b, view.getPaddingBottom());
            }
        }

        public class j implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68195a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f68196b;

            public j(View view, int i12) {
                this.f68195a = view;
                this.f68196b = i12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.f68195a;
                view.setPadding(view.getPaddingLeft(), this.f68196b, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
            if (!(obj instanceof Double) || TextUtils.isEmpty(this.f68176a)) {
                return;
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            ((sh.c) aVar).getClass();
            int i12 = (int) dDoubleValue;
            String str2 = this.f68176a;
            str2.getClass();
            switch (str2) {
                case "padding-top":
                    f.a(new j(view, i12));
                    break;
                case "height":
                    f.a(new c(view, i12));
                    break;
                case "margin-right":
                    f.a(new RunnableC0922e(view, i12));
                    break;
                case "padding-right":
                    f.a(new i(view, i12));
                    break;
                case "width":
                    f.a(new b(view, i12));
                    break;
                case "padding-bottom":
                    f.a(new a(view, i12));
                    break;
                case "padding-left":
                    f.a(new h(view, i12));
                    break;
                case "margin-left":
                    f.a(new d(view, i12));
                    break;
                case "margin-top":
                    f.a(new RunnableC0923f(view, i12));
                    break;
                case "margin-bottom":
                    f.a(new g(view, i12));
                    break;
            }
            this.f68176a = null;
        }
    }

    public static final class g implements sh.b {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f68197a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ float f68198b;

            public a(View view, float f12) {
                this.f68197a = view;
                this.f68198b = f12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f68197a.setAlpha(this.f68198b);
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
            public final /* synthetic */ Map f68199a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f68200b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f68201c;

            public a(View view, Object obj, Map map) {
                this.f68199a = map;
                this.f68200b = view;
                this.f68201c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map map = this.f68199a;
                int iB = f.b(map);
                View view = this.f68200b;
                int iE = v.e(iB, view.getContext());
                Pair pairF = v.f(view, v.d("transformOrigin", map));
                if (iE != 0) {
                    view.setCameraDistance(iE);
                }
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setRotation((float) ((Double) this.f68201c).doubleValue());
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
            public final /* synthetic */ Map f68202a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f68203b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f68204c;

            public a(View view, Object obj, Map map) {
                this.f68202a = map;
                this.f68203b = view;
                this.f68204c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map map = this.f68202a;
                int iB = f.b(map);
                View view = this.f68203b;
                int iE = v.e(iB, view.getContext());
                Pair pairF = v.f(view, v.d("transformOrigin", map));
                if (iE != 0) {
                    view.setCameraDistance(iE);
                }
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setRotationX((float) ((Double) this.f68204c).doubleValue());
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
            public final /* synthetic */ Map f68205a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f68206b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f68207c;

            public a(View view, Object obj, Map map) {
                this.f68205a = map;
                this.f68206b = view;
                this.f68207c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Map map = this.f68205a;
                int iB = f.b(map);
                View view = this.f68206b;
                int iE = v.e(iB, view.getContext());
                Pair pairF = v.f(view, v.d("transformOrigin", map));
                if (iE != 0) {
                    view.setCameraDistance(iE);
                }
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setRotationY((float) ((Double) this.f68207c).doubleValue());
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
            public final /* synthetic */ Map f68208a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f68209b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f68210c;

            public a(View view, Object obj, Map map) {
                this.f68208a = map;
                this.f68209b = view;
                this.f68210c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String strD = v.d("transformOrigin", this.f68208a);
                View view = this.f68209b;
                Pair pairF = v.f(view, strD);
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                Object obj = this.f68210c;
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
            public final /* synthetic */ Map f68211a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f68212b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f68213c;

            public a(View view, Object obj, Map map) {
                this.f68211a = map;
                this.f68212b = view;
                this.f68213c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String strD = v.d("transformOrigin", this.f68211a);
                View view = this.f68212b;
                Pair pairF = v.f(view, strD);
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setScaleX((float) ((Double) this.f68213c).doubleValue());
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
            public final /* synthetic */ Map f68214a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f68215b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f68216c;

            public a(View view, Object obj, Map map) {
                this.f68214a = map;
                this.f68215b = view;
                this.f68216c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String strD = v.d("transformOrigin", this.f68214a);
                View view = this.f68215b;
                Pair pairF = v.f(view, strD);
                if (pairF != null) {
                    view.setPivotX(((Float) pairF.first).floatValue());
                    view.setPivotY(((Float) pairF.second).floatValue());
                }
                view.setScaleY((float) ((Double) this.f68216c).doubleValue());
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
            public final /* synthetic */ View f68217a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f68218b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f68219c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ double f68220d;

            public a(View view, double d12, rh.h.a aVar, double d13) {
                this.f68217a = view;
                this.f68218b = d12;
                this.f68219c = aVar;
                this.f68220d = d13;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f68161a;
                rh.h.a aVar = this.f68219c;
                ((sh.c) aVar).getClass();
                float f12 = (float) this.f68218b;
                View view = this.f68217a;
                view.setTranslationX(f12);
                ((sh.c) aVar).getClass();
                view.setTranslationY((float) this.f68220d);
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
            public final /* synthetic */ View f68221a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f68222b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f68223c;

            public a(View view, double d12, rh.h.a aVar) {
                this.f68221a = view;
                this.f68222b = d12;
                this.f68223c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f68161a;
                ((sh.c) this.f68223c).getClass();
                this.f68221a.setTranslationX((float) this.f68222b);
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
            public final /* synthetic */ View f68224a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ double f68225b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ rh.h.a f68226c;

            public a(View view, double d12, rh.h.a aVar) {
                this.f68224a = view;
                this.f68225b = d12;
                this.f68226c = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = f.f68161a;
                ((sh.c) this.f68226c).getClass();
                this.f68224a.setTranslationY((float) this.f68225b);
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
        f68161a = map;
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
        map.put("color", new b());
        map.put("scroll.contentOffsetX", new c());
        map.put("scroll.contentOffsetY", new d());
    }

    public static void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f68165e.post(new rh.i(runnable));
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
    public static final class C0924f implements sh.b {
        @Override // sh.b
        public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull rh.h.a aVar, @NonNull Map<String, Object> map) {
        }
    }
}
