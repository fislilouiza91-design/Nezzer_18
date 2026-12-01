package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a();
    public static final int RATING_3_STARS = 3;
    public static final int RATING_4_STARS = 4;
    public static final int RATING_5_STARS = 5;
    public static final int RATING_HEART = 1;
    public static final int RATING_NONE = 0;
    private static final float RATING_NOT_RATED = -1.0f;
    public static final int RATING_PERCENTAGE = 6;
    public static final int RATING_THUMB_UP_DOWN = 2;
    private static final String TAG = "Rating";
    private Object mRatingObj;
    private final int mRatingStyle;
    private final float mRatingValue;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface StarStyle {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Style {
    }

    public class a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        public final RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final RatingCompat[] newArray(int i12) {
            return new RatingCompat[i12];
        }
    }

    @RequiresApi(19)
    public static class b {
        @DoNotInline
        public static float a(Rating rating) {
            return rating.getPercentRating();
        }

        @DoNotInline
        public static int b(Rating rating) {
            return rating.getRatingStyle();
        }

        @DoNotInline
        public static float c(Rating rating) {
            return rating.getStarRating();
        }

        @DoNotInline
        public static boolean d(Rating rating) {
            return rating.hasHeart();
        }

        @DoNotInline
        public static boolean e(Rating rating) {
            return rating.isRated();
        }

        @DoNotInline
        public static boolean f(Rating rating) {
            return rating.isThumbUp();
        }

        @DoNotInline
        public static Rating g(boolean z12) {
            return Rating.newHeartRating(z12);
        }

        @DoNotInline
        public static Rating h(float f12) {
            return Rating.newPercentageRating(f12);
        }

        @DoNotInline
        public static Rating i(int i12, float f12) {
            return Rating.newStarRating(i12, f12);
        }

        @DoNotInline
        public static Rating j(boolean z12) {
            return Rating.newThumbRating(z12);
        }

        @DoNotInline
        public static Rating k(int i12) {
            return Rating.newUnratedRating(i12);
        }
    }

    public RatingCompat(int i12, float f12) {
        this.mRatingStyle = i12;
        this.mRatingValue = f12;
    }

    public static RatingCompat fromRating(Object obj) {
        RatingCompat ratingCompatNewUnratedRating = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int iB = b.b(rating);
            if (b.e(rating)) {
                switch (iB) {
                    case 1:
                        ratingCompatNewUnratedRating = newHeartRating(b.d(rating));
                        break;
                    case 2:
                        ratingCompatNewUnratedRating = newThumbRating(b.f(rating));
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ratingCompatNewUnratedRating = newStarRating(iB, b.c(rating));
                        break;
                    case 6:
                        ratingCompatNewUnratedRating = newPercentageRating(b.a(rating));
                        break;
                    default:
                        return null;
                }
            } else {
                ratingCompatNewUnratedRating = newUnratedRating(iB);
            }
            ratingCompatNewUnratedRating.mRatingObj = obj;
        }
        return ratingCompatNewUnratedRating;
    }

    public static RatingCompat newHeartRating(boolean z12) {
        return new RatingCompat(1, z12 ? 1.0f : 0.0f);
    }

    public static RatingCompat newPercentageRating(float f12) {
        if (f12 < 0.0f || f12 > 100.0f) {
            return null;
        }
        return new RatingCompat(6, f12);
    }

    public static RatingCompat newStarRating(int i12, float f12) {
        float f13;
        if (i12 == 3) {
            f13 = 3.0f;
        } else if (i12 == 4) {
            f13 = 4.0f;
        } else {
            if (i12 != 5) {
                return null;
            }
            f13 = 5.0f;
        }
        if (f12 < 0.0f || f12 > f13) {
            return null;
        }
        return new RatingCompat(i12, f12);
    }

    public static RatingCompat newThumbRating(boolean z12) {
        return new RatingCompat(2, z12 ? 1.0f : 0.0f);
    }

    public static RatingCompat newUnratedRating(int i12) {
        switch (i12) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return new RatingCompat(i12, -1.0f);
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.mRatingStyle;
    }

    public float getPercentRating() {
        if (this.mRatingStyle == 6 && isRated()) {
            return this.mRatingValue;
        }
        return -1.0f;
    }

    public Object getRating() {
        if (this.mRatingObj == null) {
            if (isRated()) {
                int i12 = this.mRatingStyle;
                switch (i12) {
                    case 1:
                        this.mRatingObj = b.g(hasHeart());
                        break;
                    case 2:
                        this.mRatingObj = b.j(isThumbUp());
                        break;
                    case 3:
                    case 4:
                    case 5:
                        this.mRatingObj = b.i(i12, getStarRating());
                        break;
                    case 6:
                        this.mRatingObj = b.h(getPercentRating());
                        break;
                    default:
                        return null;
                }
            } else {
                this.mRatingObj = b.k(this.mRatingStyle);
            }
        }
        return this.mRatingObj;
    }

    public int getRatingStyle() {
        return this.mRatingStyle;
    }

    public float getStarRating() {
        int i12 = this.mRatingStyle;
        if ((i12 == 3 || i12 == 4 || i12 == 5) && isRated()) {
            return this.mRatingValue;
        }
        return -1.0f;
    }

    public boolean hasHeart() {
        return this.mRatingStyle == 1 && this.mRatingValue == 1.0f;
    }

    public boolean isRated() {
        return this.mRatingValue >= 0.0f;
    }

    public boolean isThumbUp() {
        return this.mRatingStyle == 2 && this.mRatingValue == 1.0f;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.mRatingStyle);
        sb2.append(" rating=");
        float f12 = this.mRatingValue;
        sb2.append(f12 < 0.0f ? "unrated" : String.valueOf(f12));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeInt(this.mRatingStyle);
        parcel.writeFloat(this.mRatingValue);
    }
}
