package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHETextSpanWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHETextInputWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static int DEFAULT_TEXT_SIZE = 0;
    static final int INPUT_TYPE_DIGIT = 1;
    static final int INPUT_TYPE_NORMAL = 0;
    static final int INPUT_TYPE_PHONE = 2;
    int keyboard;
    int maxLength;
    String placeHolder;
    int placeHolderColor = -7829368;
    CharSequence text = CodeInputView.EMPTY_TEXT;
    int textColor = -16777216;
    int textGravity;
    float textSize;

    @WidgetNode(id = 4596163952226405054L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2106634772") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-2106634772", new Object[]{this, obj}) : new AHETextInputWidgetNode();
        }
    }

    public class a implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EditText f5643a;

        public a(EditText editText) {
            this.f5643a = editText;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "460893213")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("460893213", new Object[]{this, view, motionEvent})).booleanValue();
            }
            if (motionEvent.getActionMasked() == 1) {
                this.f5643a.setCursorVisible(true);
            }
            return false;
        }
    }

    public static class b implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AHETextInputWidgetNode f5644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public View f5645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p4.n f5646c;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1490061584")) {
                iSurgeon.surgeon$dispatch("-1490061584", new Object[]{this, editable});
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1349196627")) {
                iSurgeon.surgeon$dispatch("1349196627", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2088071539")) {
                iSurgeon.surgeon$dispatch("2088071539", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
                return;
            }
            Editable text = ((EditText) this.f5645b).getText();
            p4.n nVar = this.f5646c;
            nVar.g(text);
            this.f5644a.postEvent(nVar);
        }
    }

    public AHETextInputWidgetNode() {
        this.textGravity = 0;
        if (DEFAULT_TEXT_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_TEXT_SIZE = o6.d.c(AHEngine.p(), 12.0f);
        }
        this.textSize = DEFAULT_TEXT_SIZE;
        this.textGravity = 0;
        this.accessibility = 1;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1281744469") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1281744469", new Object[]{this, obj}) : new AHETextInputWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995729459")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1995729459", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == 5737767606580872653L || 17177074245540L == j10) {
            return -16777216;
        }
        return (j10 == 6751005219504497256L || 2639694846181456986L == j10) ? DEFAULT_TEXT_SIZE : super.getDefaultValueForIntAttr(j10);
    }

    public int getKeyboard() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "595088599") ? ((Integer) iSurgeon.surgeon$dispatch("595088599", new Object[]{this})).intValue() : this.keyboard;
    }

    public int getMaxLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-464108088") ? ((Integer) iSurgeon.surgeon$dispatch("-464108088", new Object[]{this})).intValue() : this.maxLength;
    }

    public String getPlaceholder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2120420492") ? (String) iSurgeon.surgeon$dispatch("-2120420492", new Object[]{this}) : this.placeHolder;
    }

    public int getPlaceholderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1141192594") ? ((Integer) iSurgeon.surgeon$dispatch("-1141192594", new Object[]{this})).intValue() : this.placeHolderColor;
    }

    public CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1451920668") ? (CharSequence) iSurgeon.surgeon$dispatch("1451920668", new Object[]{this}) : this.text;
    }

    public int getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "163218812") ? ((Integer) iSurgeon.surgeon$dispatch("163218812", new Object[]{this})).intValue() : this.textColor;
    }

    public int getTextGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62397681") ? ((Integer) iSurgeon.surgeon$dispatch("62397681", new Object[]{this})).intValue() : this.textGravity;
    }

    public float getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1576849549") ? ((Float) iSurgeon.surgeon$dispatch("1576849549", new Object[]{this})).floatValue() : this.textSize;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866213751")) {
            iSurgeon.surgeon$dispatch("866213751", new Object[]{this, context, view, Long.valueOf(j10)});
            return;
        }
        if (j10 != 5288679823228297259L) {
            super.onBindEvent(context, view, j10);
            return;
        }
        b bVar = (b) view.getTag(2131362088);
        if (bVar != null) {
            ((EditText) view).removeTextChangedListener(bVar);
        }
        b bVar2 = new b();
        bVar2.f5646c = new p4.n(5288679823228297259L);
        bVar2.f5644a = this;
        bVar2.f5645b = view;
        view.setTag(2131362088, bVar2);
        ((EditText) view).addTextChangedListener(bVar2);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104743073")) {
            iSurgeon.surgeon$dispatch("2104743073", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHETextInputWidgetNode) {
            AHETextInputWidgetNode aHETextInputWidgetNode = (AHETextInputWidgetNode) aHEWidgetNode;
            this.text = aHETextInputWidgetNode.text;
            this.textColor = aHETextInputWidgetNode.textColor;
            this.textSize = aHETextInputWidgetNode.textSize;
            this.textGravity = aHETextInputWidgetNode.textGravity;
            this.keyboard = aHETextInputWidgetNode.keyboard;
            this.placeHolder = aHETextInputWidgetNode.placeHolder;
            this.maxLength = aHETextInputWidgetNode.maxLength;
            this.placeHolderColor = aHETextInputWidgetNode.placeHolderColor;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1690112609")) {
            return (View) iSurgeon.surgeon$dispatch("1690112609", new Object[]{this, context});
        }
        EditText editText = new EditText(context);
        editText.setLines(1);
        editText.setSingleLine();
        editText.setPadding(0, 0, 0, 0);
        editText.setImeOptions(6);
        editText.setEllipsize(null);
        return editText;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802942622")) {
            iSurgeon.surgeon$dispatch("-1802942622", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        setMeasuredDimension(iA == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i10) : 0, iA2 == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i11) : 0);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458389063")) {
            iSurgeon.surgeon$dispatch("-1458389063", new Object[]{this, context, view});
            return;
        }
        if (view == null || !(view instanceof EditText)) {
            return;
        }
        EditText editText = (EditText) view;
        editText.setHint(this.placeHolder);
        editText.setHintTextColor(tryFetchDarkModeColor("placeholderColor", 0, this.placeHolderColor));
        editText.setText(this.text);
        editText.setTextSize(0, this.textSize);
        editText.setTextColor(tryFetchDarkModeColor("textColor", 0, this.textColor));
        setNativeTextGravity(editText, this.textGravity);
        setKeyBoardType(editText, this.keyboard);
        editText.setCursorVisible(false);
        editText.setOnTouchListener(new a(editText));
        if (this.maxLength <= 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED)});
        } else {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.maxLength)});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604950992")) {
            iSurgeon.surgeon$dispatch("1604950992", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (5737767606580872653L == j10) {
            this.textColor = i10;
            return;
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_TEXTGRAVITY == j10) {
            this.textGravity = i10;
            return;
        }
        if (-2628107586387168847L == j10) {
            this.maxLength = i10;
            return;
        }
        if (1205272363096125842L == j10) {
            this.placeHolderColor = i10;
            return;
        }
        if (6751005219504497256L == j10) {
            this.textSize = i10;
        } else if (4100686809917705561L == j10) {
            this.keyboard = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1756073235")) {
            iSurgeon.surgeon$dispatch("-1756073235", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (AHETextSpanWidgetNode.DXTEXTSPAN_TEXT == j10) {
            this.text = str;
        } else if (5980555813819279758L == j10) {
            this.placeHolder = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617086975")) {
            iSurgeon.surgeon$dispatch("-1617086975", new Object[]{this, view});
            return;
        }
        super.setBackground(view);
        if (this.needSetBackground) {
            return;
        }
        view.setBackgroundColor(0);
    }

    public void setKeyBoardType(EditText editText, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-457623678")) {
            iSurgeon.surgeon$dispatch("-457623678", new Object[]{this, editText, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 0) {
            editText.setInputType(1);
            return;
        }
        if (i10 == 1) {
            editText.setInputType(2);
        } else if (i10 != 2) {
            editText.setInputType(1);
        } else {
            editText.setInputType(3);
        }
    }

    public void setNativeTextGravity(EditText editText, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817242853")) {
            iSurgeon.surgeon$dispatch("1817242853", new Object[]{this, editText, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 0) {
            editText.setGravity(19);
            return;
        }
        if (i10 == 1) {
            editText.setGravity(17);
        } else if (i10 == 2) {
            editText.setGravity(21);
        } else {
            editText.setGravity(16);
        }
    }
}
