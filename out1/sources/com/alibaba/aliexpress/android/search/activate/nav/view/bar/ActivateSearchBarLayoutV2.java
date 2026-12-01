package com.alibaba.aliexpress.android.search.activate.nav.view.bar;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.CollapsibleActionView;
import bc0.j;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ImageBean;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.braintreepayments.api.c3;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002:\u0004WXYZB\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b$\u0010\rJ\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b(\u0010\rJ\u0015\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\t¢\u0006\u0004\b*\u0010\rJ\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\t¢\u0006\u0004\b.\u0010\rJ\u0015\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0015¢\u0006\u0004\b0\u0010\u0018J\r\u00101\u001a\u00020\u000b¢\u0006\u0004\b1\u0010&J\u000f\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010&J\u000f\u00103\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010&J\u0019\u00104\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b4\u0010\u0018J\u0017\u00106\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\tH\u0002¢\u0006\u0004\b6\u0010\rR$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010N\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U¨\u0006["}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2;", "Landroid/widget/FrameLayout;", "Landroidx/appcompat/view/CollapsibleActionView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "enabled", "Lkotlin/l;", "setImageSearchEntryEnabled", "(Z)V", CodeInputView.EMPTY_TEXT, "getSearchBarHeight", "()I", CodeInputView.EMPTY_TEXT, "isLightMode", "changeMode", "(Ljava/lang/String;)V", CodeInputView.EMPTY_TEXT, "hint", "setQueryHint", "(Ljava/lang/CharSequence;)V", "Lcom/alibaba/aliexpress/android/search/core/searchbox/bean/ImageBean;", "bean", "setImageBean", "(Lcom/alibaba/aliexpress/android/search/core/searchbox/bean/ImageBean;)V", "Landroid/widget/EditText;", "getQueryText", "()Landroid/widget/EditText;", "Landroid/view/View;", "getSearchView", "()Landroid/view/View;", "iconified", "setIconifiedByDefault", "updateQueryHint", "()V", "show", "showShaddingDrawable", "collapsed", "updateViewsVisibility", "isIconified", "()Z", "visible", "setImeVisibility", "query", "setQuery", "updateCloseButton", "onActionViewExpanded", "onActionViewCollapsed", "setHint", "iconify", "setIconified", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$a;", "s", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$a;", "getImageSearchClickListener", "()Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$a;", "setImageSearchClickListener", "(Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$a;)V", "imageSearchClickListener", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$c;", "t", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$c;", "getOnTextChangeListener", "()Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$c;", "setOnTextChangeListener", "(Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$c;)V", "onTextChangeListener", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$b;", "u", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$b;", "getSubmitQueryListener", "()Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$b;", "setSubmitQueryListener", "(Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$b;)V", "submitQueryListener", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$d;", "v", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$d;", "getGoBackListener", "()Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$d;", "setGoBackListener", "(Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$d;)V", "goBackListener", "a", "b", "c", "d", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivateSearchBarLayoutV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivateSearchBarLayoutV2.kt\ncom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,553:1\n23#2,5:554\n*S KotlinDebug\n*F\n+ 1 ActivateSearchBarLayoutV2.kt\ncom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2\n*L\n438#1:554,5\n*E\n"})
public final class ActivateSearchBarLayoutV2 extends FrameLayout implements CollapsibleActionView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f6764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f6765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageButton f6766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f6767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EditText f6768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f6769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f6770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f6771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f6772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f6773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6776m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6777n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public CharSequence f6778o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public ImageBean f6779p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6780q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6781r;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public a imageSearchClickListener;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public c onTextChangeListener;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public b submitQueryListener;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public d goBackListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.w.library.page.open.fragment.c f6786w;

    public interface a {
        void a(@Nullable View view);
    }

    public interface b {
        void a();
    }

    public interface c {
        void a(@Nullable CharSequence charSequence);
    }

    public interface d {
        void a();
    }

    public static final class e implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@NotNull Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1796792127")) {
                iSurgeon.surgeon$dispatch("1796792127", new Object[]{this, editable});
            } else {
                i.f(editable, "s");
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1796109212")) {
                iSurgeon.surgeon$dispatch("-1796109212", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            } else {
                i.f(charSequence, "s");
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "901321476")) {
                iSurgeon.surgeon$dispatch("901321476", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
                return;
            }
            i.f(charSequence, "s");
            c onTextChangeListener = ActivateSearchBarLayoutV2.this.getOnTextChangeListener();
            if (onTextChangeListener != null) {
                onTextChangeListener.a(charSequence);
            }
        }
    }

    public static final class f extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        public static void b(ActivateSearchBarLayoutV2 activateSearchBarLayoutV2, Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-457090061")) {
                iSurgeon.surgeon$dispatch("-457090061", new Object[]{activateSearchBarLayoutV2, bitmap});
                return;
            }
            if (activateSearchBarLayoutV2.f6780q) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
                try {
                    ImageBean imageBean = activateSearchBarLayoutV2.f6779p;
                    i.c(imageBean);
                    String str = imageBean.width;
                    i.e(str, "mImageBean!!.width");
                    int i10 = Integer.parseInt(str);
                    ImageBean imageBean2 = activateSearchBarLayoutV2.f6779p;
                    i.c(imageBean2);
                    String str2 = imageBean2.height;
                    i.e(str2, "mImageBean!!.height");
                    int i11 = Integer.parseInt(str2);
                    int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 16.0f);
                    bitmapDrawable.setBounds(0, 0, (i10 * iA) / i11, iA);
                    EditText editText = activateSearchBarLayoutV2.f6768e;
                    if (editText != null) {
                        editText.setCompoundDrawablesRelative(null, null, bitmapDrawable, null);
                    } else {
                        i.o("mQueryTextView");
                        throw null;
                    }
                } catch (Exception e10) {
                    l.d("AESearchViewV2", e10, new Object[0]);
                }
            }
        }

        @Override // qe.e
        public final void c(Object obj) {
            final int i10 = 0;
            final Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-638792116")) {
                iSurgeon.surgeon$dispatch("-638792116", new Object[]{this, bitmap});
                return;
            }
            final ActivateSearchBarLayoutV2 activateSearchBarLayoutV2 = ActivateSearchBarLayoutV2.this;
            Handler handler = activateSearchBarLayoutV2.getHandler();
            if (handler != null) {
                handler.post(new Runnable() { // from class: e8.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        Parcelable parcelable = bitmap;
                        Object obj2 = activateSearchBarLayoutV2;
                        switch (i10) {
                            case 0:
                                ActivateSearchBarLayoutV2.f.b((ActivateSearchBarLayoutV2) obj2, (Bitmap) parcelable);
                                break;
                            default:
                                int i11 = JobInfoSchedulerService.a;
                                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) parcelable, false);
                                break;
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ActivateSearchBarLayoutV2(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static boolean a(ActivateSearchBarLayoutV2 activateSearchBarLayoutV2, TextView textView, int i10, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239454223")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1239454223", new Object[]{activateSearchBarLayoutV2, textView, Integer.valueOf(i10), keyEvent})).booleanValue();
        }
        b bVar = activateSearchBarLayoutV2.submitQueryListener;
        if (bVar != null) {
            bVar.a();
        }
        return true;
    }

    public static void b(ActivateSearchBarLayoutV2 activateSearchBarLayoutV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540096348")) {
            iSurgeon.surgeon$dispatch("540096348", new Object[]{activateSearchBarLayoutV2});
            return;
        }
        try {
            Context context = activateSearchBarLayoutV2.getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                EditText editText = activateSearchBarLayoutV2.f6768e;
                if (editText != null) {
                    inputMethodManager.showSoftInput(editText, 0);
                } else {
                    i.o("mQueryTextView");
                    throw null;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void c(ActivateSearchBarLayoutV2 activateSearchBarLayoutV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1256626777")) {
            iSurgeon.surgeon$dispatch("1256626777", new Object[]{activateSearchBarLayoutV2});
            return;
        }
        Object systemService = activateSearchBarLayoutV2.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            EditText editText = activateSearchBarLayoutV2.f6768e;
            if (editText == null) {
                i.o("mQueryTextView");
                throw null;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1990859554")) {
                iSurgeon2.surgeon$dispatch("1990859554", new Object[]{activateSearchBarLayoutV2, editText, inputMethodManager});
                return;
            }
            try {
                Method method = inputMethodManager.getClass().getMethod("showSoftInputUnchecked", Integer.TYPE, ResultReceiver.class);
                method.setAccessible(true);
                method.invoke(inputMethodManager, 0, null);
            } catch (Exception unused) {
                inputMethodManager.showSoftInput(editText, 0);
            }
        }
    }

    public static boolean d(View view, int i10, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1040958190")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1040958190", new Object[]{view, Integer.valueOf(i10), keyEvent})).booleanValue();
        }
        return false;
    }

    public static void e(ActivateSearchBarLayoutV2 activateSearchBarLayoutV2, View view) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412201255")) {
            iSurgeon.surgeon$dispatch("-1412201255", new Object[]{activateSearchBarLayoutV2, view});
            return;
        }
        View view2 = activateSearchBarLayoutV2.f6765b;
        if (view2 == null) {
            i.o("mCloseButton");
            throw null;
        }
        if (view == view2) {
            activateSearchBarLayoutV2.g();
            return;
        }
        EditText editText = activateSearchBarLayoutV2.f6768e;
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        if (view == editText) {
            editText.setFocusable(true);
            EditText editText2 = activateSearchBarLayoutV2.f6768e;
            if (editText2 == null) {
                i.o("mQueryTextView");
                throw null;
            }
            editText2.setFocusableInTouchMode(true);
            EditText editText3 = activateSearchBarLayoutV2.f6768e;
            if (editText3 == null) {
                i.o("mQueryTextView");
                throw null;
            }
            editText3.requestFocus();
            activateSearchBarLayoutV2.setImeVisibility(true);
            return;
        }
        View view3 = activateSearchBarLayoutV2.f6767d;
        if (view3 == null) {
            i.o("mSearchPlate");
            throw null;
        }
        if (view == view3) {
            editText.setFocusable(true);
            EditText editText4 = activateSearchBarLayoutV2.f6768e;
            if (editText4 == null) {
                i.o("mQueryTextView");
                throw null;
            }
            editText4.setFocusableInTouchMode(true);
            EditText editText5 = activateSearchBarLayoutV2.f6768e;
            if (editText5 == null) {
                i.o("mQueryTextView");
                throw null;
            }
            editText5.requestFocus();
            activateSearchBarLayoutV2.setImeVisibility(true);
            return;
        }
        View view4 = activateSearchBarLayoutV2.f6769f;
        if (view4 == null) {
            i.o("imageSearch");
            throw null;
        }
        if (view == view4) {
            a aVar2 = activateSearchBarLayoutV2.imageSearchClickListener;
            if (aVar2 != null) {
                aVar2.a(view);
                return;
            }
            return;
        }
        View view5 = activateSearchBarLayoutV2.f6771h;
        if (view5 == null) {
            i.o("mSubmitBtn");
            throw null;
        }
        if (i.a(view, view5)) {
            b bVar = activateSearchBarLayoutV2.submitQueryListener;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        View view6 = activateSearchBarLayoutV2.f6772i;
        if (view6 == null) {
            i.o("mSearchPhoto");
            throw null;
        }
        if (!i.a(view, view6) || (aVar = activateSearchBarLayoutV2.imageSearchClickListener) == null) {
            return;
        }
        aVar.a(view);
    }

    public static void f(ActivateSearchBarLayoutV2 activateSearchBarLayoutV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741402262")) {
            iSurgeon.surgeon$dispatch("-1741402262", new Object[]{activateSearchBarLayoutV2, view});
            return;
        }
        EditText editText = activateSearchBarLayoutV2.f6768e;
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        Editable text = editText.getText();
        i.e(text, "mQueryTextView.text");
        if (!TextUtils.isEmpty(text)) {
            activateSearchBarLayoutV2.g();
            return;
        }
        d dVar = activateSearchBarLayoutV2.goBackListener;
        if (dVar != null) {
            dVar.a();
        }
    }

    private final void setHint(CharSequence hint) {
        EditText editText = this.f6768e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1260856151")) {
            iSurgeon.surgeon$dispatch("1260856151", new Object[]{this, hint});
            return;
        }
        if (hint != null) {
            try {
                if (editText == null) {
                    i.o("mQueryTextView");
                    throw null;
                }
                editText.setHint(hint);
                if (editText == null) {
                    i.o("mQueryTextView");
                    throw null;
                }
                editText.setContentDescription(hint);
                if (editText != null) {
                    showShaddingDrawable(c3.d(editText.getText().toString()));
                } else {
                    i.o("mQueryTextView");
                    throw null;
                }
            } catch (Exception e10) {
                l.d("SearchViewV2", e10, new Object[0]);
            }
        }
    }

    private final void setIconified(boolean iconify) {
        EditText editText = this.f6768e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616417002")) {
            iSurgeon.surgeon$dispatch("-616417002", new Object[]{this, Boolean.valueOf(iconify)});
            return;
        }
        if (iconify) {
            g();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-366119524")) {
            iSurgeon2.surgeon$dispatch("-366119524", new Object[]{this});
            return;
        }
        updateViewsVisibility(false);
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        editText.requestFocus();
        if (Build.VERSION.SDK_INT >= 36) {
            if (editText == null) {
                i.o("mQueryTextView");
                throw null;
            }
            editText.postDelayed(new com.aliexpress.android.order.ui.l(this, 2), 100L);
        }
        setImeVisibility(true);
    }

    public final void changeMode(@Nullable String isLightMode) {
        View view = this.f6767d;
        ImageButton imageButton = this.f6766c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888427547")) {
            iSurgeon.surgeon$dispatch("-1888427547", new Object[]{this, isLightMode});
            return;
        }
        if (t.m(isLightMode, "false", false)) {
            if (imageButton == null) {
                i.o("mtvGoBack");
                throw null;
            }
            androidx.core.widget.i.a(imageButton, ColorStateList.valueOf(Color.parseColor("#FFFFFF")));
            if (view == null) {
                i.o("mSearchPlate");
                throw null;
            }
            Resources resources = getContext().getResources();
            ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
            view.setBackground(androidx.core.content.res.a.C0015a.a(resources, 2131231355, null));
            return;
        }
        if (dh0.f.d()) {
            if (imageButton == null) {
                i.o("mtvGoBack");
                throw null;
            }
            androidx.core.widget.i.a(imageButton, ColorStateList.valueOf(Color.parseColor("#FFFFFF")));
            if (imageButton == null) {
                i.o("mtvGoBack");
                throw null;
            }
            dh0.f.j(imageButton);
        } else {
            if (imageButton == null) {
                i.o("mtvGoBack");
                throw null;
            }
            androidx.core.widget.i.a(imageButton, ColorStateList.valueOf(Color.parseColor("#191919")));
        }
        if (view == null) {
            i.o("mSearchPlate");
            throw null;
        }
        Resources resources2 = getContext().getResources();
        ThreadLocal<TypedValue> threadLocal2 = androidx.core.content.res.a.f1827a;
        view.setBackground(androidx.core.content.res.a.C0015a.a(resources2, 2131231358, null));
    }

    public final void g() {
        EditText editText = this.f6768e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739543712")) {
            iSurgeon.surgeon$dispatch("-739543712", new Object[]{this});
            return;
        }
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        Editable text = editText.getText();
        i.e(text, "mQueryTextView.text");
        if (TextUtils.isEmpty(text)) {
            if (this.f6774k) {
                clearFocus();
                updateViewsVisibility(true);
                return;
            }
            return;
        }
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        editText.setText(CodeInputView.EMPTY_TEXT);
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        editText.requestFocus();
        setImeVisibility(true);
    }

    @Nullable
    public final d getGoBackListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1858141917") ? (d) iSurgeon.surgeon$dispatch("-1858141917", new Object[]{this}) : this.goBackListener;
    }

    @Nullable
    public final a getImageSearchClickListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2102603983") ? (a) iSurgeon.surgeon$dispatch("-2102603983", new Object[]{this}) : this.imageSearchClickListener;
    }

    @Nullable
    public final c getOnTextChangeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "879966448") ? (c) iSurgeon.surgeon$dispatch("879966448", new Object[]{this}) : this.onTextChangeListener;
    }

    @NotNull
    public final EditText getQueryText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127331422")) {
            return (EditText) iSurgeon.surgeon$dispatch("127331422", new Object[]{this});
        }
        EditText editText = this.f6768e;
        if (editText != null) {
            return editText;
        }
        i.o("mQueryTextView");
        throw null;
    }

    public final int getSearchBarHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620624763")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-620624763", new Object[]{this})).intValue();
        }
        LinearLayout linearLayout = this.f6764a;
        if (linearLayout != null) {
            return linearLayout.getLayoutParams().height;
        }
        i.o("mSearchBarContainer");
        throw null;
    }

    @NotNull
    public final View getSearchView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760582619")) {
            return (View) iSurgeon.surgeon$dispatch("760582619", new Object[]{this});
        }
        View view = this.f6767d;
        if (view != null) {
            return view;
        }
        i.o("mSearchPlate");
        throw null;
    }

    @Nullable
    public final b getSubmitQueryListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "438343515") ? (b) iSurgeon.surgeon$dispatch("438343515", new Object[]{this}) : this.submitQueryListener;
    }

    public final void h() {
        View view = this.f6772i;
        View view2 = this.f6773j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929465936")) {
            iSurgeon.surgeon$dispatch("1929465936", new Object[]{this});
            return;
        }
        if (view == null || view2 == null) {
            return;
        }
        if (this.f6777n) {
            view.setVisibility(8);
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            } else {
                i.o("mSearchDivider");
                throw null;
            }
        }
        EditText editText = this.f6768e;
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        if (!TextUtils.isEmpty(editText.getText()) || (this.f6774k && !this.f6775l)) {
            if (view == null) {
                i.o("mSearchPhoto");
                throw null;
            }
            view.setVisibility(8);
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            } else {
                i.o("mSearchDivider");
                throw null;
            }
        }
        if (view == null) {
            i.o("mSearchPhoto");
            throw null;
        }
        view.setVisibility(0);
        if (view2 != null) {
            view2.setVisibility(0);
        } else {
            i.o("mSearchDivider");
            throw null;
        }
    }

    public final boolean isIconified() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-746876872") ? ((Boolean) iSurgeon.surgeon$dispatch("-746876872", new Object[]{this})).booleanValue() : this.f6781r;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "458704575")) {
            iSurgeon.surgeon$dispatch("458704575", new Object[]{this});
            return;
        }
        clearFocus();
        updateViewsVisibility(true);
        EditText editText = this.f6768e;
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        editText.setImeOptions(this.f6776m);
        this.f6775l = false;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewExpanded() {
        EditText editText = this.f6768e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907358971")) {
            iSurgeon.surgeon$dispatch("907358971", new Object[]{this});
            return;
        }
        if (this.f6775l) {
            return;
        }
        this.f6775l = true;
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        int imeOptions = editText.getImeOptions();
        this.f6776m = imeOptions;
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        editText.setImeOptions(imeOptions | 33554432);
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        editText.setText(CodeInputView.EMPTY_TEXT);
        setIconified(false);
    }

    public final void setGoBackListener(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458807961")) {
            iSurgeon.surgeon$dispatch("-458807961", new Object[]{this, dVar});
        } else {
            this.goBackListener = dVar;
        }
    }

    public final void setIconifiedByDefault(boolean iconified) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890801262")) {
            iSurgeon.surgeon$dispatch("-1890801262", new Object[]{this, Boolean.valueOf(iconified)});
        } else {
            if (this.f6774k == iconified) {
                return;
            }
            this.f6774k = iconified;
            updateViewsVisibility(iconified);
            updateQueryHint();
        }
    }

    public final void setImageBean(@Nullable ImageBean bean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529470593")) {
            iSurgeon.surgeon$dispatch("-529470593", new Object[]{this, bean});
        } else {
            this.f6779p = bean;
        }
    }

    public final void setImageSearchClickListener(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23653385")) {
            iSurgeon.surgeon$dispatch("23653385", new Object[]{this, aVar});
        } else {
            this.imageSearchClickListener = aVar;
        }
    }

    public final void setImageSearchEntryEnabled(boolean enabled) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530006634")) {
            iSurgeon.surgeon$dispatch("-530006634", new Object[]{this, Boolean.valueOf(enabled)});
        } else {
            this.f6777n = !enabled;
            h();
        }
    }

    public final void setImeVisibility(boolean visible) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322397719")) {
            iSurgeon.surgeon$dispatch("1322397719", new Object[]{this, Boolean.valueOf(visible)});
            return;
        }
        com.aliexpress.w.library.page.open.fragment.c cVar = this.f6786w;
        if (visible) {
            if (!ib0.a.c().a("AESearchView.FirstIn", true)) {
                post(cVar);
                return;
            } else {
                ib0.a.c().u("AESearchView.FirstIn", false);
                clearFocus();
                return;
            }
        }
        removeCallbacks(cVar);
        Object systemService = getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    public final void setOnTextChangeListener(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975031866")) {
            iSurgeon.surgeon$dispatch("1975031866", new Object[]{this, cVar});
        } else {
            this.onTextChangeListener = cVar;
        }
    }

    public final void setQuery(@NotNull CharSequence query) {
        EditText editText = this.f6768e;
        int length = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855115980")) {
            iSurgeon.surgeon$dispatch("1855115980", new Object[]{this, query});
            return;
        }
        i.f(query, "query");
        try {
            if (editText == null) {
                i.o("mQueryTextView");
                throw null;
            }
            editText.setText(query);
            if (editText == null) {
                i.o("mQueryTextView");
                throw null;
            }
            if (!TextUtils.isEmpty(query)) {
                length = query.length();
            }
            editText.setSelection(length);
        } catch (Exception unused) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                query.toString();
            }
        }
    }

    public final void setQueryHint(@Nullable CharSequence hint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1530200507")) {
            iSurgeon.surgeon$dispatch("-1530200507", new Object[]{this, hint});
        } else {
            this.f6778o = hint;
            updateQueryHint();
        }
    }

    public final void setSubmitQueryListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "11942879")) {
            iSurgeon.surgeon$dispatch("11942879", new Object[]{this, bVar});
        } else {
            this.submitQueryListener = bVar;
        }
    }

    public final void showShaddingDrawable(boolean show) {
        ImageBean imageBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-98216393")) {
            iSurgeon.surgeon$dispatch("-98216393", new Object[]{this, Boolean.valueOf(show)});
            return;
        }
        this.f6780q = show;
        if (!show || (imageBean = this.f6779p) == null || TextUtils.isEmpty(imageBean.url)) {
            EditText editText = this.f6768e;
            if (editText != null) {
                editText.setCompoundDrawables(null, null, null, null);
                return;
            } else {
                i.o("mQueryTextView");
                throw null;
            }
        }
        g gVarN = g.n();
        f fVar = new f();
        RequestParams requestParamsP = RequestParams.p();
        ImageBean imageBean2 = this.f6779p;
        i.c(imageBean2);
        gVarN.q(fVar, requestParamsP.O0(imageBean2.url).e(true));
    }

    public final void updateCloseButton() {
        View view = this.f6765b;
        View view2 = this.f6773j;
        View view3 = this.f6772i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1396705083")) {
            iSurgeon.surgeon$dispatch("1396705083", new Object[]{this});
            return;
        }
        EditText editText = this.f6768e;
        if (editText == null) {
            i.o("mQueryTextView");
            throw null;
        }
        if (!TextUtils.isEmpty(editText.getText()) || (this.f6774k && !this.f6775l)) {
            if (view3 == null) {
                i.o("mSearchPhoto");
                throw null;
            }
            view3.setVisibility(8);
            if (view2 == null) {
                i.o("mSearchDivider");
                throw null;
            }
            view2.setVisibility(8);
            if (view != null) {
                view.setVisibility(0);
                return;
            } else {
                i.o("mCloseButton");
                throw null;
            }
        }
        if (!this.f6777n) {
            if (view3 == null) {
                i.o("mSearchPhoto");
                throw null;
            }
            view3.setVisibility(0);
            if (view2 == null) {
                i.o("mSearchDivider");
                throw null;
            }
            view2.setVisibility(0);
        }
        if (view != null) {
            view.setVisibility(8);
        } else {
            i.o("mCloseButton");
            throw null;
        }
    }

    public final void updateQueryHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945765622")) {
            iSurgeon.surgeon$dispatch("945765622", new Object[]{this});
            return;
        }
        CharSequence charSequence = this.f6778o;
        if (charSequence != null) {
            setHint(charSequence);
        } else {
            setHint(CodeInputView.EMPTY_TEXT);
        }
    }

    public final void updateViewsVisibility(boolean collapsed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315912399")) {
            iSurgeon.surgeon$dispatch("315912399", new Object[]{this, Boolean.valueOf(collapsed)});
        } else {
            this.f6781r = collapsed;
            updateCloseButton();
        }
    }

    public /* synthetic */ ActivateSearchBarLayoutV2(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActivateSearchBarLayoutV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        TextView.OnEditorActionListener onEditorActionListener = new TextView.OnEditorActionListener() { // from class: e8.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return ActivateSearchBarLayoutV2.a(this.f13066a, textView, i10, keyEvent);
            }
        };
        e eVar = new e();
        e8.c cVar = new e8.c();
        View viewInflate = LayoutInflater.from(context).inflate(2131560959, (ViewGroup) this, true);
        dh0.f.j(viewInflate);
        i.e(viewInflate, "view");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754224825")) {
            iSurgeon.surgeon$dispatch("754224825", new Object[]{this, viewInflate});
        } else {
            View viewFindViewById = viewInflate.findViewById(2131361829);
            i.d(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.f6764a = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(2131361830);
            i.d(viewFindViewById2, "null cannot be cast to non-null type android.view.View");
            this.f6765b = viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(2131367867);
            i.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageButton");
            this.f6766c = (ImageButton) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(2131361833);
            i.d(viewFindViewById4, "null cannot be cast to non-null type android.view.View");
            this.f6767d = viewFindViewById4;
            View viewFindViewById5 = viewInflate.findViewById(2131361836);
            i.d(viewFindViewById5, "null cannot be cast to non-null type android.widget.EditText");
            this.f6768e = (EditText) viewFindViewById5;
            View viewFindViewById6 = viewInflate.findViewById(2131366241);
            i.d(viewFindViewById6, "null cannot be cast to non-null type android.view.View");
            this.f6769f = viewFindViewById6;
            View viewFindViewById7 = viewInflate.findViewById(2131368231);
            i.d(viewFindViewById7, "null cannot be cast to non-null type android.view.View");
            this.f6770g = viewFindViewById7;
            View viewFindViewById8 = viewInflate.findViewById(2131362543);
            i.d(viewFindViewById8, "null cannot be cast to non-null type android.view.View");
            this.f6771h = viewFindViewById8;
            View viewFindViewById9 = viewInflate.findViewById(2131366242);
            i.d(viewFindViewById9, "null cannot be cast to non-null type android.view.View");
            this.f6772i = viewFindViewById9;
            View viewFindViewById10 = viewInflate.findViewById(2131366243);
            i.d(viewFindViewById10, "null cannot be cast to non-null type android.view.View");
            this.f6773j = viewFindViewById10;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "408015147")) {
            iSurgeon2.surgeon$dispatch("408015147", new Object[]{this});
        } else if (za.a.f17434a.t(getContext())) {
            if (Build.VERSION.SDK_INT >= 22) {
                ImageButton imageButton = this.f6766c;
                if (imageButton == null) {
                    i.o("mtvGoBack");
                    throw null;
                }
                imageButton.setAccessibilityTraversalBefore(2131361836);
            }
            ub.a aVar = ub.a.f16474a;
            View view = this.f6772i;
            if (view != null) {
                aVar.b(view);
                View view2 = this.f6771h;
                if (view2 != null) {
                    aVar.b(view2);
                    ImageButton imageButton2 = this.f6766c;
                    if (imageButton2 != null) {
                        aVar.a(imageButton2);
                        View view3 = this.f6772i;
                        if (view3 != null) {
                            aVar.a(view3);
                            View view4 = this.f6771h;
                            if (view4 != null) {
                                aVar.a(view4);
                                View view5 = this.f6772i;
                                if (view5 != null) {
                                    Context context2 = getContext();
                                    view5.setContentDescription(context2 != null ? context2.getString(2131886427) : null);
                                    View view6 = this.f6771h;
                                    if (view6 != null) {
                                        Context context3 = getContext();
                                        view6.setContentDescription(context3 != null ? context3.getString(2131886429) : null);
                                        ImageButton imageButton3 = this.f6766c;
                                        if (imageButton3 != null) {
                                            Context context4 = getContext();
                                            imageButton3.setContentDescription(context4 != null ? context4.getString(2131886415) : null);
                                            View view7 = this.f6765b;
                                            if (view7 == null) {
                                                i.o("mCloseButton");
                                                throw null;
                                            }
                                            Context context5 = getContext();
                                            view7.setContentDescription(context5 != null ? context5.getString(2131890609) : null);
                                        } else {
                                            i.o("mtvGoBack");
                                            throw null;
                                        }
                                    } else {
                                        i.o("mSubmitBtn");
                                        throw null;
                                    }
                                } else {
                                    i.o("mSearchPhoto");
                                    throw null;
                                }
                            } else {
                                i.o("mSubmitBtn");
                                throw null;
                            }
                        } else {
                            i.o("mSearchPhoto");
                            throw null;
                        }
                    } else {
                        i.o("mtvGoBack");
                        throw null;
                    }
                } else {
                    i.o("mSubmitBtn");
                    throw null;
                }
            } else {
                i.o("mSearchPhoto");
                throw null;
            }
        }
        View.OnClickListener aVar2 = new com.aliexpress.android.tracking.ui.dialog.a(this, 3);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-870538836")) {
            iSurgeon3.surgeon$dispatch("-870538836", new Object[]{this});
        } else {
            EditText editText = this.f6768e;
            if (editText != null) {
                editText.setImeOptions(3);
                EditText editText2 = this.f6768e;
                if (editText2 != null) {
                    editText2.setOnEditorActionListener(onEditorActionListener);
                    EditText editText3 = this.f6768e;
                    if (editText3 != null) {
                        editText3.addTextChangedListener(eVar);
                        EditText editText4 = this.f6768e;
                        if (editText4 != null) {
                            editText4.setOnKeyListener(cVar);
                            if (h8.a.f13713a.a()) {
                                View view8 = this.f6767d;
                                if (view8 != null) {
                                    Resources resources = getContext().getResources();
                                    ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
                                    view8.setBackground(androidx.core.content.res.a.C0015a.a(resources, 2131231358, null));
                                    EditText editText5 = this.f6768e;
                                    if (editText5 == null) {
                                        i.o("mQueryTextView");
                                        throw null;
                                    }
                                    j jVar = j.a;
                                    Context context6 = getContext();
                                    i.e(context6, "context");
                                    editText5.setTypeface(jVar.b(context6, "medium"));
                                } else {
                                    i.o("mSearchPlate");
                                    throw null;
                                }
                            }
                            ImageButton imageButton4 = this.f6766c;
                            if (imageButton4 != null) {
                                imageButton4.setOnClickListener(new com.alibaba.aliexpress.android.search.core.loadmore.a(this, 8));
                                View view9 = this.f6765b;
                                if (view9 != null) {
                                    view9.setOnClickListener(aVar2);
                                    View view10 = this.f6767d;
                                    if (view10 != null) {
                                        view10.setOnClickListener(aVar2);
                                        View view11 = this.f6772i;
                                        if (view11 != null) {
                                            view11.setOnClickListener(aVar2);
                                            View view12 = this.f6771h;
                                            if (view12 != null) {
                                                view12.setOnClickListener(aVar2);
                                                EditText editText6 = this.f6768e;
                                                if (editText6 != null) {
                                                    editText6.setOnClickListener(aVar2);
                                                    updateViewsVisibility(this.f6774k);
                                                    updateQueryHint();
                                                    h();
                                                } else {
                                                    i.o("mQueryTextView");
                                                    throw null;
                                                }
                                            } else {
                                                i.o("mSubmitBtn");
                                                throw null;
                                            }
                                        } else {
                                            i.o("mSearchPhoto");
                                            throw null;
                                        }
                                    } else {
                                        i.o("mSearchPlate");
                                        throw null;
                                    }
                                } else {
                                    i.o("mCloseButton");
                                    throw null;
                                }
                            } else {
                                i.o("mtvGoBack");
                                throw null;
                            }
                        } else {
                            i.o("mQueryTextView");
                            throw null;
                        }
                    } else {
                        i.o("mQueryTextView");
                        throw null;
                    }
                } else {
                    i.o("mQueryTextView");
                    throw null;
                }
            } else {
                i.o("mQueryTextView");
                throw null;
            }
        }
        this.f6786w = new com.aliexpress.w.library.page.open.fragment.c(this, 1);
    }
}
