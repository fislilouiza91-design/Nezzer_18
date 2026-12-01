package f2;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f52602a;

    @RequiresApi(19)
    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f52603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f52604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f52605c = true;

        public a(TextView textView) {
            this.f52603a = textView;
            this.f52604b = new d(textView);
        }

        @Override // f2.f.b
        @NonNull
        public final InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            if (!this.f52605c) {
                SparseArray sparseArray = new SparseArray(1);
                for (int i12 = 0; i12 < inputFilterArr.length; i12++) {
                    InputFilter inputFilter = inputFilterArr[i12];
                    if (inputFilter instanceof d) {
                        sparseArray.put(i12, inputFilter);
                    }
                }
                if (sparseArray.size() == 0) {
                    return inputFilterArr;
                }
                int length = inputFilterArr.length;
                InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
                int i13 = 0;
                for (int i14 = 0; i14 < length; i14++) {
                    if (sparseArray.indexOfKey(i14) < 0) {
                        inputFilterArr2[i13] = inputFilterArr[i14];
                        i13++;
                    }
                }
                return inputFilterArr2;
            }
            int length2 = inputFilterArr.length;
            int i15 = 0;
            while (true) {
                d dVar = this.f52604b;
                if (i15 >= length2) {
                    InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                    System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                    inputFilterArr3[length2] = dVar;
                    return inputFilterArr3;
                }
                if (inputFilterArr[i15] == dVar) {
                    return inputFilterArr;
                }
                i15++;
            }
        }

        @Override // f2.f.b
        public final boolean b() {
            return this.f52605c;
        }

        @Override // f2.f.b
        public final void c(boolean z12) {
            if (z12) {
                TextView textView = this.f52603a;
                textView.setTransformationMethod(e(textView.getTransformationMethod()));
            }
        }

        @Override // f2.f.b
        public final void d(boolean z12) {
            this.f52605c = z12;
            TextView textView = this.f52603a;
            textView.setTransformationMethod(e(textView.getTransformationMethod()));
            textView.setFilters(a(textView.getFilters()));
        }

        @Override // f2.f.b
        @Nullable
        public final TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            if (this.f52605c) {
                return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
            }
            return transformationMethod instanceof h ? ((h) transformationMethod).f52611a : transformationMethod;
        }
    }

    public static class b {
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        public void c(boolean z12) {
            throw null;
        }

        public void d(boolean z12) {
            throw null;
        }

        @Nullable
        public TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            throw null;
        }
    }

    @RequiresApi(19)
    public static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f52606a;

        public c(TextView textView) {
            this.f52606a = new a(textView);
        }

        @Override // f2.f.b
        @NonNull
        public final InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return !(EmojiCompat.f2826j != null) ? inputFilterArr : this.f52606a.a(inputFilterArr);
        }

        @Override // f2.f.b
        public final boolean b() {
            return this.f52606a.f52605c;
        }

        @Override // f2.f.b
        public final void c(boolean z12) {
            if (EmojiCompat.f2826j != null) {
                this.f52606a.c(z12);
            }
        }

        @Override // f2.f.b
        public final void d(boolean z12) {
            boolean z13 = EmojiCompat.f2826j != null;
            a aVar = this.f52606a;
            if (z13) {
                aVar.d(z12);
            } else {
                aVar.f52605c = z12;
            }
        }

        @Override // f2.f.b
        @Nullable
        public final TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            return !(EmojiCompat.f2826j != null) ? transformationMethod : this.f52606a.e(transformationMethod);
        }
    }

    public f(@NonNull TextView textView) {
        androidx.core.util.g.d(textView, "textView cannot be null");
        this.f52602a = new c(textView);
    }
}
