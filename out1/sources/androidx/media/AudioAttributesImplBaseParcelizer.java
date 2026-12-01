package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f3003a = versionedParcel.j(audioAttributesImplBase.f3003a, 1);
        audioAttributesImplBase.f3004b = versionedParcel.j(audioAttributesImplBase.f3004b, 2);
        audioAttributesImplBase.f3005c = versionedParcel.j(audioAttributesImplBase.f3005c, 3);
        audioAttributesImplBase.f3006d = versionedParcel.j(audioAttributesImplBase.f3006d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        versionedParcel.s(audioAttributesImplBase.f3003a, 1);
        versionedParcel.s(audioAttributesImplBase.f3004b, 2);
        versionedParcel.s(audioAttributesImplBase.f3005c, 3);
        versionedParcel.s(audioAttributesImplBase.f3006d, 4);
    }
}
