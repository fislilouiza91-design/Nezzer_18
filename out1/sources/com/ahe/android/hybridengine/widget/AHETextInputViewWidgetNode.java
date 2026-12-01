package com.ahe.android.hybridengine.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.annotation.WidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHETextInputViewWidgetNode extends AHETextInputWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEORDERTEXTINPUTVIEWCHEN_CURSORCOLOR = -1990674490194665048L;
    public static final long AHETEXTINPUTVIEW_COUNTNUMCOLOR = 9071837297406208101L;
    public static final long AHETEXTINPUTVIEW_ISSHOWHINTNUM = 2472129721305181261L;
    public static final long AHETEXTINPUTVIEW_ISSINGLELINE = 9201315914461489362L;
    public static final long AHETEXTINPUTVIEW_MULTILINEMAXHEIGHT = 2175688563532828996L;
    public static final long AHETEXTINPUTVIEW_TEXTINPUTVIEW = -7398276613927103139L;
    public static final long AHETEXTINPUTVIEW_TOTALNUMCOLOR = 36296692771444064L;
    private int countNumColor;
    private int cursorColor;
    private int multiLineMaxHeight;
    private int totalNumColor;
    private boolean isSingleLine = true;
    private boolean isShowHintNum = false;

    @WidgetNode(id = AHETextInputViewWidgetNode.AHETEXTINPUTVIEW_TEXTINPUTVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2030378545") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("2030378545", new Object[]{this, obj}) : new AHETextInputViewWidgetNode();
        }
    }

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EditText f5634a;

        public a(EditText editText) {
            this.f5634a = editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1375411416")) {
                iSurgeon.surgeon$dispatch("-1375411416", new Object[]{this, view});
                return;
            }
            EditText editText = this.f5634a;
            editText.requestFocus();
            editText.setCursorVisible(true);
            AHETextInputViewWidgetNode.this.showSoftInput(editText);
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f5636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f5637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditText f5638c;

        public b(TextView textView, View view, EditText editText) {
            this.f5636a = textView;
            this.f5637b = view;
            this.f5638c = editText;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-595723127")) {
                iSurgeon.surgeon$dispatch("-595723127", new Object[]{this});
            } else {
                TextView textView = this.f5636a;
                this.f5638c.setMaxHeight((this.f5637b.getHeight() - textView.getMeasuredHeight()) - ((RelativeLayout.LayoutParams) textView.getLayoutParams()).bottomMargin);
            }
        }
    }

    public class c implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EditText f5639a;

        public c(EditText editText) {
            this.f5639a = editText;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2071488202")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2071488202", new Object[]{this, view, motionEvent})).booleanValue();
            }
            if (motionEvent.getActionMasked() == 1) {
                this.f5639a.setCursorVisible(true);
            }
            return false;
        }
    }

    public static class d implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AHETextInputViewWidgetNode f5640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public View f5641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p4.n f5642c;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-63968501")) {
                iSurgeon.surgeon$dispatch("-63968501", new Object[]{this, editable});
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1000734744")) {
                iSurgeon.surgeon$dispatch("1000734744", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-947683144")) {
                iSurgeon.surgeon$dispatch("-947683144", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
                return;
            }
            View view = this.f5641b;
            boolean z10 = view instanceof RelativeLayout;
            AHETextInputViewWidgetNode aHETextInputViewWidgetNode = this.f5640a;
            p4.n nVar = this.f5642c;
            if (!z10) {
                nVar.g(((EditText) view).getText());
                aHETextInputViewWidgetNode.postEvent(nVar);
            } else {
                ((TextView) view.findViewById(2131368150)).setText(String.valueOf(charSequence.length()));
                nVar.g(((EditText) view.findViewById(2131365133)).getText());
                aHETextInputViewWidgetNode.postEvent(nVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSoftInput(EditText editText) {
        InputMethodManager inputMethodManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994694756")) {
            iSurgeon.surgeon$dispatch("-1994694756", new Object[]{this, editText});
            return;
        }
        if (editText == null || getAHERuntimeContext() == null || getAHERuntimeContext().q() == null) {
            return;
        }
        if (((getAHERuntimeContext().q() instanceof Activity) && ((Activity) getAHERuntimeContext().q()).isFinishing()) || (inputMethodManager = (InputMethodManager) getAHERuntimeContext().q().getSystemService("input_method")) == null) {
            return;
        }
        editText.requestFocus();
        editText.requestFocusFromTouch();
        inputMethodManager.showSoftInput(editText, 0);
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextInputWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1832829850") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1832829850", new Object[]{this, obj}) : new AHETextInputViewWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextInputWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002660462")) {
            iSurgeon.surgeon$dispatch("-2002660462", new Object[]{this, context, view, Long.valueOf(j10)});
            return;
        }
        if (j10 != 5288679823228297259L) {
            super.onBindEvent(context, view, j10);
            return;
        }
        if (view instanceof EditText) {
            super.onBindEvent(context, view, j10);
            return;
        }
        d dVar = (d) view.getTag(2131362088);
        EditText editText = (EditText) view.findViewById(2131365133);
        if (dVar != null) {
            editText.removeTextChangedListener(dVar);
        }
        d dVar2 = new d();
        dVar2.f5642c = new p4.n(5288679823228297259L);
        dVar2.f5640a = this;
        dVar2.f5641b = view;
        editText.setTag(2131362088, dVar2);
        editText.addTextChangedListener(dVar2);
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextInputWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027286694")) {
            iSurgeon.surgeon$dispatch("1027286694", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHETextInputViewWidgetNode) {
            AHETextInputViewWidgetNode aHETextInputViewWidgetNode = (AHETextInputViewWidgetNode) aHEWidgetNode;
            this.multiLineMaxHeight = aHETextInputViewWidgetNode.multiLineMaxHeight;
            this.isSingleLine = aHETextInputViewWidgetNode.isSingleLine;
            this.cursorColor = aHETextInputViewWidgetNode.cursorColor;
            this.isShowHintNum = aHETextInputViewWidgetNode.isShowHintNum;
            this.countNumColor = aHETextInputViewWidgetNode.countNumColor;
            this.totalNumColor = aHETextInputViewWidgetNode.totalNumColor;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextInputWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-64999706")) {
            return (View) iSurgeon.surgeon$dispatch("-64999706", new Object[]{this, context});
        }
        if (this.isSingleLine) {
            return super.onCreateView(context);
        }
        View viewA = n6.b.a(2131560174, context);
        ((EditText) viewA.findViewById(2131365133)).setBackgroundColor(0);
        if (this.isShowHintNum) {
            TextView textView = (TextView) viewA.findViewById(2131368151);
            TextView textView2 = (TextView) viewA.findViewById(2131368150);
            textView.setVisibility(0);
            textView2.setVisibility(0);
        }
        return viewA;
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextInputWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065314457")) {
            iSurgeon.surgeon$dispatch("-1065314457", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else if (this.isSingleLine) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(i10, this.multiLineMaxHeight);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextInputWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        EditText editText;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32295980")) {
            iSurgeon.surgeon$dispatch("-32295980", new Object[]{this, context, view});
            return;
        }
        if (view != null) {
            if ((view instanceof EditText) || (view instanceof RelativeLayout)) {
                if (this.isSingleLine) {
                    editText = (EditText) view;
                    setKeyBoardType(editText, this.keyboard);
                } else {
                    editText = (EditText) view.findViewById(2131365133);
                    TextView textView = (TextView) view.findViewById(2131368151);
                    if (this.maxLength > 0) {
                        textView.setText("/" + this.maxLength);
                    }
                    int i10 = this.countNumColor;
                    if (i10 != 0) {
                        ((TextView) view.findViewById(2131368150)).setTextColor(tryFetchDarkModeColor("textColor", 0, i10));
                    }
                    int i11 = this.totalNumColor;
                    if (i11 != 0) {
                        textView.setTextColor(tryFetchDarkModeColor("textColor", 0, i11));
                    }
                    view.setOnClickListener(new a(editText));
                    if (this.isShowHintNum) {
                        view.post(new b(textView, view, editText));
                    }
                }
                editText.setHint(this.placeHolder);
                editText.setHintTextColor(tryFetchDarkModeColor("placeholderColor", 0, this.placeHolderColor));
                editText.setText(this.text);
                editText.setTextSize(0, this.textSize);
                editText.setTextColor(tryFetchDarkModeColor("textColor", 0, this.textColor));
                setNativeTextGravity(editText, this.textGravity);
                editText.setCursorVisible(false);
                int i12 = this.cursorColor;
                if (i12 != 0) {
                    setCursorDrawableColor(editText, i12);
                }
                editText.setOnTouchListener(new c(editText));
                if (this.maxLength <= 0) {
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED)});
                } else {
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.maxLength)});
                }
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextInputWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-324593963")) {
            iSurgeon.surgeon$dispatch("-324593963", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHETEXTINPUTVIEW_MULTILINEMAXHEIGHT) {
            this.multiLineMaxHeight = i10;
            return;
        }
        if (j10 == AHEORDERTEXTINPUTVIEWCHEN_CURSORCOLOR) {
            this.cursorColor = i10;
            return;
        }
        if (j10 == AHETEXTINPUTVIEW_COUNTNUMCOLOR) {
            this.countNumColor = i10;
            return;
        }
        if (j10 == AHETEXTINPUTVIEW_TOTALNUMCOLOR) {
            this.totalNumColor = i10;
            return;
        }
        if (j10 == AHETEXTINPUTVIEW_ISSINGLELINE) {
            this.isSingleLine = i10 != 0;
        } else if (j10 == AHETEXTINPUTVIEW_ISSHOWHINTNUM) {
            this.isShowHintNum = i10 != 0;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    public void setCursorDrawableColor(EditText editText, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450668869")) {
            iSurgeon.surgeon$dispatch("-450668869", new Object[]{this, editText, Integer.valueOf(i10)});
            return;
        }
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i11 = declaredField.getInt(editText);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable[] drawableArr = {editText.getContext().getResources().getDrawable(i11), editText.getContext().getResources().getDrawable(i11)};
            Drawable drawable = drawableArr[0];
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(i10, mode);
            drawableArr[1].setColorFilter(i10, mode);
            declaredField3.set(obj, drawableArr);
        } catch (Throwable unused) {
            b5.a.f("AEHybridX", "textInput 游标颜色设置失败");
        }
    }
}
