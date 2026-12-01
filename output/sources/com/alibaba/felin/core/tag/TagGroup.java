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
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TagGroup extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f12263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12272l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12273m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f12274n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f12275o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f12276p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f12277q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f12278r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f12279s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f12280t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12281u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f12282v;

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String[] f12283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f12285c;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                String[] strArr = new String[parcel.readInt()];
                savedState.f12283a = strArr;
                parcel.readStringArray(strArr);
                savedState.f12284b = parcel.readInt();
                savedState.f12285c = parcel.readString();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i12) {
                return new SavedState[i12];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.f12283a.length);
            parcel.writeStringArray(this.f12283a);
            parcel.writeInt(this.f12284b);
            parcel.writeString(this.f12285c);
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
            if (!tagGroup.f12261a) {
                f checkedTag = tagGroup.getCheckedTag();
                if (checkedTag != null) {
                    checkedTag.b(false);
                }
                fVar.b(true);
                TagGroup.access$300(tagGroup);
                TagGroup.access$400(tagGroup);
                return;
            }
            if (fVar.f12288a == 2) {
                f checkedTag2 = tagGroup.getCheckedTag();
                if (checkedTag2 != null) {
                    checkedTag2.b(false);
                    return;
                }
                return;
            }
            if (fVar.f12289b) {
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
        public int f12288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Paint f12291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Paint f12292e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final RectF f12293f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final RectF f12294g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final RectF f12295h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final RectF f12296i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final RectF f12297j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final RectF f12298k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final RectF f12299l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Rect f12300m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final Path f12301n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final DashPathEffect f12302o;

        public class a implements TextView.OnEditorActionListener {
            public a() {
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
                if (i12 != 0 || keyEvent == null || keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                f fVar = f.this;
                if (fVar.getText() != null && fVar.getText().length() > 0) {
                    fVar.setFocusable(false);
                    fVar.setFocusableInTouchMode(false);
                    fVar.setHint((CharSequence) null);
                    fVar.setMovementMethod(null);
                    fVar.f12288a = 1;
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
            public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                TagGroup tagGroup;
                f lastNormalTagView;
                if (i12 == 67 && keyEvent.getAction() == 0) {
                    f fVar = f.this;
                    if (TextUtils.isEmpty(fVar.getText().toString()) && (lastNormalTagView = (tagGroup = TagGroup.this).getLastNormalTagView()) != null) {
                        if (lastNormalTagView.f12289b) {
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
            public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
                f checkedTag = TagGroup.this.getCheckedTag();
                if (checkedTag != null) {
                    checkedTag.b(false);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
            }
        }

        public class d extends InputConnectionWrapper {
            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean deleteSurroundingText(int i12, int i13) {
                if (i12 == 1 && i13 == 0) {
                    return sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67));
                }
                return super.deleteSurroundingText(i12, i13);
            }
        }

        public f(Context context, int i12, CharSequence charSequence) {
            super(context);
            this.f12289b = false;
            this.f12290c = false;
            Paint paint = new Paint(1);
            this.f12291d = paint;
            Paint paint2 = new Paint(1);
            this.f12292e = paint2;
            Paint paint3 = new Paint(1);
            this.f12293f = new RectF();
            this.f12294g = new RectF();
            this.f12295h = new RectF();
            this.f12296i = new RectF();
            this.f12297j = new RectF();
            this.f12298k = new RectF();
            this.f12299l = new RectF();
            this.f12300m = new Rect();
            this.f12301n = new Path();
            this.f12302o = new DashPathEffect(new float[]{10.0f, 5.0f}, 0.0f);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(TagGroup.this.f12275o);
            Paint.Style style = Paint.Style.FILL;
            paint2.setStyle(style);
            paint3.setStyle(style);
            paint3.setStrokeWidth(4.0f);
            paint3.setColor(TagGroup.this.f12272l);
            setPadding(TagGroup.this.f12279s, TagGroup.this.f12280t, TagGroup.this.f12279s, TagGroup.this.f12280t);
            setLayoutParams(new LayoutParams(-2, -2));
            setGravity(17);
            setText(charSequence);
            setTextSize(0, TagGroup.this.f12276p);
            this.f12288a = i12;
            setClickable(TagGroup.this.f12261a);
            setFocusable(i12 == 2);
            setFocusableInTouchMode(i12 == 2);
            setHint(i12 == 2 ? TagGroup.this.f12263c : null);
            setMovementMethod(i12 == 2 ? ArrowKeyMovementMethod.getInstance() : null);
            if (i12 == 2) {
                requestFocus();
                setOnEditorActionListener(new a());
                setOnKeyListener(new b());
                addTextChangedListener(new c());
            }
            a();
        }

        public final void a() {
            TagGroup tagGroup = TagGroup.this;
            boolean z12 = tagGroup.f12261a;
            Paint paint = this.f12292e;
            Paint paint2 = this.f12291d;
            if (!z12) {
                paint2.setColor(tagGroup.f12264d);
                paint.setColor(this.f12289b ? tagGroup.f12273m : tagGroup.f12266f);
                setTextColor(this.f12289b ? tagGroup.f12271k : tagGroup.f12265e);
                paint2.setColor(this.f12289b ? tagGroup.f12270j : tagGroup.f12264d);
            } else if (this.f12288a == 2) {
                paint2.setColor(tagGroup.f12267g);
                paint2.setPathEffect(this.f12302o);
                paint.setColor(tagGroup.f12266f);
                setHintTextColor(tagGroup.f12268h);
                setTextColor(tagGroup.f12269i);
            } else {
                paint2.setPathEffect(null);
                if (this.f12289b) {
                    paint2.setColor(tagGroup.f12270j);
                    paint.setColor(tagGroup.f12273m);
                    setTextColor(tagGroup.f12271k);
                } else {
                    paint2.setColor(tagGroup.f12264d);
                    paint.setColor(tagGroup.f12266f);
                    setTextColor(tagGroup.f12265e);
                }
            }
            if (this.f12290c) {
                paint.setColor(tagGroup.f12274n);
            }
        }

        public final void b(boolean z12) {
            this.f12289b = z12;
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
            RectF rectF = this.f12293f;
            Paint paint = this.f12292e;
            canvas.drawArc(rectF, -180.0f, 90.0f, true, paint);
            canvas.drawArc(this.f12294g, -270.0f, 90.0f, true, paint);
            canvas.drawArc(this.f12295h, -90.0f, 90.0f, true, paint);
            canvas.drawArc(this.f12296i, 0.0f, 90.0f, true, paint);
            canvas.drawRect(this.f12297j, paint);
            canvas.drawRect(this.f12298k, paint);
            canvas.drawPath(this.f12301n, this.f12291d);
            super.onDraw(canvas);
        }

        @Override // android.view.View
        public final void onSizeChanged(int i12, int i13, int i14, int i15) {
            super.onSizeChanged(i12, i13, i14, i15);
            TagGroup tagGroup = TagGroup.this;
            float f12 = tagGroup.f12275o;
            float f13 = (int) tagGroup.f12275o;
            float f14 = (int) ((i12 + f12) - (tagGroup.f12275o * 2.0f));
            float f15 = i13;
            float f16 = (int) ((f13 + f15) - (tagGroup.f12275o * 2.0f));
            float f17 = f16 - f13;
            float fMin = tagGroup.f12262b ? Math.min(f17, tagGroup.dp2px(8.0f)) : f17;
            RectF rectF = this.f12293f;
            float f18 = f12 + fMin;
            float f19 = f13 + fMin;
            rectF.set(f12, f13, f18, f19);
            RectF rectF2 = this.f12294g;
            float f22 = f16 - fMin;
            rectF2.set(f12, f22, f18, f16);
            RectF rectF3 = this.f12295h;
            float f23 = f14 - fMin;
            rectF3.set(f23, f13, f14, f19);
            RectF rectF4 = this.f12296i;
            rectF4.set(f23, f22, f14, f16);
            Path path = this.f12301n;
            path.reset();
            path.addArc(rectF, -180.0f, 90.0f);
            path.addArc(rectF2, -270.0f, 90.0f);
            path.addArc(rectF3, -90.0f, 90.0f);
            path.addArc(rectF4, 0.0f, 90.0f);
            float f24 = fMin / 2.0f;
            float f25 = f12 + f24;
            path.moveTo(f25, f13);
            float f26 = f14 - f24;
            path.lineTo(f26, f13);
            path.moveTo(f25, f16);
            path.lineTo(f26, f16);
            float f27 = f13 + f24;
            path.moveTo(f12, f27);
            float f28 = f16 - f24;
            path.lineTo(f12, f28);
            path.moveTo(f14, f27);
            path.lineTo(f14, f28);
            this.f12297j.set(f12, f27, f14, f28);
            this.f12298k.set(f25, f13, f26, f16);
            float f29 = f15 / 2.5f;
            int iRound = Math.round(f17);
            RectF rectF5 = this.f12299l;
            float f32 = ((f14 - f29) - tagGroup.f12279s) + 3.0f;
            float f33 = iRound / 2;
            float f34 = f29 / 2.0f;
            rectF5.set(f32, (f13 + f33) - f34, (f14 - tagGroup.f12279s) + 3.0f, (f16 - f33) + f34);
            if (this.f12289b) {
                setPadding(tagGroup.f12279s, tagGroup.f12280t, (int) ((iRound / 2.5f) + tagGroup.f12279s + 3.0f), tagGroup.f12280t);
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0035  */
        @Override // android.widget.TextView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (this.f12288a == 2) {
                return super.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            Rect rect = this.f12300m;
            if (action == 0) {
                getDrawingRect(rect);
                this.f12290c = true;
                a();
                invalidate();
            } else if (action == 1) {
                this.f12290c = false;
                a();
                invalidate();
            } else if (action != 2) {
                if (action == 3) {
                    this.f12290c = false;
                    a();
                    invalidate();
                }
            } else if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.f12290c = false;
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
        fVar.setOnClickListener(this.f12282v);
        addView(fVar);
    }

    public void deleteTag(f fVar) {
        removeView(fVar);
    }

    public float dp2px(float f12) {
        return TypedValue.applyDimension(1, f12, getResources().getDisplayMetrics());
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
        for (int i12 = 0; i12 < childCount; i12++) {
            if (getTagAt(i12).f12289b) {
                return i12;
            }
        }
        return -1;
    }

    public f getInputTag() {
        f tagAt;
        if (this.f12261a && (tagAt = getTagAt(getChildCount() - 1)) != null && tagAt.f12288a == 2) {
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
        return getTagAt(this.f12261a ? getChildCount() - 2 : getChildCount() - 1);
    }

    public f getTagAt(int i12) {
        return (f) getChildAt(i12);
    }

    public int getTagIndex(View view) {
        int childCount = getChildCount();
        for (int i12 = 0; view != null && i12 < childCount; i12++) {
            if (getTagAt(i12) == view) {
                return i12;
            }
        }
        return -1;
    }

    public String[] getTags() {
        int childCount = getChildCount();
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < childCount; i12++) {
            f tagAt = getTagAt(i12);
            if (tagAt.f12288a == 1) {
                arrayList.add(tagAt.getText().toString());
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void measureView() {
        if (getLayoutParams() == null) {
            new ViewGroup.LayoutParams(-1, -2);
        }
        measure(UCCore.VERIFY_POLICY_QUICK, UCCore.VERIFY_POLICY_QUICK);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i14 - i12) - getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = getChildCount();
        int i16 = paddingLeft;
        int iMax = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (childAt.getVisibility() != 8) {
                if (i16 + measuredWidth > paddingRight) {
                    paddingTop += iMax + this.f12278r;
                    i16 = paddingLeft;
                    iMax = measuredHeight;
                } else {
                    iMax = Math.max(iMax, measuredHeight);
                }
                childAt.layout(i16, paddingTop, i16 + measuredWidth, measuredHeight + paddingTop);
                i16 += measuredWidth + this.f12277q;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int i14;
        int i15;
        int mode = View.MeasureSpec.getMode(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size = View.MeasureSpec.getSize(i12);
        int size2 = View.MeasureSpec.getSize(i13);
        measureChildren(i12, i13);
        int paddingRight = size - (getPaddingRight() + getPaddingLeft());
        int childCount = getChildCount();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i22 = 0;
        while (true) {
            i14 = this.f12278r;
            if (i16 >= childCount || ((i15 = this.f12281u) > 0 && i17 > 0 && i17 + 1 >= i15)) {
                break;
            }
            View childAt = getChildAt(i16);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i23 = size;
            if (childAt.getVisibility() != 8) {
                int i24 = i18 + measuredWidth;
                if (i24 <= paddingRight || this.f12281u == 1) {
                    measuredHeight = Math.max(i22, measuredHeight);
                    measuredWidth = i24;
                } else {
                    i19 += i22 + i14;
                    i17++;
                }
                i18 = measuredWidth + this.f12277q;
                i22 = measuredHeight;
            }
            i16++;
            size = i23;
        }
        int i25 = size;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + i22 + i14 + i19;
        int paddingRight2 = i17 == 0 ? getPaddingRight() + getPaddingLeft() + i18 : i25;
        if (mode == 1073741824) {
            paddingRight2 = i25;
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
        setTags(savedState.f12283a);
        f tagAt = getTagAt(savedState.f12284b);
        if (tagAt != null) {
            tagAt.b(true);
        }
        if (getInputTag() != null) {
            getInputTag().setText(savedState.f12285c);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f12283a = getTags();
        savedState.f12284b = getCheckedTagIndex();
        if (getInputTag() != null) {
            savedState.f12285c = getInputTag().getText().toString();
        }
        return savedState;
    }

    public void setMaxLines(int i12) {
        if (i12 >= 0) {
            this.f12281u = i12;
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

    public float sp2px(float f12) {
        return TypedValue.applyDimension(2, f12, getResources().getDisplayMetrics());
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
        inputTag.f12288a = 1;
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
        fVar.setOnClickListener(this.f12282v);
        addView(fVar);
    }

    public void setOnTagClickListener(e eVar) {
    }

    public void setTags(String... strArr) {
        removeAllViews();
        for (String str : strArr) {
            appendTag(str);
        }
        if (this.f12261a) {
            appendInputTag();
        }
    }

    public TagGroup(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        int iRgb = Color.rgb(73, 193, 32);
        int iRgb2 = Color.rgb(73, 193, 32);
        int iRgb3 = Color.rgb(170, 170, 170);
        int iArgb = Color.argb(128, 0, 0, 0);
        int iArgb2 = Color.argb(AEVideoPlayerView.TYPE_NATIVE, 0, 0, 0);
        int iRgb4 = Color.rgb(73, 193, 32);
        int iRgb5 = Color.rgb(73, 193, 32);
        int iRgb6 = Color.rgb(237, 237, 237);
        this.f12282v = new b();
        float fDp2px = dp2px(0.5f);
        float fSp2px = sp2px(13.0f);
        float fDp2px2 = dp2px(8.0f);
        float fDp2px3 = dp2px(4.0f);
        float fDp2px4 = dp2px(12.0f);
        float fDp2px5 = dp2px(3.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.F3, i12, 2131952388);
        try {
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(13, false);
            this.f12261a = z12;
            this.f12262b = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f12263c = typedArrayObtainStyledAttributes.getText(10);
            this.f12264d = typedArrayObtainStyledAttributes.getColor(1, iRgb);
            this.f12265e = typedArrayObtainStyledAttributes.getColor(17, iRgb2);
            this.f12266f = typedArrayObtainStyledAttributes.getColor(0, -1);
            this.f12267g = typedArrayObtainStyledAttributes.getColor(7, iRgb3);
            this.f12268h = typedArrayObtainStyledAttributes.getColor(11, iArgb);
            this.f12269i = typedArrayObtainStyledAttributes.getColor(12, iArgb2);
            this.f12270j = typedArrayObtainStyledAttributes.getColor(4, iRgb4);
            this.f12271k = typedArrayObtainStyledAttributes.getColor(6, -1);
            this.f12272l = typedArrayObtainStyledAttributes.getColor(5, -1);
            this.f12273m = typedArrayObtainStyledAttributes.getColor(3, iRgb5);
            this.f12274n = typedArrayObtainStyledAttributes.getColor(16, iRgb6);
            this.f12275o = typedArrayObtainStyledAttributes.getDimension(2, fDp2px);
            this.f12276p = typedArrayObtainStyledAttributes.getDimension(18, fSp2px);
            this.f12277q = (int) typedArrayObtainStyledAttributes.getDimension(9, fDp2px2);
            this.f12278r = (int) typedArrayObtainStyledAttributes.getDimension(20, fDp2px3);
            this.f12279s = (int) typedArrayObtainStyledAttributes.getDimension(8, fDp2px4);
            this.f12280t = (int) typedArrayObtainStyledAttributes.getDimension(19, fDp2px5);
            this.f12281u = typedArrayObtainStyledAttributes.getInt(15, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (z12) {
                appendInputTag();
                setOnClickListener(new a());
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
