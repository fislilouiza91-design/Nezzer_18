package com.alibaba.felin.optional.preferencecompat;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class TwoStatePreference extends FelinPreference {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f12970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f12971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12974k;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12975a;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f12975a = parcel.readInt() == 1;
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i12) {
                return new SavedState[i12];
            }
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.f12975a ? 1 : 0);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }

    public final void a(boolean z12) {
        boolean z13 = this.f12972i != z12;
        if (z13 || !this.f12973j) {
            this.f12972i = z12;
            this.f12973j = true;
            persistBoolean(z12);
            if (z13) {
                notifyDependencyChange(shouldDisableDependents());
                notifyChanged();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final void b() {
        boolean z12;
        int i12;
        CharSequence summary;
        if (!this.f12972i || TextUtils.isEmpty(this.f12970g)) {
            if (this.f12972i || TextUtils.isEmpty(this.f12971h)) {
                z12 = true;
            } else {
                this.f12961b.setText(this.f12971h);
            }
            if (z12) {
                summary = getSummary();
                if (!TextUtils.isEmpty(summary)) {
                    this.f12961b.setText(summary);
                    z12 = false;
                }
            }
            i12 = z12 ? 8 : 0;
            if (i12 != this.f12961b.getVisibility()) {
                this.f12961b.setVisibility(i12);
            }
        }
        this.f12961b.setText(this.f12970g);
        z12 = false;
        if (z12) {
            summary = getSummary();
            if (!TextUtils.isEmpty(summary)) {
                this.f12961b.setText(summary);
                z12 = false;
            }
        }
        if (z12) {
        }
        if (i12 != this.f12961b.getVisibility()) {
            this.f12961b.setVisibility(i12);
        }
    }

    @Override // android.preference.Preference
    public final void onClick() {
        super.onClick();
        boolean z12 = !this.f12972i;
        if (callChangeListener(Boolean.valueOf(z12))) {
            a(z12);
        }
    }

    @Override // android.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i12) {
        return Boolean.valueOf(typedArray.getBoolean(i12, false));
    }

    @Override // android.preference.Preference
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        a(savedState.f12975a);
    }

    @Override // android.preference.Preference
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.f12975a = this.f12972i;
        return savedState;
    }

    @Override // android.preference.Preference
    public final void onSetInitialValue(boolean z12, Object obj) {
        a(z12 ? getPersistedBoolean(this.f12972i) : ((Boolean) obj).booleanValue());
    }

    @Override // android.preference.Preference
    public final boolean shouldDisableDependents() {
        boolean z12;
        if (this.f12974k) {
            z12 = this.f12972i;
        } else {
            z12 = !this.f12972i;
        }
        return z12 || super.shouldDisableDependents();
    }
}
