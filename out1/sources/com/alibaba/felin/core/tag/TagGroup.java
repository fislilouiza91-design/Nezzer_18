package com.alibaba.felin.core.tag;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.ArrowKeyMovementMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TagGroup extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f10154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10161j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10162k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10163l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10164m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10165n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f10166o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f10167p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10168q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10169r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f10170s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f10171t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10172u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f10173v;

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String[] f10174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f10176c;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                String[] strArr = new String[parcel.readInt()];
                savedState.f10174a = strArr;
                parcel.readStringArray(strArr);
                savedState.f10175b = parcel.readInt();
                savedState.f10176c = parcel.readString();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10174a.length);
            parcel.writeStringArray(this.f10174a);
            parcel.writeInt(this.f10175b);
            parcel.writeString(this.f10176c);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TagGroup.this.submitTag();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f fVar = (f) view;
            TagGroup tagGroup = TagGroup.this;
            if (!tagGroup.f10152a) {
                f checkedTag = tagGroup.getCheckedTag();
                if (checkedTag != null) {
                    checkedTag.b(false);
                }
                fVar.b(true);
                TagGroup.access$300(tagGroup);
                TagGroup.access$400(tagGroup);
                return;
            }
            if (fVar.f10179a == 2) {
                f checkedTag2 = tagGroup.getCheckedTag();
                if (checkedTag2 != null) {
                    checkedTag2.b(false);
                    return;
                }
                return;
            }
            if (fVar.f10180b) {
                tagGroup.deleteTag(fVar);
                return;
            }
            f checkedTag3 = tagGroup.getCheckedTag();
            if (checkedTag3 != null) {
                checkedTag3.b(false);
            }
            fVar.b(true);
        }
    }

    public interface c {
    }

    public interface d {
    }

    public interface e {
    }

    public class f extends TextView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10181c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Paint f10182d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Paint f10183e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final RectF f10184f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final RectF f10185g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final RectF f10186h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final RectF f10187i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final RectF f10188j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final RectF f10189k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final RectF f10190l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Rect f10191m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final Path f10192n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final DashPathEffect f10193o;

        public class a implements TextView.OnEditorActionListener {
            public a() {
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                if (i10 != 0 || keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                f fVar = f.this;
                if (fVar.getText() != null && fVar.getText().length() > 0) {
                    fVar.setFocusable(false);
                    fVar.setFocusableInTouchMode(false);
                    fVar.setHint((CharSequence) null);
                    fVar.setMovementMethod(null);
                    fVar.f10179a = 1;
                    fVar.a();
                    fVar.requestLayout();
                    TagGroup tagGroup = TagGroup.this;
                    TagGroup.access$1100(tagGroup);
                    tagGroup.appendInputTag();
                }
                return true;
            }
        }

        public class b implements View.OnKeyListener {
            public b() {
            }

            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                TagGroup tagGroup;
                f lastNormalTagView;
                if (i10 == 67 && keyEvent.getAction() == 0) {
                    f fVar = f.this;
                    if (TextUtils.isEmpty(fVar.getText().toString()) && (lastNormalTagView = (tagGroup = TagGroup.this).getLastNormalTagView()) != null) {
                        if (lastNormalTagView.f10180b) {
                            tagGroup.removeView(lastNormalTagView);
                            TagGroup.access$1100(tagGroup);
                            return true;
                        }
                        f checkedTag = tagGroup.getCheckedTag();
                        if (checkedTag != null) {
                            checkedTag.b(false);
                        }
                        lastNormalTagView.b(true);
                        return true;
                    }
                }
                return false;
            }
        }

        public class c implements TextWatcher {
            public c() {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                f checkedTag = TagGroup.this.getCheckedTag();
                if (checkedTag != null) {
                    checkedTag.b(false);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        }

        public class d extends InputConnectionWrapper {
            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean deleteSurroundingText(int i10, int i11) {
                if (i10 == 1 && i11 == 0) {
                    return sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67));
                }
                return super.deleteSurroundingText(i10, i11);
            }
        }

        public f(Context context, int i10, CharSequence charSequence) {
            super(context);
            this.f10180b = false;
            this.f10181c = false;
            Paint paint = new Paint(1);
            this.f10182d = paint;
            Paint paint2 = new Paint(1);
            this.f10183e = paint2;
            Paint paint3 = new Paint(1);
            this.f10184f = new RectF();
            this.f10185g = new RectF();
            this.f10186h = new RectF();
            this.f10187i = new RectF();
            this.f10188j = new RectF();
            this.f10189k = new RectF();
            this.f10190l = new RectF();
            this.f10191m = new Rect();
            this.f10192n = new Path();
            this.f10193o = new DashPathEffect(new float[]{10.0f, 5.0f}, 0.0f);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(TagGroup.this.f10166o);
            Paint.Style style = Paint.Style.FILL;
            paint2.setStyle(style);
            paint3.setStyle(style);
            paint3.setStrokeWidth(4.0f);
            paint3.setColor(TagGroup.this.f10163l);
            setPadding(TagGroup.this.f10170s, TagGroup.this.f10171t, TagGroup.this.f10170s, TagGroup.this.f10171t);
            setLayoutParams(new LayoutParams(-2, -2));
            setGravity(17);
            setText(charSequence);
            setTextSize(0, TagGroup.this.f10167p);
            this.f10179a = i10;
            setClickable(TagGroup.this.f10152a);
            setFocusable(i10 == 2);
            setFocusableInTouchMode(i10 == 2);
            setHint(i10 == 2 ? TagGroup.this.f10154c : null);
            setMovementMethod(i10 == 2 ? ArrowKeyMovementMethod.getInstance() : null);
            if (i10 == 2) {
                requestFocus();
                setOnEditorActionListener(new a());
                setOnKeyListener(new b());
                addTextChangedListener(new c());
            }
            a();
        }

        public final void a() {
            TagGroup tagGroup = TagGroup.this;
            boolean z10 = tagGroup.f10152a;
            Paint paint = this.f10183e;
            Paint paint2 = this.f10182d;
            if (!z10) {
                paint2.setColor(tagGroup.f10155d);
                paint.setColor(this.f10180b ? tagGroup.f10164m : tagGroup.f10157f);
                setTextColor(this.f10180b ? tagGroup.f10162k : tagGroup.f10156e);
                paint2.setColor(this.f10180b ? tagGroup.f10161j : tagGroup.f10155d);
            } else if (this.f10179a == 2) {
                paint2.setColor(tagGroup.f10158g);
                paint2.setPathEffect(this.f10193o);
                paint.setColor(tagGroup.f10157f);
                setHintTextColor(tagGroup.f10159h);
                setTextColor(tagGroup.f10160i);
            } else {
                paint2.setPathEffect(null);
                if (this.f10180b) {
                    paint2.setColor(tagGroup.f10161j);
                    paint.setColor(tagGroup.f10164m);
                    setTextColor(tagGroup.f10162k);
                } else {
                    paint2.setColor(tagGroup.f10155d);
                    paint.setColor(tagGroup.f10157f);
                    setTextColor(tagGroup.f10156e);
                }
            }
            if (this.f10181c) {
                paint.setColor(tagGroup.f10165n);
            }
        }

        public final void b(boolean z10) {
            this.f10180b = z10;
            a();
            invalidate();
        }

        @Override // android.widget.TextView
        public final boolean getDefaultEditable() {
            return true;
        }

        @Override // android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            return new d(super.onCreateInputConnection(editorInfo), true);
        }

        @Override // android.widget.TextView, android.view.View
        public final void onDraw(Canvas canvas) {
            RectF rectF = this.f10184f;
            Paint paint = this.f10183e;
            canvas.drawArc(rectF, -180.0f, 90.0f, true, paint);
            canvas.drawArc(this.f10185g, -270.0f, 90.0f, true, paint);
            canvas.drawArc(this.f10186h, -90.0f, 90.0f, true, paint);
            canvas.drawArc(this.f10187i, 0.0f, 90.0f, true, paint);
            canvas.drawRect(this.f10188j, paint);
            canvas.drawRect(this.f10189k, paint);
            canvas.drawPath(this.f10192n, this.f10182d);
            super.onDraw(canvas);
        }

        @Override // android.view.View
        public final void onSizeChanged(int i10, int i11, int i12, int i13) {
            super.onSizeChanged(i10, i11, i12, i13);
            TagGroup tagGroup = TagGroup.this;
            float f10 = tagGroup.f10166o;
            float f11 = (int) tagGroup.f10166o;
            float f12 = (int) ((i10 + f10) - (tagGroup.f10166o * 2.0f));
            float f13 = i11;
            float f14 = (int) ((f11 + f13) - (tagGroup.f10166o * 2.0f));
            float f15 = f14 - f11;
            float fMin = tagGroup.f10153b ? Math.min(f15, tagGroup.dp2px(8.0f)) : f15;
            RectF rectF = this.f10184f;
            float f16 = f10 + fMin;
            float f17 = f11 + fMin;
            rectF.set(f10, f11, f16, f17);
            RectF rectF2 = this.f10185g;
            float f18 = f14 - fMin;
            rectF2.set(f10, f18, f16, f14);
            RectF rectF3 = this.f10186h;
            float f19 = f12 - fMin;
            rectF3.set(f19, f11, f12, f17);
            RectF rectF4 = this.f10187i;
            rectF4.set(f19, f18, f12, f14);
            Path path = this.f10192n;
            path.reset();
            path.addArc(rectF, -180.0f, 90.0f);
            path.addArc(rectF2, -270.0f, 90.0f);
            path.addArc(rectF3, -90.0f, 90.0f);
            path.addArc(rectF4, 0.0f, 90.0f);
            float f20 = fMin / 2.0f;
            float f21 = f10 + f20;
            path.moveTo(f21, f11);
            float f22 = f12 - f20;
            path.lineTo(f22, f11);
            path.moveTo(f21, f14);
            path.lineTo(f22, f14);
            float f23 = f11 + f20;
            path.moveTo(f10, f23);
            float f24 = f14 - f20;
            path.lineTo(f10, f24);
            path.moveTo(f12, f23);
            path.lineTo(f12, f24);
            this.f10188j.set(f10, f23, f12, f24);
            this.f10189k.set(f21, f11, f22, f14);
            float f25 = f13 / 2.5f;
            int iRound = Math.round(f15);
            RectF rectF5 = this.f10190l;
            float f26 = ((f12 - f25) - tagGroup.f10170s) + 3.0f;
            float f27 = iRound / 2;
            float f28 = f25 / 2.0f;
            rectF5.set(f26, (f11 + f27) - f28, (f12 - tagGroup.f10170s) + 3.0f, (f14 - f27) + f28);
            if (this.f10180b) {
                setPadding(tagGroup.f10170s, tagGroup.f10171t, (int) ((iRound / 2.5f) + tagGroup.f10170s + 3.0f), tagGroup.f10171t);
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0035  */
        @Override // android.widget.TextView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (this.f10179a == 2) {
                return super.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            Rect rect = this.f10191m;
            if (action == 0) {
                getDrawingRect(rect);
                this.f10181c = true;
                a();
                invalidate();
            } else if (action == 1) {
                this.f10181c = false;
                a();
                invalidate();
            } else if (action != 2) {
                if (action == 3) {
                    this.f10181c = false;
                    a();
                    invalidate();
                }
            } else if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.f10181c = false;
                a();
                invalidate();
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public TagGroup(Context context) {
        this(context, null);
    }

    public static /* synthetic */ c access$1100(TagGroup tagGroup) {
        tagGroup.getClass();
        return null;
    }

    public static /* synthetic */ d access$300(TagGroup tagGroup) {
        tagGroup.getClass();
        return null;
    }

    public static /* synthetic */ e access$400(TagGroup tagGroup) {
        tagGroup.getClass();
        return null;
    }

    public void appendInputTag() {
        appendInputTag(null);
    }

    public void appendTag(CharSequence charSequence) {
        f fVar = new f(getContext(), 1, charSequence);
        fVar.setOnClickListener(this.f10173v);
        addView(fVar);
    }

    public void deleteTag(f fVar) {
        removeView(fVar);
    }

    public float dp2px(float f10) {
        return TypedValue.applyDimension(1, f10, getResources().getDisplayMetrics());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public f getCheckedTag() {
        int checkedTagIndex = getCheckedTagIndex();
        if (checkedTagIndex != -1) {
            return getTagAt(checkedTagIndex);
        }
        return null;
    }

    public int getCheckedTagIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getTagAt(i10).f10180b) {
                return i10;
            }
        }
        return -1;
    }

    public f getInputTag() {
        f tagAt;
        if (this.f10152a && (tagAt = getTagAt(getChildCount() - 1)) != null && tagAt.f10179a == 2) {
            return tagAt;
        }
        return null;
    }

    public String getInputTagText() {
        f inputTag = getInputTag();
        if (inputTag != null) {
            return inputTag.getText().toString();
        }
        return null;
    }

    public f getLastNormalTagView() {
        return getTagAt(this.f10152a ? getChildCount() - 2 : getChildCount() - 1);
    }

    public f getTagAt(int i10) {
        return (f) getChildAt(i10);
    }

    public int getTagIndex(View view) {
        int childCount = getChildCount();
        for (int i10 = 0; view != null && i10 < childCount; i10++) {
            if (getTagAt(i10) == view) {
                return i10;
            }
        }
        return -1;
    }

    public String[] getTags() {
        int childCount = getChildCount();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < childCount; i10++) {
            f tagAt = getTagAt(i10);
            if (tagAt.f10179a == 1) {
                arrayList.add(tagAt.getText().toString());
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void measureView() {
        if (getLayoutParams() == null) {
            new ViewGroup.LayoutParams(-1, -2);
        }
        measure(1073741824, 1073741824);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i12 - i10) - getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = getChildCount();
        int i14 = paddingLeft;
        int iMax = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (childAt.getVisibility() != 8) {
                if (i14 + measuredWidth > paddingRight) {
                    paddingTop += iMax + this.f10169r;
                    i14 = paddingLeft;
                    iMax = measuredHeight;
                } else {
                    iMax = Math.max(iMax, measuredHeight);
                }
                childAt.layout(i14, paddingTop, i14 + measuredWidth, measuredHeight + paddingTop);
                i14 += measuredWidth + this.f10168q;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        measureChildren(i10, i11);
        int paddingRight = size - (getPaddingRight() + getPaddingLeft());
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            i12 = this.f10169r;
            if (i14 >= childCount || ((i13 = this.f10172u) > 0 && i15 > 0 && i15 + 1 >= i13)) {
                break;
            }
            View childAt = getChildAt(i14);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i19 = size;
            if (childAt.getVisibility() != 8) {
                int i20 = i16 + measuredWidth;
                if (i20 <= paddingRight || this.f10172u == 1) {
                    measuredHeight = Math.max(i18, measuredHeight);
                    measuredWidth = i20;
                } else {
                    i17 += i18 + i12;
                    i15++;
                }
                i16 = measuredWidth + this.f10168q;
                i18 = measuredHeight;
            }
            i14++;
            size = i19;
        }
        int i21 = size;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + i18 + i12 + i17;
        int paddingRight2 = i15 == 0 ? getPaddingRight() + getPaddingLeft() + i16 : i21;
        if (mode == 1073741824) {
            paddingRight2 = i21;
        }
        if (mode2 != 1073741824) {
            size2 = paddingBottom;
        }
        setMeasuredDimension(paddingRight2, size2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setTags(savedState.f10174a);
        f tagAt = getTagAt(savedState.f10175b);
        if (tagAt != null) {
            tagAt.b(true);
        }
        if (getInputTag() != null) {
            getInputTag().setText(savedState.f10176c);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10174a = getTags();
        savedState.f10175b = getCheckedTagIndex();
        if (getInputTag() != null) {
            savedState.f10176c = getInputTag().getText().toString();
        }
        return savedState;
    }

    public void setMaxLines(int i10) {
        if (i10 >= 0) {
            this.f10172u = i10;
        }
    }

    public void setOnTagChangeListener(c cVar) {
    }

    @Deprecated
    public void setOnTagClickListener(d dVar) {
    }

    public void setTags(List<String> list) {
        setTags((String[]) list.toArray(new String[list.size()]));
    }

    public float sp2px(float f10) {
        return TypedValue.applyDimension(2, f10, getResources().getDisplayMetrics());
    }

    public void submitTag() {
        f inputTag = getInputTag();
        if (inputTag == null || inputTag.getText() == null || inputTag.getText().length() <= 0) {
            return;
        }
        inputTag.setFocusable(false);
        inputTag.setFocusableInTouchMode(false);
        inputTag.setHint((CharSequence) null);
        inputTag.setMovementMethod(null);
        inputTag.f10179a = 1;
        inputTag.a();
        inputTag.requestLayout();
        appendInputTag();
    }

    public TagGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130970404);
    }

    public void appendInputTag(String str) {
        if (getInputTag() != null) {
            throw new IllegalStateException("Already has a INPUT tag in group.");
        }
        f fVar = new f(getContext(), 2, str);
        fVar.setOnClickListener(this.f10173v);
        addView(fVar);
    }

    public void setOnTagClickListener(e eVar) {
    }

    public void setTags(String... strArr) {
        removeAllViews();
        for (String str : strArr) {
            appendTag(str);
        }
        if (this.f10152a) {
            appendInputTag();
        }
    }

    public TagGroup(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int iRgb = Color.rgb(73, 193, 32);
        int iRgb2 = Color.rgb(73, 193, 32);
        int iRgb3 = Color.rgb(170, 170, 170);
        int iArgb = Color.argb(128, 0, 0, 0);
        int iArgb2 = Color.argb(222, 0, 0, 0);
        int iRgb4 = Color.rgb(73, 193, 32);
        int iRgb5 = Color.rgb(73, 193, 32);
        int iRgb6 = Color.rgb(237, 237, 237);
        this.f10173v = new b();
        float fDp2px = dp2px(0.5f);
        float fSp2px = sp2px(13.0f);
        float fDp2px2 = dp2px(8.0f);
        float fDp2px3 = dp2px(4.0f);
        float fDp2px4 = dp2px(12.0f);
        float fDp2px5 = dp2px(3.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.F3, i10, 2131952388);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.getBoolean(13, false);
            this.f10152a = z10;
            this.f10153b = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f10154c = typedArrayObtainStyledAttributes.getText(10);
            this.f10155d = typedArrayObtainStyledAttributes.getColor(1, iRgb);
            this.f10156e = typedArrayObtainStyledAttributes.getColor(17, iRgb2);
            this.f10157f = typedArrayObtainStyledAttributes.getColor(0, -1);
            this.f10158g = typedArrayObtainStyledAttributes.getColor(7, iRgb3);
            this.f10159h = typedArrayObtainStyledAttributes.getColor(11, iArgb);
            this.f10160i = typedArrayObtainStyledAttributes.getColor(12, iArgb2);
            this.f10161j = typedArrayObtainStyledAttributes.getColor(4, iRgb4);
            this.f10162k = typedArrayObtainStyledAttributes.getColor(6, -1);
            this.f10163l = typedArrayObtainStyledAttributes.getColor(5, -1);
            this.f10164m = typedArrayObtainStyledAttributes.getColor(3, iRgb5);
            this.f10165n = typedArrayObtainStyledAttributes.getColor(16, iRgb6);
            this.f10166o = typedArrayObtainStyledAttributes.getDimension(2, fDp2px);
            this.f10167p = typedArrayObtainStyledAttributes.getDimension(18, fSp2px);
            this.f10168q = (int) typedArrayObtainStyledAttributes.getDimension(9, fDp2px2);
            this.f10169r = (int) typedArrayObtainStyledAttributes.getDimension(20, fDp2px3);
            this.f10170s = (int) typedArrayObtainStyledAttributes.getDimension(8, fDp2px4);
            this.f10171t = (int) typedArrayObtainStyledAttributes.getDimension(19, fDp2px5);
            this.f10172u = typedArrayObtainStyledAttributes.getInt(15, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (z10) {
                appendInputTag();
                setOnClickListener(new a());
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
