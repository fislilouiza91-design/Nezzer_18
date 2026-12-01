package aa0;

import android.app.Activity;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nScreenshotFloatingPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenshotFloatingPanel.kt\ncom/aliexpress/app/optimize/startup/polymer/ScreenshotFloatingPanel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n470#2:303\n470#2:305\n1#3:304\n*S KotlinDebug\n*F\n+ 1 ScreenshotFloatingPanel.kt\ncom/aliexpress/app/optimize/startup/polymer/ScreenshotFloatingPanel\n*L\n140#1:303\n278#1:305\n*E\n"})
public final class h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h0 a = new h0();

    @NotNull
    public static final Handler b = new Handler(Looper.getMainLooper());

    public static void a(Activity activity, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821612855")) {
            iSurgeon.surgeon$dispatch("821612855", new Object[]{activity, str, view});
        } else {
            a.n(activity, str);
        }
    }

    public static void b(Activity activity, View view) {
        Object obj;
        String str;
        UTTracker defaultTracker;
        Map pageAllProperties;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939778057")) {
            iSurgeon.surgeon$dispatch("939778057", new Object[]{activity, view});
            return;
        }
        Nav navD = Nav.d(activity);
        h0 h0Var = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "222416736")) {
            str = (String) iSurgeon2.surgeon$dispatch("222416736", new Object[]{h0Var, activity});
        } else {
            try {
                UTAnalytics uTAnalytics = UTAnalytics.getInstance();
                obj = Result.constructor-impl((uTAnalytics == null || (defaultTracker = uTAnalytics.getDefaultTracker()) == null || (pageAllProperties = defaultTracker.getPageAllProperties(activity)) == null) ? null : (String) pageAllProperties.get("spm-cnt"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            String str2 = (String) (Result.isFailure-impl(obj) ? null : obj);
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            str = "https://m.aliexpress.com/feedback/native.html?autoSubmit=yes&from=screenshot&page=" + URLEncoder.encode(str2, "UTF-8");
        }
        navD.z(str);
        h0Var.l(activity);
        ke.i.D("AEScreenshotFloatingPanel", "ae_screenshot_floating_panel_feedback");
    }

    public static void c(Activity activity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431521839")) {
            iSurgeon.surgeon$dispatch("431521839", new Object[]{activity, view});
        } else {
            a.l(activity);
            ke.i.D("AEScreenshotFloatingPanel", "ae_screenshot_floating_panel_close");
        }
    }

    public static void d(ContentResolver contentResolver, Uri uri, String str, int i, int i2, WeakReference weakReference) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-585440289")) {
            iSurgeon.surgeon$dispatch("-585440289", new Object[]{contentResolver, uri, str, Integer.valueOf(i), Integer.valueOf(i2), weakReference});
            return;
        }
        h0 h0Var = a;
        try {
            kotlin.jvm.internal.i.c(contentResolver);
            obj = Result.constructor-impl(h0Var.k(contentResolver, uri, str, i, i2));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.toString();
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        b.post(new g0(weakReference, (Bitmap) obj, 0));
    }

    public static void e(Activity activity, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506826309")) {
            iSurgeon.surgeon$dispatch("-1506826309", new Object[]{activity, str, view});
        } else {
            a.n(activity, str);
        }
    }

    public static void f(WeakReference weakReference, Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549231894")) {
            iSurgeon.surgeon$dispatch("549231894", new Object[]{weakReference, bitmap});
            return;
        }
        ImageView imageView = (ImageView) weakReference.get();
        if (imageView == null || !imageView.isAttachedToWindow() || bitmap == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public static void g(WeakReference weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1697396126")) {
            iSurgeon.surgeon$dispatch("-1697396126", new Object[]{weakReference});
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        a.l(activity);
    }

    public final LinearLayout.LayoutParams h(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1016265261")) {
            return (LinearLayout.LayoutParams) iSurgeon.surgeon$dispatch("1016265261", new Object[]{this, activity});
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, m(24, activity));
        layoutParams.topMargin = a.m(6, activity);
        return layoutParams;
    }

    public final TextView i(Activity activity, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593721163")) {
            return (TextView) iSurgeon.surgeon$dispatch("-1593721163", new Object[]{this, activity, str, Boolean.valueOf(z)});
        }
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setContentDescription(str);
        textView.setEnabled(z);
        textView.setTextColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#CC191919"));
        gradientDrawable.setCornerRadius(a.m(4, activity));
        textView.setBackground(gradientDrawable);
        return textView;
    }

    public final Bitmap j(ContentResolver contentResolver, Uri uri, String str, BitmapFactory.Options options) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038981561")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("2038981561", new Object[]{this, contentResolver, uri, str, options});
        }
        if (str != null && str.length() != 0) {
            return BitmapFactory.decodeFile(str, options);
        }
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            inputStreamOpenInputStream.close();
            return bitmapDecodeStream;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(inputStreamOpenInputStream, th);
                throw th2;
            }
        }
    }

    public final Bitmap k(ContentResolver contentResolver, Uri uri, String str, int i, int i2) throws IOException {
        int iIntValue = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454274484")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("454274484", new Object[]{this, contentResolver, uri, str, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        j(contentResolver, uri, str, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-102454731")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-102454731", new Object[]{a, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        } else if (i3 > i || i4 > i2) {
            int i5 = i3 / 2;
            int i6 = i4 / 2;
            while (i5 / iIntValue >= i && i6 / iIntValue >= i2) {
                iIntValue *= 2;
            }
        }
        options2.inSampleSize = iIntValue;
        return j(contentResolver, uri, str, options2);
    }

    @MainThread
    public final void l(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813227552")) {
            iSurgeon.surgeon$dispatch("-1813227552", new Object[]{this, activity});
            return;
        }
        b.removeCallbacksAndMessages(null);
        View viewFindViewById = activity.getWindow().findViewById(2131365790);
        if (viewFindViewById != null) {
            ViewParent parent = viewFindViewById.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(viewFindViewById);
            }
        }
    }

    public final int m(int i, Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1145170946") ? ((Integer) iSurgeon.surgeon$dispatch("-1145170946", new Object[]{this, activity, Integer.valueOf(i)})).intValue() : (int) (i * activity.getResources().getDisplayMetrics().density);
    }

    public final void n(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814193510")) {
            iSurgeon.surgeon$dispatch("-1814193510", new Object[]{this, activity, str});
        } else {
            if (str == null) {
                return;
            }
            Nav.d(activity).C(androidx.recyclerview.widget.c.a("localpath", str)).z("https://m.aliexpress.com/app/imagesearch/uploading.html?osf=ae_detect_user_screenshot_imagesearch");
            l(activity);
            ke.i.D("AEScreenshotFloatingPanel", "ae_screenshot_floating_panel_image_search");
            ke.i.F("AEScreenshotFloatingPanel", "Event_detect_screenshot_imagesearch_Click", kotlin.collections.i0.k(new Pair[]{new Pair("spm-cnt", "a1z65.imagesearchproductlist.0.0")}));
        }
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
    @MainThread
    public final void o(@NotNull Activity activity, @NotNull final Uri uri, @Nullable final String str) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1632602998")) {
            iSurgeon.surgeon$dispatch("-1632602998", new Object[]{this, activity, uri, str});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "screenshotUri");
        if (str != null) {
            str.length();
        }
        l(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setId(2131365790);
        frameLayout.setClickable(false);
        frameLayout.setFocusable(false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "793314897");
        h0 h0Var = a;
        if (zSupport) {
            view = (View) iSurgeon2.surgeon$dispatch("793314897", new Object[]{this, activity, uri, str});
        } else {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            TextView textView = new TextView(activity);
            textView.setText("×");
            textView.setTextSize(14.0f);
            textView.setTypeface(Typeface.create("sans-serif-thin", 0));
            textView.setGravity(17);
            textView.setIncludeFontPadding(false);
            textView.setTextColor(-1);
            textView.setContentDescription("Close screenshot panel");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#BB191919"));
            gradientDrawable.setCornerRadii(new float[]{CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, h0Var.m(9, activity), h0Var.m(9, activity), CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, h0Var.m(9, activity), h0Var.m(9, activity)});
            textView.setBackground(gradientDrawable);
            textView.setElevation(h0Var.m(7, activity));
            textView.setOnClickListener(new b0(activity, 0));
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            int iM = h0Var.m(4, activity);
            linearLayout.setPadding(iM, iM, iM, (iM * 3) / 2);
            linearLayout.setElevation(h0Var.m(6, activity));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(Color.parseColor("#88191919"));
            gradientDrawable2.setCornerRadius(h0Var.m(6, activity));
            linearLayout.setBackground(gradientDrawable2);
            frameLayout2.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2));
            frameLayout2.addView(textView, new FrameLayout.LayoutParams(m(18, activity), m(18, activity), 8388613));
            ImageView imageView = new ImageView(activity);
            imageView.setContentDescription("Screenshot preview");
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setClipToOutline(true);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setColor(-12303292);
            gradientDrawable3.setCornerRadius(h0Var.m(4, activity));
            imageView.setBackground(gradientDrawable3);
            imageView.setOnClickListener(new c0(activity, str, 0));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1215167682")) {
                iSurgeon3.surgeon$dispatch("-1215167682", new Object[]{this, activity, imageView, uri, str});
            } else {
                final int iM2 = m(105, activity);
                final int iM3 = m(156, activity);
                final ContentResolver contentResolver = activity.getApplication().getContentResolver();
                final WeakReference weakReference = new WeakReference(imageView);
                ((com.alibaba.arch.e) hh0.a.d.a()).b.execute(new Runnable() { // from class: aa0.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WeakReference weakReference2 = weakReference;
                        h0.d(contentResolver, uri, str, iM2, iM3, weakReference2);
                    }
                });
            }
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(m(105, activity), m(156, activity)));
            String string = activity.getString(2131890627);
            kotlin.jvm.internal.i.e(string, "getString(...)");
            View viewI = i(activity, string, str != null);
            viewI.setOnClickListener(new d0(activity, str, 0));
            linearLayout.addView(viewI, h(activity));
            String string2 = activity.getString(2131887087);
            kotlin.jvm.internal.i.e(string2, "getString(...)");
            View viewI2 = i(activity, string2, true);
            viewI2.setOnClickListener(new e0(activity, 0));
            linearLayout.addView(viewI2, h(activity));
            view = frameLayout2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388629);
        layoutParams.setMarginEnd(h0Var.m(8, activity));
        kotlin.l lVar = kotlin.l.a;
        frameLayout.addView(view, layoutParams);
        activity.getWindow().addContentView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.bringToFront();
        frameLayout.getParent();
        ke.i.g("ae_screenshot_floating_panel_exposure", new LinkedHashMap());
        if (str != null) {
            ke.i.g("Event_detect_screenshot_imagesearch_Exposure", kotlin.collections.i0.k(new Pair[]{new Pair("spm-cnt", "a1z65.imagesearchproductlist.0.0")}));
        }
        final WeakReference weakReference2 = new WeakReference(activity);
        b.postDelayed(new Runnable() { // from class: aa0.a0
            @Override // java.lang.Runnable
            public final void run() {
                h0.g(weakReference2);
            }
        }, OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
    }
}
