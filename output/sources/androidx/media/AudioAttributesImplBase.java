package androidx.media;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int f3531a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int f3532b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int f3533c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int f3534d = -1;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public AudioAttributesImplBase() {
    }

    public final boolean equals(Object obj) {
        int i12;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f3532b == audioAttributesImplBase.f3532b) {
            int i13 = this.f3533c;
            int i14 = audioAttributesImplBase.f3533c;
            int i15 = audioAttributesImplBase.f3534d;
            if (i15 == -1) {
                int i16 = audioAttributesImplBase.f3531a;
                int i17 = AudioAttributesCompat.f3526b;
                if ((i14 & 1) != 1) {
                    if ((i14 & 4) != 4) {
                        switch (i16) {
                            case 2:
                                i12 = 0;
                                break;
                            case 3:
                                i12 = 8;
                                break;
                            case 4:
                                i12 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i12 = 5;
                                break;
                            case 6:
                                i12 = 2;
                                break;
                            case 11:
                                i12 = 10;
                                break;
                            case 12:
                            default:
                                i12 = 3;
                                break;
                            case 13:
                                i12 = 1;
                                break;
                        }
                    } else {
                        i12 = 6;
                    }
                } else {
                    i12 = 7;
                }
            } else {
                i12 = i15;
            }
            if (i12 == 6) {
                i14 |= 4;
            } else if (i12 == 7) {
                i14 |= 1;
            }
            if (i13 == (i14 & 273) && this.f3531a == audioAttributesImplBase.f3531a && this.f3534d == i15) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3532b), Integer.valueOf(this.f3533c), Integer.valueOf(this.f3531a), Integer.valueOf(this.f3534d)});
    }

    @NonNull
    public final String toString() {
        String strA;
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f3534d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f3534d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        int i12 = this.f3531a;
        int i13 = AudioAttributesCompat.f3526b;
        switch (i12) {
            case 0:
                strA = "USAGE_UNKNOWN";
                break;
            case 1:
                strA = "USAGE_MEDIA";
                break;
            case 2:
                strA = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strA = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strA = "USAGE_ALARM";
                break;
            case 5:
                strA = "USAGE_NOTIFICATION";
                break;
            case 6:
                strA = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strA = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strA = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strA = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strA = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strA = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strA = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strA = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strA = "USAGE_GAME";
                break;
            case 15:
            default:
                strA = androidx.appcompat.view.menu.c.a(i12, "unknown usage ");
                break;
            case 16:
                strA = "USAGE_ASSISTANT";
                break;
        }
        sb2.append(strA);
        sb2.append(" content=");
        sb2.append(this.f3532b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f3533c).toUpperCase());
        return sb2.toString();
    }
}
