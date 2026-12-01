package com.ahe.android.hybridengine.animation;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e0 implements r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHEAnimationSpec f4958a;

    @Override // com.ahe.android.hybridengine.animation.r0
    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2047110666") ? (String) iSurgeon.surgeon$dispatch("-2047110666", new Object[]{this}) : this.f4958a.getName();
    }

    @Override // com.ahe.android.hybridengine.animation.r0
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176802513")) {
            iSurgeon.surgeon$dispatch("-176802513", new Object[]{this});
        }
    }

    @Override // com.ahe.android.hybridengine.animation.r0
    public final void c(@NonNull AHEWidgetNode aHEWidgetNode, @Nullable AHEWidgetNode aHEWidgetNode2, boolean z10) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        Drawable background;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-404212832")) {
            iSurgeon.surgeon$dispatch("-404212832", new Object[]{this, aHEWidgetNode, aHEWidgetNode2, Boolean.valueOf(z10)});
            return;
        }
        AHEAnimationSpec aHEAnimationSpec = this.f4958a;
        JSONArray animations = aHEAnimationSpec.getAnimations();
        if (animations == null) {
            return;
        }
        int size = animations.size();
        for (int i10 = 0; i10 < size; i10++) {
            JSONObject jSONObject = animations.getJSONObject(i10);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-543121230")) {
                iSurgeon2.surgeon$dispatch("-543121230", new Object[]{this, aHEWidgetNode, aHEWidgetNode2, jSONObject, Boolean.valueOf(z10)});
            } else {
                String string = jSONObject.getString("prop");
                if (!TextUtils.isEmpty(string)) {
                    AnimOption animOption = aHEAnimationSpec.getAnimOption();
                    boolean z11 = z10 ? animOption.resetOnFinish : animOption.resetOnStop;
                    boolean z12 = aHEAnimationSpec.getAnimOption().updateFlattenOnlyOnFinish;
                    View viewK = aHEWidgetNode.getAHERuntimeContext() != null ? aHEWidgetNode.getAHERuntimeContext().K() : null;
                    if ("opacity".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setAlpha(aHEWidgetNode.getAlpha());
                            }
                        } else if (viewK != null) {
                            if (!z12) {
                                aHEWidgetNode.setAlpha(viewK.getAlpha());
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setAlpha(viewK.getAlpha());
                            }
                        }
                    } else if ("transform.translate".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setTranslationX(aHEWidgetNode.getTranslateX());
                                viewK.setTranslationY(aHEWidgetNode.getTranslateY());
                            }
                        } else if (viewK != null) {
                            float translationX = viewK.getTranslationX();
                            float translationY = viewK.getTranslationY();
                            if (!z12) {
                                aHEWidgetNode.setTranslateX(translationX);
                                aHEWidgetNode.setTranslateY(translationY);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setTranslateX(translationX);
                                aHEWidgetNode2.setTranslateY(translationY);
                            }
                        }
                    } else if ("transform.translateX".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setTranslationX(aHEWidgetNode.getTranslateX());
                            }
                        } else if (viewK != null) {
                            float translationX2 = viewK.getTranslationX();
                            if (!z12) {
                                aHEWidgetNode.setTranslateX(translationX2);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setTranslateX(translationX2);
                            }
                        }
                    } else if ("transform.translateY".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setTranslationY(aHEWidgetNode.getTranslateY());
                            }
                        } else if (viewK != null) {
                            float translationY2 = viewK.getTranslationY();
                            if (!z12) {
                                aHEWidgetNode.setTranslateY(translationY2);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setTranslateY(translationY2);
                            }
                        }
                    } else if ("transform.scale".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setScaleX(aHEWidgetNode.getScaleX());
                                viewK.setScaleY(aHEWidgetNode.getScaleY());
                            }
                        } else if (viewK != null) {
                            float scaleX = viewK.getScaleX();
                            float scaleY = viewK.getScaleY();
                            if (!z12) {
                                aHEWidgetNode.setScaleX(scaleX);
                                aHEWidgetNode.setScaleY(scaleY);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setScaleX(scaleX);
                                aHEWidgetNode2.setScaleY(scaleY);
                            }
                        }
                    } else if ("transform.scaleX".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setScaleX(aHEWidgetNode.getScaleX());
                            }
                        } else if (viewK != null) {
                            float scaleX2 = viewK.getScaleX();
                            if (!z12) {
                                aHEWidgetNode.setScaleX(scaleX2);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setScaleX(scaleX2);
                            }
                        }
                    } else if ("transform.scaleY".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setScaleY(aHEWidgetNode.getScaleY());
                            }
                        } else if (viewK != null) {
                            float scaleY2 = viewK.getScaleY();
                            if (!z12) {
                                aHEWidgetNode.setScaleY(scaleY2);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setScaleY(scaleY2);
                            }
                        }
                    } else if ("transform.rotateX".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setRotationX(aHEWidgetNode.getRotationX());
                            }
                        } else if (viewK != null) {
                            float rotationX = viewK.getRotationX();
                            if (!z12) {
                                aHEWidgetNode.setRotationX(rotationX);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setRotationX(rotationX);
                            }
                        }
                    } else if ("transform.rotateY".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setRotationY(aHEWidgetNode.getRotationY());
                            }
                        } else if (viewK != null) {
                            float rotationY = viewK.getRotationY();
                            if (!z12) {
                                aHEWidgetNode.setRotationY(rotationY);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setRotationY(rotationY);
                            }
                        }
                    } else if ("transform.rotateZ".equals(string) || "transform.rotate".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setRotation(aHEWidgetNode.getRotationZ());
                            }
                        } else if (viewK != null) {
                            float rotation = viewK.getRotation();
                            if (!z12) {
                                aHEWidgetNode.setRotationZ(rotation);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setRotationZ(rotation);
                            }
                        }
                    } else if ("backgroundColor".equals(string)) {
                        if (z11) {
                            if (viewK != null) {
                                viewK.setBackgroundColor(aHEWidgetNode.getBackGroundColor());
                            }
                        } else if (viewK != null && (background = viewK.getBackground()) != null && (background instanceof ColorDrawable)) {
                            if (!z12) {
                                aHEWidgetNode.setBackGroundColor(((ColorDrawable) background).getColor());
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setBackGroundColor(((ColorDrawable) background).getColor());
                            }
                        }
                    } else if (Constants.DefType.DEF_TYPE_COLOR.equals(string)) {
                        if (aHEWidgetNode instanceof AHETextViewWidgetNode) {
                            if (z11) {
                                if (viewK != null && (viewK instanceof TextView)) {
                                    ((TextView) viewK).setTextColor(((AHETextViewWidgetNode) aHEWidgetNode).getTextColor());
                                }
                            } else if (viewK != null && (viewK instanceof TextView)) {
                                int currentTextColor = ((TextView) viewK).getCurrentTextColor();
                                if (!z12) {
                                    ((AHETextViewWidgetNode) aHEWidgetNode).setTextColor(currentTextColor);
                                }
                                if (aHEWidgetNode2 != null && (aHEWidgetNode2 instanceof AHETextViewWidgetNode)) {
                                    ((AHETextViewWidgetNode) aHEWidgetNode2).setTextColor(currentTextColor);
                                }
                            }
                        }
                    } else if ("width".equals(string)) {
                        if (z11) {
                            if (viewK != null && (layoutParams4 = viewK.getLayoutParams()) != null) {
                                layoutParams4.width = aHEWidgetNode.getMeasuredWidth();
                                viewK.setLayoutParams(layoutParams4);
                            }
                        } else if (viewK != null && (layoutParams3 = viewK.getLayoutParams()) != null) {
                            int i11 = layoutParams3.width;
                            if (!z12) {
                                aHEWidgetNode.setMeasuredDimension(i11, aHEWidgetNode.getMeasuredHeight());
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setMeasuredDimension(i11, aHEWidgetNode2.getMeasuredHeight());
                            }
                        }
                    } else if ("height".equals(string)) {
                        if (z11) {
                            if (viewK != null && (layoutParams2 = viewK.getLayoutParams()) != null) {
                                layoutParams2.height = aHEWidgetNode.getMeasuredHeight();
                                viewK.setLayoutParams(layoutParams2);
                            }
                        } else if (viewK != null && (layoutParams = viewK.getLayoutParams()) != null) {
                            int i12 = layoutParams.height;
                            if (!z12) {
                                aHEWidgetNode.setMeasuredDimension(aHEWidgetNode.getMeasuredWidth(), i12);
                            }
                            if (aHEWidgetNode2 != null) {
                                aHEWidgetNode2.setMeasuredDimension(aHEWidgetNode2.getMeasuredWidth(), i12);
                            }
                        }
                    }
                }
            }
        }
    }

    public final AHEAnimationSpec d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2014019455") ? (AHEAnimationSpec) iSurgeon.surgeon$dispatch("2014019455", new Object[]{this}) : this.f4958a;
    }
}
