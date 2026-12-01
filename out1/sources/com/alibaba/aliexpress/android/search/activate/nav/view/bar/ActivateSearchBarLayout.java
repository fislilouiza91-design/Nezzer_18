package com.alibaba.aliexpress.android.search.activate.nav.view.bar;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.CollapsibleActionView;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ImageBean;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.braintreepayments.api.c3;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ActivateSearchBarLayout extends FrameLayout implements CollapsibleActionView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EditText f6740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f6741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f6742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f6743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f6744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f6745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageButton f6746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f6751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageBean f6752n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6753o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final View f6754p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f6755q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f6756r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.p002lifecycle.e f6757s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f6758t;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "842842861")) {
                iSurgeon.surgeon$dispatch("842842861", new Object[]{this, view});
                return;
            }
            ActivateSearchBarLayout activateSearchBarLayout = ActivateSearchBarLayout.this;
            if (view == activateSearchBarLayout.f6745g) {
                activateSearchBarLayout.b();
                return;
            }
            if (view == activateSearchBarLayout.f6743e) {
                ActivateSearchBarLayout.access$500(activateSearchBarLayout, view);
                return;
            }
            if (view == activateSearchBarLayout.f6740b) {
                activateSearchBarLayout.f6740b.setFocusable(true);
                activateSearchBarLayout.f6740b.requestFocus();
                activateSearchBarLayout.setImeVisibility(true);
            } else if (view == activateSearchBarLayout.f6739a) {
                activateSearchBarLayout.f6740b.setFocusable(true);
                activateSearchBarLayout.f6740b.requestFocus();
                activateSearchBarLayout.setImeVisibility(true);
            } else if (view == activateSearchBarLayout.f6754p) {
                ActivateSearchBarLayout.access$800(activateSearchBarLayout);
                if (activateSearchBarLayout.f6755q.getVisibility() == 0) {
                    ib0.a.c().u("search.new.feature", false);
                    activateSearchBarLayout.f6755q.setVisibility(8);
                }
            }
        }
    }

    public class b implements TextView.OnEditorActionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "559128744")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("559128744", new Object[]{this, textView, Integer.valueOf(i10), keyEvent})).booleanValue();
            }
            ActivateSearchBarLayout.access$500(ActivateSearchBarLayout.this, textView);
            return true;
        }
    }

    public class c implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2000751884")) {
                iSurgeon.surgeon$dispatch("2000751884", new Object[]{this, editable});
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "162461367")) {
                iSurgeon.surgeon$dispatch("162461367", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1365860649")) {
                iSurgeon.surgeon$dispatch("-1365860649", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            } else {
                ActivateSearchBarLayout.access$1000(ActivateSearchBarLayout.this);
            }
        }
    }

    public class d implements View.OnKeyListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1348925630")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1348925630", new Object[]{this, view, Integer.valueOf(i10), keyEvent})).booleanValue();
            }
            return false;
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1667726489")) {
                iSurgeon.surgeon$dispatch("-1667726489", new Object[]{this});
                return;
            }
            ActivateSearchBarLayout activateSearchBarLayout = ActivateSearchBarLayout.this;
            InputMethodManager inputMethodManager = (InputMethodManager) activateSearchBarLayout.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                ActivateSearchBarLayout.access$1100(activateSearchBarLayout, inputMethodManager, 0);
            }
        }
    }

    public class f extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // qe.e
        public final void c(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "654428491")) {
                iSurgeon.surgeon$dispatch("654428491", new Object[]{this, bitmap});
                return;
            }
            Handler handler = ActivateSearchBarLayout.this.getHandler();
            if (handler != null) {
                handler.post(new androidx.p002lifecycle.j(this, bitmap, 3));
            }
        }
    }

    public interface g {
    }

    public interface h {
    }

    public interface i {
    }

    public interface j {
    }

    public ActivateSearchBarLayout(@NonNull Context context) {
        this(context, null, 0, 0);
    }

    public static void a(ActivateSearchBarLayout activateSearchBarLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413167655")) {
            iSurgeon.surgeon$dispatch("413167655", new Object[]{activateSearchBarLayout});
            return;
        }
        activateSearchBarLayout.f6742d.getBackground().setState(activateSearchBarLayout.f6740b.hasFocus() ? FrameLayout.FOCUSED_STATE_SET : FrameLayout.EMPTY_STATE_SET);
        activateSearchBarLayout.invalidate();
    }

    public static /* synthetic */ j access$100(ActivateSearchBarLayout activateSearchBarLayout) {
        activateSearchBarLayout.getClass();
        return null;
    }

    public static /* synthetic */ i access$1000(ActivateSearchBarLayout activateSearchBarLayout) {
        activateSearchBarLayout.getClass();
        return null;
    }

    public static void access$1100(View view, InputMethodManager inputMethodManager, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905459717")) {
            iSurgeon.surgeon$dispatch("1905459717", new Object[]{view, inputMethodManager, Integer.valueOf(i10)});
            return;
        }
        try {
            Method method = inputMethodManager.getClass().getMethod("showSoftInputUnchecked", Integer.TYPE, ResultReceiver.class);
            method.setAccessible(true);
            method.invoke(inputMethodManager, Integer.valueOf(i10), null);
        } catch (Exception unused) {
            inputMethodManager.showSoftInput(view, i10);
        }
    }

    public static void access$500(ActivateSearchBarLayout activateSearchBarLayout, View view) {
        activateSearchBarLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "514000451")) {
            iSurgeon.surgeon$dispatch("514000451", new Object[]{activateSearchBarLayout, view});
        }
    }

    public static /* synthetic */ g access$800(ActivateSearchBarLayout activateSearchBarLayout) {
        activateSearchBarLayout.getClass();
        return null;
    }

    private void setHint(CharSequence charSequence) {
        EditText editText = this.f6740b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207999173")) {
            iSurgeon.surgeon$dispatch("-1207999173", new Object[]{this, charSequence});
            return;
        }
        if (charSequence != null) {
            try {
                editText.setHint(charSequence);
                showShaddingDrawable(c3.d(editText.getText().toString()));
            } catch (Exception e10) {
                l.d("SearchViewV2", e10, new Object[0]);
            }
        }
    }

    public final void b() {
        EditText editText = this.f6740b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1086332668")) {
            iSurgeon.surgeon$dispatch("1086332668", new Object[]{this});
            return;
        }
        if (!TextUtils.isEmpty(editText.getText())) {
            editText.setText(CodeInputView.EMPTY_TEXT);
            editText.requestFocus();
            setImeVisibility(true);
        } else if (this.f6747i) {
            clearFocus();
            updateViewsVisibility(true);
        }
    }

    public View getImageSearch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1732966785") ? (View) iSurgeon.surgeon$dispatch("-1732966785", new Object[]{this}) : this.f6754p;
    }

    public CharSequence getQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "887022850") ? (CharSequence) iSurgeon.surgeon$dispatch("887022850", new Object[]{this}) : this.f6740b.getText();
    }

    public EditText getQueryTextView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-422618091") ? (EditText) iSurgeon.surgeon$dispatch("-422618091", new Object[]{this}) : this.f6740b;
    }

    public int getSearchBarHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "334528545") ? ((Integer) iSurgeon.surgeon$dispatch("334528545", new Object[]{this})).intValue() : this.f6744f.getMeasuredHeight();
    }

    public View getSubmitButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-358002270") ? (View) iSurgeon.surgeon$dispatch("-358002270", new Object[]{this}) : this.f6743e;
    }

    public boolean isIconified() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1129010148") ? ((Boolean) iSurgeon.surgeon$dispatch("-1129010148", new Object[]{this})).booleanValue() : this.f6748j;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272567203")) {
            iSurgeon.surgeon$dispatch("1272567203", new Object[]{this});
            return;
        }
        clearFocus();
        updateViewsVisibility(true);
        this.f6740b.setImeOptions(this.f6750l);
        this.f6749k = false;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewExpanded() {
        EditText editText = this.f6740b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313313385")) {
            iSurgeon.surgeon$dispatch("-313313385", new Object[]{this});
            return;
        }
        if (this.f6749k) {
            return;
        }
        this.f6749k = true;
        int imeOptions = editText.getImeOptions();
        this.f6750l = imeOptions;
        editText.setImeOptions(imeOptions | 33554432);
        editText.setText(CodeInputView.EMPTY_TEXT);
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "837743391")) {
            iSurgeon.surgeon$dispatch("837743391", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            removeCallbacks(this.f6757s);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398396139")) {
            iSurgeon.surgeon$dispatch("-398396139", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.onWindowFocusChanged(z10);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1600808729")) {
            iSurgeon2.surgeon$dispatch("-1600808729", new Object[]{this});
        } else {
            post(this.f6757s);
        }
    }

    public void setIconified(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1520692218")) {
            iSurgeon.surgeon$dispatch("1520692218", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            b();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "401473408")) {
            iSurgeon2.surgeon$dispatch("401473408", new Object[]{this});
            return;
        }
        updateViewsVisibility(false);
        this.f6740b.requestFocus();
        setImeVisibility(true);
    }

    public void setIconifiedByDefault(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864103726")) {
            iSurgeon.surgeon$dispatch("1864103726", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            if (this.f6747i == z10) {
                return;
            }
            this.f6747i = z10;
            updateViewsVisibility(z10);
            updateQueryHint();
        }
    }

    public void setImageBean(ImageBean imageBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-507679645")) {
            iSurgeon.surgeon$dispatch("-507679645", new Object[]{this, imageBean});
        } else {
            this.f6752n = imageBean;
        }
    }

    public ActivateSearchBarLayout setImageSearchClickListener(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1162334999") ? (ActivateSearchBarLayout) iSurgeon.surgeon$dispatch("-1162334999", new Object[]{this, gVar}) : this;
    }

    public void setImeVisibility(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "244830459")) {
            iSurgeon.surgeon$dispatch("244830459", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        e eVar = this.f6758t;
        if (z10) {
            if (!ib0.a.c().a("AESearchView.FirstIn", true)) {
                post(eVar);
                return;
            } else {
                ib0.a.c().u("AESearchView.FirstIn", false);
                clearFocus();
                return;
            }
        }
        removeCallbacks(eVar);
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    public ActivateSearchBarLayout setOnTextChangeListener(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2002244826") ? (ActivateSearchBarLayout) iSurgeon.surgeon$dispatch("2002244826", new Object[]{this, iVar}) : this;
    }

    public void setQuery(CharSequence charSequence) {
        EditText editText = this.f6740b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664955032")) {
            iSurgeon.surgeon$dispatch("-1664955032", new Object[]{this, charSequence});
        } else {
            editText.setText(charSequence);
            editText.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
        }
    }

    public void setQueryHint(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284931359")) {
            iSurgeon.surgeon$dispatch("-284931359", new Object[]{this, charSequence});
        } else {
            this.f6751m = charSequence;
            updateQueryHint();
        }
    }

    public void setSearchFocus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536988868")) {
            iSurgeon.surgeon$dispatch("-536988868", new Object[]{this});
        } else {
            this.f6740b.setCursorVisible(true);
            this.f6746h.setVisibility(0);
        }
    }

    public ActivateSearchBarLayout setSearchViewGobackListener(j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1722925318") ? (ActivateSearchBarLayout) iSurgeon.surgeon$dispatch("-1722925318", new Object[]{this, jVar}) : this;
    }

    public ActivateSearchBarLayout setSubmitQueryListener(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1113447479") ? (ActivateSearchBarLayout) iSurgeon.surgeon$dispatch("1113447479", new Object[]{this, hVar}) : this;
    }

    public void showNewStyle() {
        EditText editText = this.f6740b;
        ImageView imageView = this.f6745g;
        View view = this.f6743e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345792836")) {
            iSurgeon.surgeon$dispatch("-1345792836", new Object[]{this});
            return;
        }
        view.setVisibility(0);
        view.setOnClickListener(this.f6756r);
        findViewById(2131361832).setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.addRule(16, view.getId());
        layoutParams.removeRule(21);
        layoutParams.setMarginEnd(com.aliexpress.service.utils.a.a(getContext(), 0.0f));
        imageView.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) editText.getLayoutParams();
        layoutParams2.setMarginEnd(com.aliexpress.service.utils.a.a(getContext(), 74.0f));
        editText.setLayoutParams(layoutParams2);
    }

    public void showShaddingDrawable(boolean z10) {
        ImageBean imageBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715646235")) {
            iSurgeon.surgeon$dispatch("715646235", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f6753o = z10;
        if (!z10 || (imageBean = this.f6752n) == null || TextUtils.isEmpty(imageBean.url)) {
            this.f6740b.setCompoundDrawables(null, null, null, null);
        } else {
            te.g.n().q(new f(), RequestParams.p().O0(this.f6752n.url).e(true));
        }
    }

    public void updateCloseButton() {
        ImageView imageView = this.f6745g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319137823")) {
            iSurgeon.surgeon$dispatch("319137823", new Object[]{this});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f6740b.getText());
        if (!zIsEmpty || (this.f6747i && !this.f6749k)) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        imageView.getDrawable().setState(!zIsEmpty ? FrameLayout.ENABLED_STATE_SET : FrameLayout.EMPTY_STATE_SET);
    }

    public void updateQueryHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713358554")) {
            iSurgeon.surgeon$dispatch("1713358554", new Object[]{this});
            return;
        }
        CharSequence charSequence = this.f6751m;
        if (charSequence != null) {
            setHint(charSequence);
        } else {
            setHint(CodeInputView.EMPTY_TEXT);
        }
    }

    public void updateViewsVisibility(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224149909")) {
            iSurgeon.surgeon$dispatch("-224149909", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f6748j = z10;
        TextUtils.isEmpty(this.f6740b.getText());
        this.f6741c.setVisibility(z10 ? 8 : 0);
        updateCloseButton();
    }

    public ActivateSearchBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public ActivateSearchBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ActivateSearchBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f6753o = false;
        a aVar = new a();
        this.f6756r = aVar;
        this.f6757s = new androidx.p002lifecycle.e(this, 5);
        b bVar = new b();
        c cVar = new c();
        d dVar = new d();
        this.f6758t = new e();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543163936")) {
            iSurgeon.surgeon$dispatch("543163936", new Object[]{this, context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131560958, this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1172398749")) {
            iSurgeon2.surgeon$dispatch("1172398749", new Object[]{this, viewInflate});
            return;
        }
        EditText editText = (EditText) viewInflate.findViewById(2131361834);
        this.f6740b = editText;
        editText.setImeOptions(3);
        View viewFindViewById = viewInflate.findViewById(2131363200);
        this.f6739a = viewFindViewById;
        viewFindViewById.setOnClickListener(aVar);
        this.f6741c = viewInflate.findViewById(2131361831);
        this.f6742d = viewInflate.findViewById(2131361833);
        this.f6743e = viewInflate.findViewById(2131366244);
        this.f6744f = viewInflate.findViewById(2131361829);
        this.f6745g = (ImageView) viewInflate.findViewById(2131361830);
        this.f6754p = viewInflate.findViewById(2131366241);
        this.f6755q = viewInflate.findViewById(2131368231);
        this.f6745g.setOnClickListener(aVar);
        this.f6743e.setOnClickListener(aVar);
        this.f6740b.setOnClickListener(aVar);
        this.f6754p.setOnClickListener(aVar);
        this.f6740b.addTextChangedListener(cVar);
        this.f6740b.setOnEditorActionListener(bVar);
        this.f6740b.setOnKeyListener(dVar);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(2131367868);
        this.f6746h = imageButton;
        imageButton.setOnClickListener(new com.alibaba.aliexpress.android.search.activate.nav.view.bar.a(this));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "882516259")) {
            iSurgeon3.surgeon$dispatch("882516259", new Object[]{this});
            return;
        }
        updateViewsVisibility(this.f6747i);
        updateQueryHint();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1948613579")) {
            iSurgeon4.surgeon$dispatch("1948613579", new Object[]{this});
        } else if (ib0.a.c().a("search.new.feature", true)) {
            this.f6755q.setVisibility(0);
        } else {
            this.f6755q.setVisibility(8);
        }
    }
}
